package project_photo.back;

import java.awt.Image;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.function.Consumer;
import javax.imageio.ImageIO;

/** Сервер: принимает картинки в папку images и отдаёт список/масштаб для интерфейса. */
public class PhotoServer {
    public static final int PORT = 5555;
    public static final File IMAGES = new File("images");

    private final Consumer<String> onReceived;

    public PhotoServer(Consumer<String> onReceived) {
        this.onReceived = onReceived;
        IMAGES.mkdirs();
    }

    public static void send(File file, String host) throws IOException {
        try (Socket socket = new Socket(host, PORT);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {
            out.writeUTF(file.getName());
            Files.copy(file.toPath(), out);
        }
    }

    public static String[] listFiles() {
        String[] files = IMAGES.list();
        if (files == null) {
            return new String[0];
        }
        Arrays.sort(files);
        return files;
    }

    public static Image loadImage(File file, int maxWidth, int maxHeight) throws IOException {
        Image source = ImageIO.read(file);
        if (source == null) {
            return null;
        }
        double scale = Math.min(1.0, Math.min(
                (double) maxWidth / source.getWidth(null),
                (double) maxHeight / source.getHeight(null)));
        return scale >= 1.0 ? source : source.getScaledInstance(
                (int) (source.getWidth(null) * scale),
                (int) (source.getHeight(null) * scale), Image.SCALE_SMOOTH);
    }

    public void start() {
        Thread thread = new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                while (true) {
                    Socket socket = serverSocket.accept();
                    new Thread(() -> receive(socket)).start();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }, "photo-server");
        thread.setDaemon(true);
        thread.start();
    }

    private void receive(Socket socket) {
        try (Socket s = socket; DataInputStream in = new DataInputStream(s.getInputStream())) {
            String name = in.readUTF();
            String ext = name.contains(".") ? name.substring(name.lastIndexOf('.')) : "";
            File target = new File(IMAGES, System.currentTimeMillis() + "_" + s.getPort() + ext);
            Files.copy(in, target.toPath());
            onReceived.accept(target.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
