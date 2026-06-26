package tec.tec22.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tec.tec22.service.interfaces.FileReaderService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Service
@RequiredArgsConstructor
@Slf4j
public class FileReaderServiceImpl implements FileReaderService {
    @Value("${app.file-storage.upload-dir}")
    private String uploadDir;

    private Path uploadPath;

    @PostConstruct
    public void init() {
        this.uploadPath = Path.of(uploadDir);
        try {
            Files.createDirectories(uploadPath);
            log.info("Папка создана милорд: {}", this.uploadPath.toAbsolutePath());
        } catch (IOException e) {
            log.error("Не удалось создать директорию для файлов: {}", this.uploadPath, e);
            throw new RuntimeException("Критическая ошибка инициализации хранилища файлов", e);

        }


    }

    @Override
    public void addFile(String fileName) {
        if (Files.exists(Path.of(uploadDir, fileName))) {
            Path fullpath = Path.of(uploadDir, fileName);
            //ЧТО ДЕЛАТЬ?????
            //fullpath

        }


    }

    public void parseFile(Path fullPath) {

        // ReadListener<T>


    }


}
