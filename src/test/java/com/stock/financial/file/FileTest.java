package com.stock.financial.file;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.apache.commons.io.FilenameUtils;
import org.junit.Test;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName: FileTest
 * @description: TODO
 * @author: gary
 * @date: Created in 9/22/22
 * @Version: 1.0
 **/
@Slf4j
public class FileTest {

    @Test
    public void aa() throws IOException {
        Path path = Paths.get("/Users/gary/Downloads/来自：iPhone");
        if (!Files.exists(path)) {
            log.warn("path is not exits.");
            return;
        }
        Path dest = Paths.get("/Users/gary/Downloads/来自：iPhone/backup");
        if (!Files.exists(dest)) {
            Files.createDirectory(dest);
        }
        File[] files = path.toFile().listFiles();
        if (files == null) {
            log.warn("files is empty.");
            return;
        }
        for (File file : files) {
            String fullFilename = file.getName();
            String filename = FilenameUtils.getBaseName(fullFilename);
            if (filename.lastIndexOf("(1)") != -1) {
                // 如果已存在，则覆盖
                Files.move(file.toPath(), Paths.get("/Users/gary/Downloads/来自：iPhone/backup/" + fullFilename),
                           StandardCopyOption.REPLACE_EXISTING);
            }
        }

    }
}
