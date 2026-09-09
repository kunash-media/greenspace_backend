package com.gs.greenspace.dto.response;

import java.util.List;

public class BannerResponseDto {

    private Long id;
    private String pageName;


    private List<SlotDto> bannerFileOne;
    private SlotDto bannerFileTwo;
    private SlotDto bannerFileThree;
    private SlotDto bannerFileFour;

    public BannerResponseDto() {}

    // ---- Nested SlotDto ----
    public static class SlotDto {
        private String header;
        private String text;
        private String imageUrl;

        public SlotDto() {}
        public SlotDto(String header, String text, String imageUrl) {
            this.header   = header;
            this.text     = text;
            this.imageUrl = imageUrl;
        }

        public String getHeader()   { return header; }
        public void setHeader(String header) { this.header = header; }

        public String getText()     { return text; }
        public void setText(String text) { this.text = text; }

        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPageName() { return pageName; }
    public void setPageName(String pageName) { this.pageName = pageName; }

    public List<SlotDto> getBannerFileOne() { return bannerFileOne; }
    public void setBannerFileOne(List<SlotDto> bannerFileOne) { this.bannerFileOne = bannerFileOne; }

    public SlotDto getBannerFileTwo()   { return bannerFileTwo; }
    public void setBannerFileTwo(SlotDto bannerFileTwo) { this.bannerFileTwo = bannerFileTwo; }

    public SlotDto getBannerFileThree() { return bannerFileThree; }
    public void setBannerFileThree(SlotDto bannerFileThree) { this.bannerFileThree = bannerFileThree; }

    public SlotDto getBannerFileFour()  { return bannerFileFour; }
    public void setBannerFileFour(SlotDto bannerFileFour) { this.bannerFileFour = bannerFileFour; }
}