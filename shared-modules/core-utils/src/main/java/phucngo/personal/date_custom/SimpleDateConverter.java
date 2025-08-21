package phucngo.personal.date_custom;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import phucngo.personal.date_custom.SimpleDate;

import java.time.LocalDate;

@Converter(autoApply = true) // Automatically apply this converter for SimpleDate fields
public class SimpleDateConverter implements AttributeConverter<SimpleDate, LocalDate> {

    @Override
    public LocalDate convertToDatabaseColumn(SimpleDate simpleDate) {
        return simpleDate != null ? simpleDate.getValue() : null;
    }

    @Override
    public SimpleDate convertToEntityAttribute(LocalDate localDate) {
        return localDate != null ? new SimpleDate(localDate) : null;
    }
}
