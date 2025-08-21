package phucngo.personal.date_custom;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@JsonDeserialize(using = SimpleDateDeserializer.class)
@JsonSerialize(using = SimpleDateSerializer.class)
public class SimpleDate {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final LocalDate value;

    public SimpleDate(LocalDate value) {
        this.value = value;
    }

    public LocalDate getValue() {
        return value;
    }

    public String toString() {
        return value.format(FORMATTER);
    }

    // equals, hashCode to support serialization or value comparison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SimpleDate that)) return false;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

