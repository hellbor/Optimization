import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.io.RandomAccessFile;
import java.io.IOException;

public class MainSource {
    public static void main(String[] args) {
        String sourceFile = "source.bin";
        String destFile = "copy.bin";

        try (
                RandomAccessFile srcFile = new RandomAccessFile(sourceFile, "r");
                FileChannel srcChannel = srcFile.getChannel();

                RandomAccessFile dstFile = new RandomAccessFile(destFile, "rw");
                FileChannel dstChannel = dstFile.getChannel()
        ) {

            ByteBuffer buffer = ByteBuffer.allocate(1024);
            int bytesRead;

            while ((bytesRead = srcChannel.read(buffer)) != -1) {
                buffer.flip();
                dstChannel.write(buffer);
                buffer.clear();
            }
            System.out.println("Файл успешно скопирован: " + destFile);
        } catch (IOException e) {
            System.err.println("Ошибка при копировании файла: " + e.getMessage());
        }
    }
}