public class SculptureItem extends ExhibitItem {
    String material;

    public SculptureItem(double height, double width, long ageInYears, String material) {
        super(height, width, ageInYears);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public double getCulturalScore() {
        return height * 2.0 + ageInYears * 0.007 + (material.equalsIgnoreCase("marble") ? 5.0 : 2.0);
    }
}
