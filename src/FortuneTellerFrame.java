import javax.swing.*;
import java.awt.*;

public class FortuneTellerFrame extends JFrame {

    String[] fortunes = {
            "You will soon find what you’re looking for—right after buying a replacement for it.",
            "A great opportunity approaches… unfortunately, it requires getting out of bed.",
            "Your future is bright. Sunglasses are recommended, but you will lose them immediately.",
            "Wealth is in your path. Sadly, it belongs to someone walking in front of you.",
            "You will master patience—mainly while waiting for food.",
            "A mysterious stranger will change your life. It’s probably just someone asking for directions.",
            "You will make a bold decision today. It will be immediately questioned by everyone you know.",
            "Luck favors you this week. Skill continues to avoid you.",
            "Your talents will be recognized—mostly by yourself.",
            "You will soon receive good news. The bad news will arrive first, for dramatic effect.",
            "An exciting journey lies ahead. It involves traffic.",
            "You will achieve balance in life… briefly, before something spills."
    };

    int lastIndex = -1;

    public FortuneTellerFrame() {
        setTitle("Fortune Teller Nassar");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLayout(new BorderLayout());


        ImageIcon rawIcon = new ImageIcon("fortune_teller.png");
        Image scaledImage = rawIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaledImage);


        // --- TOP PANEL ---
        JPanel topPanel = new JPanel();
        JLabel titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);

        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);

        // --- MIDDLE PANEL ---
        JPanel middlePanel = new JPanel();
        JTextArea fortuneArea = new JTextArea(10, 40);
        JScrollPane scrollPane = new JScrollPane(fortuneArea);
        middlePanel.add(scrollPane);
        add(middlePanel, BorderLayout.CENTER);

        // --- BOTTOM PANEL ---
        JPanel bottomPanel = new JPanel();
        JButton readButton = new JButton("Read My Fortune!");
        JButton quitButton = new JButton("Quit");
        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);


        //Fortune button
        readButton.addActionListener(e -> {
            int newIndex;

            do {
                newIndex = (int)(Math.random() * fortunes.length);
            } while (newIndex == lastIndex);

            lastIndex = newIndex;
            fortuneArea.append(fortunes[newIndex] + "\n");
        });

        //Quit button
        quitButton.addActionListener(e -> System.exit(0));

        //Fonts
        Font titleFont = new Font("Serif", Font.BOLD, 36);
        Font buttonFont = new Font("Arial", Font.PLAIN, 18);
        Font fortuneFont = new Font("Arial", Font.ITALIC, 16);

        titleLabel.setFont(titleFont);
        readButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);
        fortuneArea.setFont(fortuneFont);

        //Toolkit
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        int width = (int)(screenSize.width * 0.75);
        int height = (int)(screenSize.height * 0.75);
        setSize(width, height);

        int x = (screenSize.width - width) / 2;
        int y = (screenSize.height - height) / 2;
        setLocation(x, y);


        pack();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FortuneTellerFrame frame = new FortuneTellerFrame();
            frame.setVisible(true);
        });
    }
}
