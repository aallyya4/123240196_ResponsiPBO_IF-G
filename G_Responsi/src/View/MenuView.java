package view;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {
    public JButton btnBarang = new JButton("Data Barang");
    public JButton btnSupplier = new JButton("Data Supplier");
    public JButton btnLogout = new JButton("Logout");

    public MenuView(String user) {
        setTitle("Menu Page");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Selamat Datang! (" + user + ")");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(20, 20, 350, 30);
        add(lblTitle);

        JLabel lblSubtitle = new JLabel("Silakan pilih untuk melanjutkan.");
        lblSubtitle.setBounds(20, 50, 350, 20);
        add(lblSubtitle);

        btnBarang.setBounds(20, 90, 340, 30);
        add(btnBarang);

        btnSupplier.setBounds(20, 130, 340, 30);
        add(btnSupplier);

        btnLogout.setBounds(20, 170, 340, 30);
        add(btnLogout);
    }
}