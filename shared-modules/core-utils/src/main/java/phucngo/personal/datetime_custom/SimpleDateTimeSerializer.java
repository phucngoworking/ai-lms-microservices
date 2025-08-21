package phucngo.personal.datetime_custom;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class SimpleDateTimeSerializer extends JsonSerializer<SimpleDateTime> {

    @Override
    public void serialize(SimpleDateTime simpleDateTime, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeString(simpleDateTime.toString()); // uses your existing formatter
    }
}
