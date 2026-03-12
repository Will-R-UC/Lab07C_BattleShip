import javax.swing.*;
import java.awt.*;

public class BattleshipButton extends JButton {

    private final Font font = new Font("Roboto", Font.PLAIN, 18);

    BattleshipButton() {
        setFont(font);
        setDisplayStyle("FREE");
    }

    public void setDisplayStyle(String style) {
        switch (style) {
            case "HIT" -> {
                setText("❌");
                setOpaque(false);
                setEnabled(false);
            }
            case "MISS" -> {
                setText("M");
                setOpaque(true);
                setBackground(Color.YELLOW);
                setEnabled(false);
            }
            case "FREE" -> {
                setText("🌊");
                setOpaque(false);
                setBackground(Color.WHITE);
                setEnabled(true);
            }
        }
    }
}
