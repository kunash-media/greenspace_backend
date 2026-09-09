package com.gs.greenspace.controller;

import com.gs.greenspace.dto.response.BannerResponseDto;
import com.gs.greenspace.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/banners")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BannerResponseDto> createBanner(
            @RequestParam("pageName") String pageName,
            @RequestParam(value = "bannerFileOne",    required = false) List<MultipartFile> bannerFileOne,
            @RequestParam(value = "headersOne",       required = false) List<String> headersOne,
            @RequestParam(value = "textsOne",         required = false) List<String> textsOne,
            @RequestParam(value = "bannerFileTwo",    required = false) MultipartFile bannerFileTwo,
            @RequestParam(value = "headerTwo",        required = false) String headerTwo,
            @RequestParam(value = "textTwo",          required = false) String textTwo,
            @RequestParam(value = "bannerFileThree",  required = false) MultipartFile bannerFileThree,
            @RequestParam(value = "headerThree",      required = false) String headerThree,
            @RequestParam(value = "textThree",        required = false) String textThree,
            @RequestParam(value = "bannerFileFour",   required = false) MultipartFile bannerFileFour,
            @RequestParam(value = "headerFour",       required = false) String headerFour,
            @RequestParam(value = "textFour",         required = false) String textFour) throws IOException {

        return new ResponseEntity<>(bannerService.createBanner(
                pageName,
                bannerFileOne, headersOne, textsOne,
                bannerFileTwo, headerTwo, textTwo,
                bannerFileThree, headerThree, textThree,
                bannerFileFour, headerFour, textFour), HttpStatus.CREATED);
    }

    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BannerResponseDto> updateBanner(
            @PathVariable Long id,
            @RequestParam("pageName") String pageName,
            @RequestParam(value = "bannerFileOne",    required = false) List<MultipartFile> bannerFileOne,
            @RequestParam(value = "headersOne",       required = false) List<String> headersOne,
            @RequestParam(value = "textsOne",         required = false) List<String> textsOne,
            @RequestParam(value = "bannerFileTwo",    required = false) MultipartFile bannerFileTwo,
            @RequestParam(value = "headerTwo",        required = false) String headerTwo,
            @RequestParam(value = "textTwo",          required = false) String textTwo,
            @RequestParam(value = "bannerFileThree",  required = false) MultipartFile bannerFileThree,
            @RequestParam(value = "headerThree",      required = false) String headerThree,
            @RequestParam(value = "textThree",        required = false) String textThree,
            @RequestParam(value = "bannerFileFour",   required = false) MultipartFile bannerFileFour,
            @RequestParam(value = "headerFour",       required = false) String headerFour,
            @RequestParam(value = "textFour",         required = false) String textFour) throws IOException {

        return ResponseEntity.ok(bannerService.updateBanner(
                id, pageName,
                bannerFileOne, headersOne, textsOne,
                bannerFileTwo, headerTwo, textTwo,
                bannerFileThree, headerThree, textThree,
                bannerFileFour, headerFour, textFour));
    }

    // ---- Ye sab endpoints SAME hain, koi change nahi ----
    @GetMapping("/get-all")
    public ResponseEntity<List<BannerResponseDto>> getAllBanners() {
        return ResponseEntity.ok(bannerService.getAllBanners());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<BannerResponseDto> getBannerById(@PathVariable Long id) {
        return ResponseEntity.ok(bannerService.getBannerById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBanner(@PathVariable Long id) {
        bannerService.deleteBanner(id);
        return ResponseEntity.ok("Banner deleted successfully with id: " + id);
    }

    @GetMapping("/{id}/image/one/{index}")
    public ResponseEntity<byte[]> getBannerFileOne(@PathVariable Long id, @PathVariable int index) {
        byte[] image = bannerService.getBannerFileOneImage(id, index);
        if (image == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(image);
    }

    @GetMapping("/{id}/image/{slot}")
    public ResponseEntity<byte[]> getBannerImage(@PathVariable Long id, @PathVariable String slot) {
        byte[] image = bannerService.getBannerImage(id, slot);
        if (image == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(image);
    }
}