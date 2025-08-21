package phucngo.personal.datetime_custom;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.LocalDateTime;

@Converter(autoApply = true) // Automatically apply this converter for SimpleDateTime fields
public class SimpleDateTimeConverter implements AttributeConverter<SimpleDateTime, LocalDateTime> {

    @Override
    public LocalDateTime convertToDatabaseColumn(SimpleDateTime simpleDateTime) {
        return simpleDateTime != null ? simpleDateTime.getValue() : null;
    }

    @Override
    public SimpleDateTime convertToEntityAttribute(LocalDateTime localDateTime) {
        return localDateTime != null ? new SimpleDateTime(localDateTime) : null;
    }
}
