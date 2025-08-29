public class DefaultStreamRule implements StreamRule {
    String id;
    String field;
    String value;
    boolean inverted;
    String streamId;
    String contentPack;
    String description;

    public String getId() {
        return id;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }

    public Boolean getInverted() {
        return inverted;
    }

    public String getStreamId() {
        return streamId;
    }

    public String getContentPack() {
        return contentPack;
    }

    public String getDescription() {
        return description;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setInverted(Boolean inverted) {
        this.inverted = inverted;
    }

    public void setContentPack(String contentPack) {
        this.contentPack = contentPack;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, Object> asMap() {
        return new Map<>();
    }
}