package ucu.edu.apps.decorators;

public abstract class AbstractDocumentDecorator implements Document {

    private final Document document;

    public AbstractDocumentDecorator(Document document) {
        this.document = document;
    }

    @Override
    public String parse() {
        return document.parse();
    }

    @Override
    public String getGcsPath() {
        return document.getGcsPath();
    }
}
