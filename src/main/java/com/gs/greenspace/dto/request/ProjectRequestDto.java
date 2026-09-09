package com.gs.greenspace.dto.request;

import org.springframework.web.multipart.MultipartFile;

public class ProjectRequestDto {

    private String name;

    private String sub;

    private String category;

    private MultipartFile mainImage;

    private MultipartFile subImage1;

    private MultipartFile subImage2;

    private MultipartFile subImage3;

    private MultipartFile subImage4;

    private MultipartFile subImage5;

    // ===== Constructors =====

    public ProjectRequestDto() {
    }

    public ProjectRequestDto(String name, String sub, String category,
                             MultipartFile mainImage, MultipartFile subImage1,
                             MultipartFile subImage2, MultipartFile subImage3,
                             MultipartFile subImage4, MultipartFile subImage5) {
        this.name = name;
        this.sub = sub;
        this.category = category;
        this.mainImage = mainImage;
        this.subImage1 = subImage1;
        this.subImage2 = subImage2;
        this.subImage3 = subImage3;
        this.subImage4 = subImage4;
        this.subImage5 = subImage5;
    }

    // ===== Getters =====

    public String getName() {
        return name;
    }

    public String getSub() {
        return sub;
    }

    public String getCategory() {
        return category;
    }

    public MultipartFile getMainImage() {
        return mainImage;
    }

    public MultipartFile getSubImage1() {
        return subImage1;
    }

    public MultipartFile getSubImage2() {
        return subImage2;
    }

    public MultipartFile getSubImage3() {
        return subImage3;
    }

    public MultipartFile getSubImage4() {
        return subImage4;
    }

    public MultipartFile getSubImage5() {
        return subImage5;
    }

    // ===== Setters =====

    public void setName(String name) {
        this.name = name;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setMainImage(MultipartFile mainImage) {
        this.mainImage = mainImage;
    }

    public void setSubImage1(MultipartFile subImage1) {
        this.subImage1 = subImage1;
    }

    public void setSubImage2(MultipartFile subImage2) {
        this.subImage2 = subImage2;
    }

    public void setSubImage3(MultipartFile subImage3) {
        this.subImage3 = subImage3;
    }

    public void setSubImage4(MultipartFile subImage4) {
        this.subImage4 = subImage4;
    }

    public void setSubImage5(MultipartFile subImage5) {
        this.subImage5 = subImage5;
    }
}
