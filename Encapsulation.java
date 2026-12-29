//Encapsulation
public class Encapsulation {
    private String text;
    private int textlength;

    public Encapsulation(String text) {
        this.text = text;
        this.textlength = text.length();
    }

    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public int getTextLength() {
        return  textlength;
    }
    public void setTextLength(int textlength) {
        this.textlength = textlength;
    }
    
}
