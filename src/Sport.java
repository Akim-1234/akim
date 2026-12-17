
public class Sport {
    private String sportName;
    private String category;
    private int duration;

    // Constructor
    public Sport(String sportName, String category, int duration) {
        this.sportName = sportName;
        this.category = category;
        this.duration = duration;
    }

    // Getters and Setters
    public String getSportName() {
        return sportName;
    }

    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Method
    public void displayInfo() {
        System.out.println("Sport: " + sportName);
        System.out.println("Category: " + category);
        System.out.println("Duration: " + duration + " minutes");
    }
}
