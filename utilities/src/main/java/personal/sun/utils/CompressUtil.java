package personal.sun.utils;

import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

public class CompressUtil {

    public static byte[] encoderBase64(final byte[] origin){
        Objects.requireNonNull(origin, "The origin is null");
        return Base64.getEncoder().encode(origin);
    }

    public static byte[] decoderBase64(final byte[] base64Bytes){
        Objects.requireNonNull(base64Bytes, "The base64 b0ytes is null");
        return Base64.getDecoder().decode(base64Bytes);
    }

    /**
     * Compress a fold to a .targz file
     * @param needBeCompressPath The fold path that need to compress
     * @return A ByteArrayOutPutStream
     */
    public static ByteArrayOutputStream targz(final Path needBeCompressPath) {
        if (!Files.exists(needBeCompressPath) || !Files.isDirectory(needBeCompressPath))
            throw new IllegalArgumentException("Not a dir path");
        ByteArrayOutputStream fileOutputStream = new ByteArrayOutputStream();
        try (TarArchiveOutputStream tarArchiveOutputStream = new TarArchiveOutputStream(new GZIPOutputStream(fileOutputStream))) {
            addFileToTar(tarArchiveOutputStream, needBeCompressPath.toFile(), "");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return fileOutputStream;
    }

    private static void addFileToTar(TarArchiveOutputStream tarOut, File file, String base) throws IOException {
        // 创建一个 tar 归档条目
        String entryName = base + file.getName();
        TarArchiveEntry tarEntry = new TarArchiveEntry(file, entryName);

        // 添加条目到 tar 文件
        tarOut.putArchiveEntry(tarEntry);

        if (file.isFile()) {
            // 如果是文件，将文件内容写入到 tar 文件中
            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                tarOut.write(buffer, 0, len);
            }
            fis.close();
            tarOut.closeArchiveEntry();
        } else if (file.isDirectory()) {
            // 如果是目录，递归调用添加目录下的文件到 tar 文件中
            tarOut.closeArchiveEntry();
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    addFileToTar(tarOut, child, entryName + "/");
                }
            }
        }
    }
}
