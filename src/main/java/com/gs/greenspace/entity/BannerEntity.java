package com.gs.greenspace.entity;
 
import jakarta.persistence.*;

import java.util.ArrayList;

import java.util.List;
 
@Entity

@Table(name = "banners")

public class BannerEntity {
 
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    @Column(name = "page_name")

    private String pageName;
 
    @OneToMany(mappedBy = "banner", cascade = CascadeType.ALL, orphanRemoval = true)

    private List<BannerSlotEntity> slots = new ArrayList<>();
 
    public BannerEntity() {}

    public BannerEntity(String pageName) { this.pageName = pageName; }
 
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }
 
    public String getPageName() { return pageName; }

    public void setPageName(String pageName) { this.pageName = pageName; }
 
    public List<BannerSlotEntity> getSlots() { return slots; }

    public void setSlots(List<BannerSlotEntity> slots) { this.slots = slots; }

}
 
