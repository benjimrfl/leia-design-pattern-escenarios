public class PaintingItem extends ExhibitItem {
    String author;

    public PaintingItem(double height, double width, long ageInYears, String author) {
        super(height, width, ageInYears);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public double getCulturalScore() {
        return (height * width) / 4.0 + ageInYears * 0.015 + author.length() * 0.2;
    }
}
