package ucu.edu.apps;

import ucu.edu.apps.decorators.CachedDocument;
import ucu.edu.apps.decorators.MockedDocument;
import ucu.edu.apps.decorators.TimedDocument;

public class Main {
    public static void main(String[] args) {
        
        MockedDocument document = new MockedDocument();
        document.gcsPath = "Test/path";
        System.out.println(document.parse());

        CachedDocument cachedDocument = new CachedDocument(document);
        document.parse();
        System.out.println(cachedDocument.parse());

        TimedDocument timedDocument = new TimedDocument(cachedDocument);
        System.err.println(timedDocument.parse());
    }
}