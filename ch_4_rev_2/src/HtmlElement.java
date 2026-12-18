public class HtmlElement extends HtmlTag{

    private String tagName;
    private String startTag;
    private String endTag;
    private String tagBody;

    public HtmlElement(String tagName, String startTag, String endTag, String tagBody) {
        this.tagName = tagName;
        this.startTag = startTag;
        this.endTag = endTag;
        this.tagBody = tagBody;
    }
}
