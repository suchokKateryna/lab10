package ucu.edu.apps.decorators;

import lombok.Setter;

public class MockedDocument implements Document {

    @Setter
    public String gcsPath;

    @Override
    public String parse() {
        return "Mocked parse result for path: " + gcsPath;
    }

    @Override
    public String getGcsPath() {
        return gcsPath;
    }
}
