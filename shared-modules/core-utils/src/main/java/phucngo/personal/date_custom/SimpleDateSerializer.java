package phucngo.personal.date_custom;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

public class SimpleDateSerializer extends JsonSerializer<SimpleDate> {

    @Override
    public void serialize(SimpleDate simpleDate, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeString(simpleDate.toString()); // uses your existing formatter

    }
}
