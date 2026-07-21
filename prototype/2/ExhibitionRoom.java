public class ExhibitionRoom {
    private Map<String, ExhibitItem> placed = new HashMap<>();

    public void placeItem(String itemId, ExhibitType type, double height, double width, long ageInYears, String extraData) {
        ExhibitItem item;
        switch (type) {
            case PAINTING:
                item = new PaintingItem(height, width, ageInYears, extraData); // extraData = author
                break;
            case SCULPTURE:
                item = new SculptureItem(height, width, ageInYears, extraData); // extraData = material
                break;
            default:
                throw new IllegalArgumentException("Unknown exhibit type");
        }
        placed.put(itemId, item);
    }
} // Exhibit types may expand (e.g., digital displays, interactive models) and require customizable duplication from base examples.
