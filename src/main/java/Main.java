import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Main extends JFrame {

    public Main() {
        setTitle("Cifrado / Descifrado");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JButton btnCifrar   = new JButton("Cifrar mensaje");
        JButton btnDescifrar = new JButton("Descifrar mensaje");

        add(btnCifrar);
        add(btnDescifrar);
        setVisible(true);

        btnCifrar.addActionListener(e -> cifrar());
        btnDescifrar.addActionListener(e -> descifrar());
    }

    private void cifrar() {
        String texto = JOptionPane.showInputDialog(this, "Introduce el texto a cifrar:");
        if (texto == null) return;
        try (PrintWriter pw = new PrintWriter(new FileWriter("cifrado.txt"))) {
            for (char c : texto.toCharArray()) {
                pw.println((int) c);
            }
            JOptionPane.showMessageDialog(this, "Mensaje cifrado guardado en cifrado.txt");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void descifrar() {
        try (BufferedReader br = new BufferedReader(new FileReader("cifrado.txt"))) {
            StringBuilder sb = new StringBuilder();
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append((char) Integer.parseInt(linea.trim()));
            }
            JOptionPane.showMessageDialog(this, "Mensaje descifrado:\n" + sb.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}