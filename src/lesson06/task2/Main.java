package lesson06.task2;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.util.Arrays;

public class Main extends JFrame {
    static final int PORT = 5555;
    static final File IMAGES = new File("images");

    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> fileList = new JList<>(listModel);

    public Main() {
        super("Сервер");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);

        fileList.setCellRenderer(new ThumbnailRenderer());
        fileList.setFixedCellHeight(130);
        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && fileList.getSelectedValue() != null) {
                openImage(fileList.getSelectedValue());
            }
        });
        add(new JScrollPane(fileList));

        IMAGES.mkdirs();
        loadFiles();
        new Thread(this::acceptClients).start();
    }

    private void acceptClients() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> receiveFile(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void receiveFile(Socket socket) {
        try (Socket s = socket; DataInputStream in = new DataInputStream(s.getInputStream())) {
            String name = in.readUTF();
            String extension = name.contains(".") ? name.substring(name.lastIndexOf('.')) : "";
            File target = new File(IMAGES, System.currentTimeMillis() + "_" + s.getPort() + extension);

            Files.copy(in, target.toPath());
            SwingUtilities.invokeLater(this::loadFiles);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFiles() {
        listModel.clear();
        String[] files = IMAGES.list();
        if (files != null) {
            Arrays.sort(files);
            for (String file : files) {
                listModel.addElement(file);
            }
        }
    }

    private ImageIcon loadImage(String name, int maxWidth, int maxHeight) {
        ImageIcon icon = new ImageIcon(new File(IMAGES, name).getPath());
        int width = icon.getIconWidth();
        int height = icon.getIconHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        double scale = Math.min(1.0, Math.min((double) maxWidth / width, (double) maxHeight / height));
        Image image = icon.getImage().getScaledInstance(
                (int) (width * scale), (int) (height * scale), Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }

    private void openImage(String name) {
        ImageIcon icon = loadImage(name, 800, 600);
        if (icon == null) {
            return;
        }
        JFrame frame = new JFrame(name);
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        frame.add(new JLabel(icon));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class ThumbnailRenderer extends JLabel implements ListCellRenderer<String> {
        ThumbnailRenderer() {
            setHorizontalAlignment(CENTER);
            setOpaque(true);
            setBorder(new EmptyBorder(5, 5, 5, 5));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends String> list, String value,
                                                      int index, boolean isSelected, boolean cellHasFocus) {
            setIcon(loadImage(value, 160, 120));
            setToolTipText(value);
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            return this;
        }
    }

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}