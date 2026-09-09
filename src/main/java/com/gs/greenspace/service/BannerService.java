package com.gs.greenspace.service;

import com.gs.greenspace.dto.response.BannerResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface BannerService {

    BannerResponseDto createBanner(
            String pageName,
            List<MultipartFile> bannerFileOne, List<String> headersOne, List<String> textsOne,
            MultipartFile bannerFileTwo,   String headerTwo,   String textTwo,
            MultipartFile bannerFileThree, String headerThree, String textThree,
            MultipartFile bannerFileFour,  String headerFour,  String textFour
    ) throws IOException;

    BannerResponseDto updateBanner(
            Long id,
            String pageName,
            List<MultipartFile> bannerFileOne, List<String> headersOne, List<String> textsOne,
            MultipartFile bannerFileTwo,   String headerTwo,   String textTwo,
            MultipartFile bannerFileThree, String headerThree, String textThree,
            MultipartFile bannerFileFour,  String headerFour,  String textFour
    ) throws IOException;

    List<BannerResponseDto> getAllBanners();
    BannerResponseDto getBannerById(Long id);
    void deleteBanner(Long id);
    byte[] getBannerImage(Long id, String slot);
    byte[] getBannerFileOneImage(Long id, int index);
}