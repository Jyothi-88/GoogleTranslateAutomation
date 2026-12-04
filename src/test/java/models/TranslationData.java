package models;

public class TranslationData {

    private String text;
    private String language;

    public TranslationData() {
    }

    public TranslationData(String text, String language) {
        this.text = text;
        this.language = language;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "TranslationData{" +
                "text='" + text + '\'' +
                ", language='" + language + '\'' +
                '}';
    }
}
