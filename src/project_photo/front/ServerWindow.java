package project_photo.front;

import java.awt.Component;
import java.awt.Image;
import java.io.IOException;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import project_photo.back.PhotoServer;

/** Окно сервера: список миниатюр и просмотр выбранной картинки. */
public class ServerWindow extends JFrame {
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> fileList = new JList<>(listModel);

    public ServerWindow() {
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
        refresh();
    }

    public void refresh() {
        listModel.clear();
        for (String name : PhotoServer.listFiles()) {
            listModel.addElement(name);
        }
    }

    private void openImage(String name) {
        try {
            Image image = PhotoServer.loadImage(new java.io.File(PhotoServer.IMAGES, name), 800, 600);
            if (image == null) {
                return;
            }
            JFrame frame = new JFrame(name);
            frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            frame.add(new JLabel(new ImageIcon(image)));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private final class ThumbnailRenderer extends JLabel implements ListCellRenderer<String> {
        ThumbnailRenderer() {
            setHorizontalAlignment(CENTER);
            setOpaque(true);
            setBorder(new EmptyBorder(5, 5, 5, 5));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends String> list, String value,
                                                      int index, boolean isSelected,
                                                      boolean cellHasFocus) {
            try {
                Image thumb = PhotoServer.loadImage(new java.io.File(PhotoServer.IMAGES, value), 160, 120);
                setIcon(thumb == null ? null : new ImageIcon(thumb));
            } catch (IOException e) {
                setIcon(null);
            }
            setToolTipText(value);
            setBackground(isSelected ? list.getSelectionBackground() : list.getBackground());
            return this;
        }
    }

    public static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        SwingUtilities.invokeLater(() -> {
            ServerWindow window = new ServerWindow();
            new PhotoServer(name -> SwingUtilities.invokeLater(window::refresh)).start();
            window.setVisible(true);
        });
    }
}
