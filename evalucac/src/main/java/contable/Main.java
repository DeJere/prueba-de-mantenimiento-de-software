package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

public class Main extends JFrame implements ActionListener {
    private final JTextField[] first = new JTextField[5];
    private final JTextField[] second = new JTextField[5];
    private final JLabel[] results = new JLabel[5];

    public Main() {
        super("Sistema de Gestion Contable v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Facturación", panel(0, "Subtotal ($)", "Descuento ($)", "500", "50",
                "Total = base imponible + IVA (15% de la base). Base = subtotal - descuento."));
        tabs.addTab("Descuentos", panel(1, "Precio ($)", "Descuento (%)", "100", "10",
                "Precio final = precio original menos el descuento porcentual."));
        tabs.addTab("Nómina", panel(2, "Sueldo ($)", "Aporte personal ($)", "600", "60",
                "Sueldo neto = sueldo menos aporte personal."));
        tabs.addTab("Inventario", panel(3, "Stock inicial", "Unidades vendidas", "100", "20",
                "Stock final = stock inicial menos unidades vendidas."));
        tabs.addTab("Utilidades", panel(4, "Ingresos ($)", "Gastos ($)", "1000", "400",
                "Utilidad = ingresos menos gastos."));

        add(tabs);
        setSize(690, 350);
        setLocationRelativeTo(null);
    }

    private JPanel panel(int index, String label1, String label2, String def1, String def2, String regla) {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel inputs = new JPanel(new GridLayout(2, 2, 8, 8));
        JTextField field1 = new JTextField(def1);
        JTextField field2 = new JTextField(def2);
        inputs.add(new JLabel(label1));
        inputs.add(field1);
        inputs.add(new JLabel(label2));
        inputs.add(field2);
        root.add(inputs, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2, 1, 8, 8));
        center.add(new JLabel("<html>Regla: " + regla + "</html>"));
        JLabel resultLabel = new JLabel("Resultado: \u2014");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        center.add(resultLabel);
        root.add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton calcBtn = new JButton("Calcular");
        JButton clearBtn = new JButton("Limpiar");
        buttons.add(calcBtn);
        buttons.add(clearBtn);
        root.add(buttons, BorderLayout.SOUTH);

        first[index] = field1;
        second[index] = field2;
        results[index] = resultLabel;

        calcBtn.setActionCommand("C" + index);
        clearBtn.setActionCommand("L" + index);
        calcBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        return root;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        int index = Integer.parseInt(cmd.substring(1));

        if (cmd.startsWith("L")) {
            first[index].setText("");
            second[index].setText("");
            results[index].setText("Resultado: \u2014");
            return;
        }

        try {
            double a = Double.parseDouble(first[index].getText().trim());
            double b = Double.parseDouble(second[index].getText().trim());
            validar(index, a, b);
            double res = calcular(index, a, b);
            String fmt = "$%.2f";
            if (index == 3) {
                fmt = "%.0f unidades";
            }
            results[index].setText("Resultado: " + String.format(Locale.US, fmt, res));
        } catch (IllegalArgumentException ex) {
            results[index].setText("Resultado: \u2014");
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.");
        }
    }

    private void validar(int index, double a, double b) {
        if (!Double.isFinite(a)) {
            throw new IllegalArgumentException();
        }
        if (!Double.isFinite(b)) {
            throw new IllegalArgumentException();
        }
        if (a < 0) {
            throw new IllegalArgumentException();
        }
        if (b < 0) {
            throw new IllegalArgumentException();
        }
        if (index == 1 && b > 100.0) {
            throw new IllegalArgumentException();
        }
        if (index == 0 && b > a) {
            throw new IllegalArgumentException();
        }
        if (index == 2 && b > a) {
            throw new IllegalArgumentException();
        }
        if (index == 3 && b > a) {
            throw new IllegalArgumentException();
        }
        if (index == 3 && a != Math.rint(a)) {
            throw new IllegalArgumentException();
        }
        if (index == 3 && b != Math.rint(b)) {
            throw new IllegalArgumentException();
        }
    }

    private double calcular(int index, double a, double b) {
        if (index == 0) {
            return Facturacion.calcular(a, b);
        }
        if (index == 1) {
            return Descuentos.calcular(a, b);
        }
        if (index == 2) {
            return Nomina.calcular(a, b);
        }
        if (index == 3) {
            return Inventario.calcular(a, b);
        }
        return Utilidades.calcular(a, b);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.setVisible(true);
    }
}
