package com.gs.greenspace.dto.response;

public class ProjectResponseDto {

    private Long id;

    private String name;

    private String sub;

    private String category;

    // Images returned as Base64-encoded strings so the frontend can render them
    // directly via: <img src="data:image/jpeg;base64,{mainImage}" />
    private String mainImage;

    private String subImage1;

    private String subImage2;

    private String subImage3;

    private String subImage4;

    private String subImage5;

    // ===== Constructors =====

    public ProjectResponseDto() {
    }

    public ProjectResponseDto(Long id, String name, String sub, String category,
                              String mainImage, String subImage1, String subImage2,
                              String subImage3, String subImage4, String subImage5) {
        this.id = id;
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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSub() {
        return sub;
    }

    public String getCategory() {
        return category;
    }

    public String getMainImage() {
        return mainImage;
    }

    public String getSubImage1() {
        return subImage1;
    }

    public String getSubImage2() {
        return subImage2;
    }

    public String getSubImage3() {
        return subImage3;
    }

    public String getSubImage4() {
        return subImage4;
    }

    public String getSubImage5() {
        return subImage5;
    }

    // ===== Setters =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setMainImage(String mainImage) {
        this.mainImage = mainImage;
    }

    public void setSubImage1(String subImage1) {
        this.subImage1 = subImage1;
    }

    public void setSubImage2(String subImage2) {
        this.subImage2 = subImage2;
    }

    public void setSubImage3(String subImage3) {
        this.subImage3 = subImage3;
    }

    public void setSubImage4(String subImage4) {
        this.subImage4 = subImage4;
    }

    public void setSubImage5(String subImage5) {
        this.subImage5 = subImage5;
    }
}