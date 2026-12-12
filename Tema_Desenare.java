
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Tema_Desenare {

    public static void main(String[] args) {

        JFrame f = new JFrame("Aplicatie Desenare");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PanouDesen panelDesen = new PanouDesen();
        f.add(panelDesen, BorderLayout.CENTER);

        JPanel pb = new JPanel();
        JButton b = new JButton("Deseneaza");
        pb.add(b);
        f.add(pb, BorderLayout.SOUTH);

        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelDesen.activeazaDesen();
            }
        });

        f.pack();
        f.setResizable(false);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

class PanouDesen extends JPanel {

    private boolean arataDesen = false;

    public PanouDesen() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(new Color(255, 255, 230));
    }

    public void activeazaDesen() {
        arataDesen = true;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (arataDesen == false) return;

        g.setColor(Color.RED);

        for (int i = 0; i <= 50; i++) {
            int x = i * 8 / 5;
            int y = i * 2;
            int latime = i * 324 / 50;
            int inaltime = i * 304 / 50;

            g.drawOval(x, y, latime, inaltime);
        }

        g.setColor(Color.GREEN);

        for (int i = 0; i < 18; i++) {
            int x = 414 + i * 10;
            int y = 100 + i * 10;
            int marime = 354 - i * 20;

            g.drawRect(x, y, marime, marime);
        }

        g.setColor(Color.BLUE);

        for (int x = 0; x <= 800; x += 8) {
            g.drawLine(415, 455, x, 599);
        }
    }
}
