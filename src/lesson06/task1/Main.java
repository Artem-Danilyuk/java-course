package lesson06.task1;

import javax.swing.*;
import java.awt.*;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.nio.file.Files;

public class Main extends JFrame {
    static final String HOST = "localhost";
    static final int PORT = 5555;

    private final JLabel preview = new JLabel("Картинка не выбрана", SwingConstants.CENTER);
    private File selectedFile;

    public Main() {
        super("Клиент");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton chooseButton = new JButton("Выбрать файл");
        JButton sendButton = new JButton("Отправить");
        chooseButton.addActionListener(e -> chooseFile());
        sendButton.addActionListener(e -> sendFile());

        JPanel buttons = new JPanel();
        buttons.add(chooseButton);
        buttons.add(sendButton);

        preview.setPreferredSize(new Dimension(400, 300));

        add(buttons, BorderLayout.NORTH);
        add(preview, BorderLayout.CENTER);

        setSize(500, 420);
        setLocationRelativeTo(null);
    }

    private void chooseFile() {
        FileDialog dialog = new FileDialog(this, "Выберите картинку", FileDialog.LOAD);
        dialog.setVisible(true);

        if (dialog.getFile() == null) {
            return;
        }
        selectedFile = new File(dialog.getDirectory(), dialog.getFile());
        showPreview(selectedFile);
    }

    private void showPreview(File file) {
        ImageIcon icon = new ImageIcon(file.getPath());
        int width = icon.getIconWidth();
        int height = icon.getIconHeight();
        if (width <= 0 || height <= 0) {
            preview.setIcon(null);
            preview.setText("Не удалось прочитать картинку");
            return;
        }

        double scale = Math.min(1.0, Math.min(380.0 / width, 280.0 / height));
        Image image = icon.getImage().getScaledInstance(
                (int) (width * scale), (int) (height * scale), Image.SCALE_SMOOTH);

        preview.setText("");
        preview.setIcon(new ImageIcon(image));
    }

    private void sendFile() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Сначала выберите картинку");
            return;
        }

        try (Socket socket = new Socket(HOST, PORT);
             DataOutputStream out = new DataOutputStream(socket.getOutputStream())) {

            out.writeUTF(selectedFile.getName());
            Files.copy(selectedFile.toPath(), out);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Не удалось отправить файл:\n" + e.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Файл отправлен");
    }

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}