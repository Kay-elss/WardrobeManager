package models;

public class Shoes extends ClothingItem {
    private String shoeType;

    public Shoes(int id, String name, String size,String color, String season, String shoeType){
        super(id, name, "Shoes", size, color, season);
        this.shoeType = shoeType;
    }

    public String getShoeType() {
        return shoeType;
    }

    public void setShoeType(String shoeType) {
        this.shoeType = shoeType;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Shoe type: " + shoeType);
    }
}
