
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Tema2
{
    public static void main(String[] args) {

        JFrame f = new JFrame("Aplicatie de desenare");
        f.setSize(800, 600);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        PanelDesen panelDesen = new PanelDesen();

        f.add(panelDesen);

        f.setVisible(true);
    }
}

class PanelDesen extends JPanel
{
    public PanelDesen()
    {
        this.setBackground(new Color(240, 240, 240));
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        g.setColor(Color.WHITE);
        g.fillRoundRect(15, 15, 755, 530, 5, 5);

        g.setColor(Color.LIGHT_GRAY);
        g.drawRoundRect(15, 15, 755, 530, 5, 5);

        g.setColor(Color.DARK_GRAY);
        g.setFont(new Font("Arial", Font.PLAIN, 13));
        g.drawString("Edit the latex equation online and then save it as an image.", 30, 40);

        g.setColor(Color.GRAY);
        g.drawString("Example:", 30, 67);

        g.setColor(Color.RED);
        g.drawString("When a != 0, there are two solutions to ax^2 + bx + c = 0", 90, 67);

        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(30, 82, 755, 82);

        g.setColor(new Color(255, 246, 210));
        g.fillRoundRect(30, 92, 725, 40, 5, 5);

        g.setColor(new Color(170, 125, 35));
        g.drawString("! You have requested to open a file from Google Drive.", 45, 116);
        g.drawString("Due to browser blocking pop-up we couldn't log you in. Try Again", 45, 126);

        g.setColor(Color.WHITE);
        g.fillRect(30, 142, 725, 85);

        g.setColor(Color.LIGHT_GRAY);
        g.drawRect(30, 142, 725, 85);

        g.setColor(Color.BLACK);
        g.drawString("When a != 0, there are two solutions to ax^2 + bx + c = 0", 40, 165);

        g.setColor(new Color(0, 100, 255));
        g.fillRoundRect(30, 245, 20, 12, 10, 10);

        g.setColor(Color.WHITE);
        g.fillOval(40, 247, 8, 8);

        g.setColor(Color.GRAY);
        g.drawString("Render as you type", 58, 256);

        g.setColor(new Color(75, 165, 225));
        g.fillRoundRect(680, 238, 75, 30, 5, 5);

        g.setColor(Color.WHITE);
        g.drawString("Render", 697, 257);

        g.setColor(Color.GRAY);
        g.drawString("Result Width", 30, 292);

        g.setColor(new Color(215, 220, 225));
        g.fillRoundRect(120, 283, 630, 6, 5, 5);

        g.setColor(new Color(0, 100, 255));
        g.fillOval(740, 278, 16, 16);

        g.setColor(new Color(247, 248, 250));
        g.fillRect(30, 307, 725, 220);

        g.setColor(Color.DARK_GRAY);
        g.setFont(new Font("Serif", Font.PLAIN, 16));
        g.drawString("When a != 0, there are two solutions to ax^2 + bx + c = 0 and they are", 45, 340);

        g.setFont(new Font("Serif", Font.ITALIC, 20));
        g.drawString("x =", 350, 425);

        g.drawString("-b +/- sqrt(b2 - 4ac)", 395, 400);

        g.drawLine(390, 408, 570, 408);

        g.drawString("2a", 470, 435);
    }
}
