package com.gs.greenspace.service.serviceImpl;

import com.gs.greenspace.dto.response.BannerResponseDto;
import com.gs.greenspace.entity.BannerEntity;
import com.gs.greenspace.entity.BannerSlotEntity;
import com.gs.greenspace.repository.BannerRepository;
import com.gs.greenspace.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BannerServiceImpl implements BannerService {

    @Autowired
    private BannerRepository bannerRepository;

    // -------------------------------------------------------
    // Helper: build SlotEntity
    // -------------------------------------------------------
    private BannerSlotEntity buildSlot(BannerEntity banner, String slotName, int index,
                                       String header, String text, byte[] fileData) {
        BannerSlotEntity slot = new BannerSlotEntity();
        slot.setBanner(banner);
        slot.setSlotName(slotName);
        slot.setSlotIndex(index);
        slot.setHeader(header != null ? header : "");
        slot.setText(text   != null ? text   : "");
        slot.setFileData(fileData);
        return slot;
    }

    // -------------------------------------------------------
    // Helper: entity ? ResponseDto
    // -------------------------------------------------------
    private BannerResponseDto mapToResponseDto(BannerEntity banner) {
        BannerResponseDto dto = new BannerResponseDto();
        dto.setId(banner.getId());
        dto.setPageName(banner.getPageName());

        List<BannerSlotEntity> slots = banner.getSlots();

        // bannerFileOne  sorted by slotIndex
        List<BannerResponseDto.SlotDto> oneList = slots.stream()
                .filter(s -> "one".equals(s.getSlotName()))
                .sorted(Comparator.comparingInt(BannerSlotEntity::getSlotIndex))
                .map(s -> new BannerResponseDto.SlotDto(
                        s.getHeader(),
                        s.getText(),
                        "/api/banners/" + banner.getId() + "/image/one/" + s.getSlotIndex()
                ))
                .collect(Collectors.toList());
        if (!oneList.isEmpty()) dto.setBannerFileOne(oneList);

        // bannerFileTwo / three / four
        slots.stream().filter(s -> "two".equals(s.getSlotName())).findFirst().ifPresent(s ->
                dto.setBannerFileTwo(new BannerResponseDto.SlotDto(
                        s.getHeader(), s.getText(),
                        "/api/banners/" + banner.getId() + "/image/two")));

        slots.stream().filter(s -> "three".equals(s.getSlotName())).findFirst().ifPresent(s ->
                dto.setBannerFileThree(new BannerResponseDto.SlotDto(
                        s.getHeader(), s.getText(),
                        "/api/banners/" + banner.getId() + "/image/three")));

        slots.stream().filter(s -> "four".equals(s.getSlotName())).findFirst().ifPresent(s ->
                dto.setBannerFileFour(new BannerResponseDto.SlotDto(
                        s.getHeader(), s.getText(),
                        "/api/banners/" + banner.getId() + "/image/four")));

        return dto;
    }

    // -------------------------------------------------------
    // Helper: populate slots from request params
    // -------------------------------------------------------
    private void populateSlots(BannerEntity banner,
                               List<MultipartFile> bannerFileOne,
                               List<String> headersOne, List<String> textsOne,
                               MultipartFile bannerFileTwo,   String headerTwo,   String textTwo,
                               MultipartFile bannerFileThree, String headerThree, String textThree,
                               MultipartFile bannerFileFour,  String headerFour,  String textFour)
            throws IOException {

        // bannerFileOne  multiple
        if (bannerFileOne != null && !bannerFileOne.isEmpty()) {
            for (int i = 0; i < bannerFileOne.size(); i++) {
                MultipartFile f = bannerFileOne.get(i);
                if (!f.isEmpty()) {
                    String h = (headersOne != null && i < headersOne.size()) ? headersOne.get(i) : "";
                    String t = (textsOne   != null && i < textsOne.size())   ? textsOne.get(i)   : "";
                    banner.getSlots().add(buildSlot(banner, "one", i, h, t, f.getBytes()));
                }
            }
        }

        // bannerFileTwo
        if (bannerFileTwo != null && !bannerFileTwo.isEmpty())
            banner.getSlots().add(buildSlot(banner, "two", 0, headerTwo, textTwo, bannerFileTwo.getBytes()));

        // bannerFileThree
        if (bannerFileThree != null && !bannerFileThree.isEmpty())
            banner.getSlots().add(buildSlot(banner, "three", 0, headerThree, textThree, bannerFileThree.getBytes()));

        // bannerFileFour
        if (bannerFileFour != null && !bannerFileFour.isEmpty())
            banner.getSlots().add(buildSlot(banner, "four", 0, headerFour, textFour, bannerFileFour.getBytes()));
    }

    // -------------------------------------------------------
    // CREATE
    // -------------------------------------------------------
    @Override
    public BannerResponseDto createBanner(
            String pageName,
            List<MultipartFile> bannerFileOne, List<String> headersOne, List<String> textsOne,
            MultipartFile bannerFileTwo,   String headerTwo,   String textTwo,
            MultipartFile bannerFileThree, String headerThree, String textThree,
            MultipartFile bannerFileFour,  String headerFour,  String textFour) throws IOException {

        BannerEntity banner = new BannerEntity(pageName);
        populateSlots(banner,
                bannerFileOne, headersOne, textsOne,
                bannerFileTwo, headerTwo, textTwo,
                bannerFileThree, headerThree, textThree,
                bannerFileFour, headerFour, textFour);
        return mapToResponseDto(bannerRepository.save(banner));
    }

    // -------------------------------------------------------
    // UPDATE
    // -------------------------------------------------------
    @Override
    public BannerResponseDto updateBanner(
            Long id, String pageName,
            List<MultipartFile> bannerFileOne, List<String> headersOne, List<String> textsOne,
            MultipartFile bannerFileTwo,   String headerTwo,   String textTwo,
            MultipartFile bannerFileThree, String headerThree, String textThree,
            MultipartFile bannerFileFour,  String headerFour,  String textFour) throws IOException {

        BannerEntity banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner not found with id: " + id));

        banner.setPageName(pageName);

        // -- SLOT ONE --
        boolean newFilesOne = bannerFileOne != null &&
                bannerFileOne.stream().anyMatch(f -> f != null && !f.isEmpty());

        if (newFilesOne) {
            // Nayi files aayi  purane "one" slots hatao, naye daalo
            banner.getSlots().removeIf(s -> "one".equals(s.getSlotName()));
            for (int i = 0; i < bannerFileOne.size(); i++) {
                MultipartFile f = bannerFileOne.get(i);
                if (f != null && !f.isEmpty()) {
                    String h = (headersOne != null && i < headersOne.size()) ? headersOne.get(i) : "";
                    String t = (textsOne   != null && i < textsOne.size())   ? textsOne.get(i)   : "";
                    banner.getSlots().add(buildSlot(banner, "one", i, h, t, f.getBytes()));
                }
            }
        } else if (headersOne != null && !headersOne.isEmpty()) {
            List<BannerSlotEntity> oneSlots = banner.getSlots().stream()
                    .filter(s -> "one".equals(s.getSlotName()))
                    .sorted(Comparator.comparingInt(BannerSlotEntity::getSlotIndex))
                    .collect(Collectors.toList());
            for (int i = 0; i < oneSlots.size(); i++) {
                if (i < headersOne.size()) oneSlots.get(i).setHeader(headersOne.get(i));
                if (textsOne != null && i < textsOne.size()) oneSlots.get(i).setText(textsOne.get(i));
            }
        }

        // -- SLOT TWO --
        updateSingleSlot(banner, "two", bannerFileTwo, headerTwo, textTwo);

        // -- SLOT THREE --
        updateSingleSlot(banner, "three", bannerFileThree, headerThree, textThree);

        // -- SLOT FOUR --
        updateSingleSlot(banner, "four", bannerFileFour, headerFour, textFour);

        return mapToResponseDto(bannerRepository.save(banner));
    }

    // -- Helper: single slot update --
    private void updateSingleSlot(BannerEntity banner, String slotName,
                                  MultipartFile newFile, String header, String text)
            throws IOException {

        if (newFile != null && !newFile.isEmpty()) {
            banner.getSlots().removeIf(s -> slotName.equals(s.getSlotName()));
            banner.getSlots().add(buildSlot(banner, slotName, 0, header, text, newFile.getBytes()));
        } else {
            banner.getSlots().stream()
                    .filter(s -> slotName.equals(s.getSlotName()))
                    .findFirst()
                    .ifPresent(s -> {
                        if (header != null) s.setHeader(header);
                        if (text   != null) s.setText(text);
                    });
        }
    }
    // -------------------------------------------------------
    // GET ALL
    // -------------------------------------------------------
    @Override
    public List<BannerResponseDto> getAllBanners() {
        return bannerRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    // -------------------------------------------------------
    // GET BY ID
    // -------------------------------------------------------
    @Override
    public BannerResponseDto getBannerById(Long id) {
        return mapToResponseDto(bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner not found with id: " + id)));
    }

    // -------------------------------------------------------
    // DELETE
    // -------------------------------------------------------
    @Override
    public void deleteBanner(Long id) {
        if (!bannerRepository.existsById(id))
            throw new RuntimeException("Banner not found with id: " + id);
        bannerRepository.deleteById(id);
    }

    // -------------------------------------------------------
    // IMAGE SERVING  same endpoints as before, no change
    // -------------------------------------------------------
    @Override
    public byte[] getBannerImage(Long id, String slot) {
        BannerEntity banner = bannerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Banner not found"));
        return banner.getSlots().stream()
                .filter(s -> slot.equals(s.getSlotName()))
                .findFirst()
                .map(BannerSlotEntity::getFileData)
                .orElse(null);
    }

    @Override
    public byte[] getBannerFileOneImage(Long id, int index) {
        BannerEntity banner = bannerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Banner not found"));
        return banner.getSlots().stream()
                .filter(s -> "one".equals(s.getSlotName()) && s.getSlotIndex() == index)
                .findFirst()
                .map(BannerSlotEntity::getFileData)
                .orElse(null);
    }
}