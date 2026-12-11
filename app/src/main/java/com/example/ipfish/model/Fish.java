package com.example.ipfish.model;

public class Fish {
    private int id;
    private String name;
    private String englishName;
    private String latinName;
    private String description;
    private String habitat;
    private String depth;
    private String tackle;
    private String food;
    private String feature;
    private String maxSize;    // Новое поле: максимальный размер и вес
    private String usualSize;  // Новое поле: обычный размер
    private int imageResId;
    private boolean isFavorite;

    public Fish(int id, String name, String englishName, String latinName, String description, String habitat, String depth, String tackle, String food, String feature, String maxSize, String usualSize, int imageResId, boolean isFavorite) {
        this.id = id;
        this.name = name;
        this.englishName = englishName;
        this.latinName = latinName;
        this.description = description;
        this.habitat = habitat;
        this.depth = depth;
        this.tackle = tackle;
        this.food = food;
        this.feature = feature;
        this.maxSize = maxSize;
        this.usualSize = usualSize;
        this.imageResId = imageResId;
        this.isFavorite = isFavorite;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEnglishName() { return englishName; }
    public String getLatinName() { return latinName; }
    public String getDescription() { return description; }
    public String getHabitat() { return habitat; }
    public String getDepth() { return depth; }
    public String getTackle() { return tackle; }
    public String getFood() { return food; }
    public String getFeature() { return feature; }
    public String getMaxSize() { return maxSize; }
    public String getUsualSize() { return usualSize; }
    public int getImageResId() { return imageResId; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}