import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.io.RandomAccessFile;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception{
        String fileName = "input.txt";

        try (RandomAccessFile file = new RandomAccessFile(fileName, "r")) {
        FileChannel channel = file.getChannel();
        ByteBuffer buffer = ByteBuffer.allocate(1024);
            int bytesRead;
            while ((bytesRead = channel.read(buffer)) != -1) {
                buffer.flip();
                buffer.clear();
            }
            System.out.println(channel.toString());
        }


    }
}