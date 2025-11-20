package ucu.edu.apps.decorators;

public class CachedDocument extends AbstractDocumentDecorator {

    public CachedDocument(Document document) {
        super(document);
    }

    @Override
    public String parse() {
        String path = getGcsPath();
        
        String cachedResult = DBConnection.getInstance().getParsedDocument(path);
        
        if (cachedResult != null) {
            System.out.println("Cache hit! Returning cached result for path: " + path);
            return cachedResult;
        } else {
            System.out.println("Cache miss! Performing actual parse for path: " + path);
            
            String parsedResult = super.parse();

            DBConnection.getInstance().createDocument(path, parsedResult);
            
            return parsedResult;
        }
    }
}