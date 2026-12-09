package com.ua.runstore.domain;

import java.math.BigDecimal;
import java.util.List;

public class RunningGear {
    private Long id;
    private String title;
    private String brand;
    private String category;
    private BigDecimal price;
    private String description;
    private String previewImageUrl;
    private List<String> galleryUrls;
    private List<SpecItem> specifications;

    public RunningGear(Long id, String title, String brand, String category,
                       BigDecimal price, String description, String previewImageUrl,
                       List<String> galleryUrls, List<SpecItem> specifications) {
        this.id = id;
        this.title = title;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.description = description;
        this.previewImageUrl = previewImageUrl;
        this.galleryUrls = galleryUrls;
        this.specifications = specifications;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPreviewImageUrl() { return previewImageUrl; }
    public void setPreviewImageUrl(String previewImageUrl) { this.previewImageUrl = previewImageUrl; }

    public List<String> getGalleryUrls() { return galleryUrls; }
    public void setGalleryUrls(List<String> galleryUrls) { this.galleryUrls = galleryUrls; }

    public List<SpecItem> getSpecifications() { return specifications; }
    public void setSpecifications(List<SpecItem> specifications) { this.specifications = specifications; }
}
