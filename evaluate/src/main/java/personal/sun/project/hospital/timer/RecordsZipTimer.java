package personal.sun.project.hospital.timer;

import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.zip.GZIPOutputStream;

@Component
public class RecordsZipTimer {
    private static final Logger logger = LoggerFactory.getLogger(RecordsZipTimer.class);
    @Value("${hospital.record-path}")
    private String RECORD_ROOT_DIR = "records";

    @Scheduled(cron = "0 0 1 * * *")
    public void zipFolder() {
        String folderName = new DateTime().minusDays(1).toString("yyyyMMdd");
        logger.info("准备压缩 [{}] 的内容", folderName);
        Path sourceDirPath = Path.of(RECORD_ROOT_DIR, folderName);
        Path targetFilePath = Path.of(RECORD_ROOT_DIR, folderName + ".tar.gz");
        if (Files.exists(sourceDirPath)) {
            try (FileOutputStream fileOutputStream = new FileOutputStream(targetFilePath.normalize().toFile());
                 GZIPOutputStream gzipOutputStream = new GZIPOutputStream(fileOutputStream);
                 TarArchiveOutputStream tarArchiveOutputStream = new TarArchiveOutputStream(gzipOutputStream)) {
                tarArchiveOutputStream.putArchiveEntry(tarArchiveOutputStream.createArchiveEntry(sourceDirPath, "fold"));
                tarArchiveOutputStream.closeArchiveEntry();
                deleteNonNullFolder(sourceDirPath);
                logger.info("成功呢压缩 [{}] 为 [{}]", folderName, targetFilePath.getFileName());
            } catch (IOException e) {
                logger.warn(String.format("压缩 [%s] 时发生异常", folderName), e);
            }
        }
    }

    private void deleteNonNullFolder(Path dirPath) {
        try {
            Files.walkFileTree(dirPath, new DeleteFolderVisitor());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private class DeleteFolderVisitor implements FileVisitor<Path> {
        @Override
        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
            Files.delete(file);
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
            throw new IOException("unknown exception");
        }

        @Override
        public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
            Files.delete(dir);
            return FileVisitResult.CONTINUE;
        }
    }
}
