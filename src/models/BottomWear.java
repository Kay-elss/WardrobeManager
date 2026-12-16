package models;

public class BottomWear extends ClothingItem{
    private String bottomType;

    public BottomWear(int id, String name, String size,String color, String season, String bottomType){
        super(id, name, "Bottom", size, color, season);
        this.bottomType = bottomType;
    }

    public String getBottomType() {
        return bottomType;
    }

    public void setBottomType(String bottomType) {
        this.bottomType = bottomType;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Bottom type: " + bottomType);
    }
}
