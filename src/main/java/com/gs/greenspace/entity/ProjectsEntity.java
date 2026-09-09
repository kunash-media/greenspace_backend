package com.gs.greenspace.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class ProjectsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "sub", nullable = false)
    private String sub;

    @Column(name = "category", nullable = false)
    private String category;

    @Lob
    @Column(name = "main_image", columnDefinition = "LONGBLOB")
    private byte[] mainImage;

    @Lob
    @Column(name = "sub_image_1", columnDefinition = "LONGBLOB")
    private byte[] subImage1;

    @Lob
    @Column(name = "sub_image_2", columnDefinition = "LONGBLOB")
    private byte[] subImage2;

    @Lob
    @Column(name = "sub_image_3", columnDefinition = "LONGBLOB")
    private byte[] subImage3;

    @Lob
    @Column(name = "sub_image_4", columnDefinition = "LONGBLOB")
    private byte[] subImage4;

    @Lob
    @Column(name = "sub_image_5", columnDefinition = "LONGBLOB")
    private byte[] subImage5;

    // ===== Constructors =====

    public ProjectsEntity() {
    }

    public ProjectsEntity(Long id, String name, String sub, String category,
                          byte[] mainImage, byte[] subImage1, byte[] subImage2,
                          byte[] subImage3, byte[] subImage4, byte[] subImage5) {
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

    public byte[] getMainImage() {
        return mainImage;
    }

    public byte[] getSubImage1() {
        return subImage1;
    }

    public byte[] getSubImage2() {
        return subImage2;
    }

    public byte[] getSubImage3() {
        return subImage3;
    }

    public byte[] getSubImage4() {
        return subImage4;
    }

    public byte[] getSubImage5() {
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

    public void setMainImage(byte[] mainImage) {
        this.mainImage = mainImage;
    }

    public void setSubImage1(byte[] subImage1) {
        this.subImage1 = subImage1;
    }

    public void setSubImage2(byte[] subImage2) {
        this.subImage2 = subImage2;
    }

    public void setSubImage3(byte[] subImage3) {
        this.subImage3 = subImage3;
    }

    public void setSubImage4(byte[] subImage4) {
        this.subImage4 = subImage4;
    }

    public void setSubImage5(byte[] subImage5) {
        this.subImage5 = subImage5;
    }
}
