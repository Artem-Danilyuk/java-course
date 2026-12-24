package project_photo.front;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import project_photo.back.PhotoServer;

/** Окно клиента: выбор картинки, предпросмотр и отправка на сервер. */
public class ClientWindow extends JFrame {
    private final JLabel preview = new JLabel("Картинка не выбрана", SwingConstants.CENTER);
    private File selectedFile;

    public ClientWindow() {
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
        showPreview();
    }

    private void showPreview() {
        try {
            Image image = PhotoServer.loadImage(selectedFile, 380, 280);
            preview.setIcon(image == null ? null : new ImageIcon(image));
            preview.setText(image == null ? "Не удалось прочитать картинку" : "");
        } catch (IOException e) {
            preview.setIcon(null);
            preview.setText("Не удалось прочитать картинку");
        }
    }

    private void sendFile() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Сначала выберите картинку");
            return;
        }
        try {
            PhotoServer.send(selectedFile, "localhost");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Не удалось отправить файл:\n" + e.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Файл отправлен");
    }

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        SwingUtilities.invokeLater(() -> new ClientWindow().setVisible(true));
    }
}
