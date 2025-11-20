package ucu.edu.apps.decorators;

import lombok.SneakyThrows;

public class TimedDocument extends AbstractDocumentDecorator {

    public TimedDocument(Document document) {
        super(document);
    }

    @Override
    @SneakyThrows
    public String parse() {
        long startTime = System.currentTimeMillis();

        String parsed = super.parse();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;
        
        System.out.println("Document parsing time: " + executionTime + " ms");

        return parsed;
    }

}