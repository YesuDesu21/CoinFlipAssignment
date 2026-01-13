import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

void main() {
    JFrame frame = new JFrame();
    frame.setTitle("Flip Coin");
    frame.setSize(600, 500);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new BorderLayout());
    frame.setLocationRelativeTo(null);

    //Buttons
    JPanel buttonPanel = new JPanel();
    //buttonPanel.setPreferredSize(new Dimension(600, 100));

    Button runButton = new Button("Run");
    buttonPanel.add(runButton);

    frame.add(buttonPanel, BorderLayout.NORTH);

    //Show results
    JPanel outcomePanel = new JPanel(new BorderLayout());
    outcomePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    outcomePanel.setBackground(Color.white);

    JTextArea textArea = new JTextArea();
    textArea.setEditable(false);
    textArea.setMargin(new Insets(5, 5, 5, 5));
    textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

    //Results after button is clicked
    runButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            FlipCoin coinFlippedOutput = new FlipCoin();
            textArea.setText("");

            List<String> results = coinFlippedOutput.displayOutcomes();

            for (String s : results) {
                textArea.append(s + "\n");
            }
        }
    });

    JScrollPane scrollPane = new JScrollPane(textArea);
    outcomePanel.add(scrollPane, BorderLayout.CENTER);

    frame.add(outcomePanel, BorderLayout.CENTER);

    frame.setVisible(true);
}