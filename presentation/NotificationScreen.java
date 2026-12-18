package presentation;

import java.awt.AWTException;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.awt.MenuItem;
import java.awt.PopupMenu;

public class NotificationScreen {

    private static final int ICON_SIZE = 16;
    private TrayIcon trayIcon;
    private volatile Runnable onClick = () -> { };

    public NotificationScreen() {
        if (!SystemTray.isSupported()) {
            return;
        }

        BufferedImage icon = new BufferedImage(
            ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = icon.createGraphics();
        g.setColor(Color.RED);
        g.fillOval(0, 0, ICON_SIZE - 1, ICON_SIZE - 1);
        g.dispose();

        trayIcon = new TrayIcon(icon, "UKH Parking");
        trayIcon.setImageAutoSize(true);
        trayIcon.addActionListener(event -> onClick.run());
        PopupMenu menu = new PopupMenu();
        MenuItem open = new MenuItem("Open latest message");
        open.addActionListener(event -> onClick.run());
        menu.add(open);
        trayIcon.setPopupMenu(menu);

        try {
            SystemTray tray = SystemTray.getSystemTray();
            tray.add(trayIcon);
            Runtime.getRuntime().addShutdownHook(
                new Thread(() -> tray.remove(trayIcon)));
        } catch (AWTException e) {
            trayIcon = null;
        }
    }

    public void showNewMessage(String details, Runnable onClick) {
        this.onClick = onClick;
        if (trayIcon == null) {
            System.out.println("You have a new message! " + details);
            return;
        }
        trayIcon.displayMessage(
            "UKH Parking: new message",
            details,
            TrayIcon.MessageType.INFO);
    }

    public void showMessage(String text) {
        SwingUtilities.invokeLater(() ->
            JOptionPane.showMessageDialog(
                null, text, "UKH Parking", JOptionPane.INFORMATION_MESSAGE));
    }
}