package tec.tec22.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FileReadRequest {

    @NotEmpty(message = "Имя файла не может быть пустым")
    String[] fileNames;
}
