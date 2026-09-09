package com.gs.greenspace.entity;
 
import jakarta.persistence.*;
 
@Entity

@Table(name = "banner_slots")

public class BannerSlotEntity {
 
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
 
    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "banner_id", nullable = false)

    private BannerEntity banner;
 
    @Column(name = "slot_name")

    private String slotName;
 
    @Column(name = "slot_index")

    private int slotIndex;
 
    private String header;

    private String text;
 
    @Lob

    @Column(name = "file_data", columnDefinition = "LONGBLOB")

    private byte[] fileData;
 
    public BannerSlotEntity() {}
 
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }
 
    public BannerEntity getBanner() { return banner; }

    public void setBanner(BannerEntity banner) { this.banner = banner; }
 
    public String getSlotName() { return slotName; }

    public void setSlotName(String slotName) { this.slotName = slotName; }
 
    public int getSlotIndex() { return slotIndex; }

    public void setSlotIndex(int slotIndex) { this.slotIndex = slotIndex; }
 
    public String getHeader() { return header; }

    public void setHeader(String header) { this.header = header; }
 
    public String getText() { return text; }

    public void setText(String text) { this.text = text; }
 
    public byte[] getFileData() { return fileData; }

    public void setFileData(byte[] fileData) { this.fileData = fileData; }

}
 
