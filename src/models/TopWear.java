package models;

public class TopWear extends ClothingItem{
    private String topType;

    public TopWear(int id, String name, String size, String color, String season, String topType){
        super(id, name, "Top", size, color, season);
        this.topType = topType;
    }

    public String getTopType(){
        return topType;
    }
    public void setTopType(String topType){
        this.topType = topType;
    }

    //display clothing information
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Top type: " + topType);
    }
}
