public class ExhibitItem {
    double height;
    double width;
    long ageInYears;

    public ExhibitItem(double height, double width, long ageInYears) {
        this.height = height;
        this.width = width;
        this.ageInYears = ageInYears;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public long getAgeInYears() {
        return ageInYears;
    }

    public void setAgeInYears(long ageInYears) {
        this.ageInYears = ageInYears;
    }

    public double getCulturalScore() {
        return (height * width) / 8.0 + ageInYears * 0.03;
    }
}
