import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioButtonDemo extends JFrame implements ActionListener {
    // UI Components
    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup petGroup;
    private JLabel imageLabel;

    // File names for images (Make sure these images exist in your project folder)
    private final String[] petImages = {
        "bird.png", "cat.png", "dog.png", "rabbit.png", "pig.png"
    };

    public RadioButtonDemo() {
        // Set up the frame
        setTitle("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Create Radio Buttons
        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Group the radio buttons so only one can be selected at a time
        petGroup = new ButtonGroup();
        petGroup.add(birdButton);
        petGroup.add(catButton);
        petGroup.add(dogButton);
        petGroup.add(rabbitButton);
        petGroup.add(pigButton);

        // Add action listeners to handle selections
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // Put radio buttons in a vertical panel
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        // Create the image display label (Defaults to the pig image as shown in image.png)
        pigButton.setSelected(true);
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        updateImage("pig.png"); 

        // Add components to the frame
        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        // Frame sizing and visibility
        setSize(450, 250);
        setLocationRelativeTo(null); // Center on screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedPet = "";
        String imageFile = "";

        // Determine which button was clicked
        if (e.getSource() == birdButton) {
            selectedPet = "Bird";
            imageFile = petImages[0];
        } else if (e.getSource() == catButton) {
            selectedPet = "Cat";
            imageFile = petImages[1];
        } else if (e.getSource() == dogButton) {
            selectedPet = "Dog";
            imageFile = petImages[2];
        } else if (e.getSource() == rabbitButton) {
            selectedPet = "Rabbit";
            imageFile = petImages[3];
        } else if (e.getSource() == pigButton) {
            selectedPet = "Pig";
            imageFile = petImages[4];
        }

        // Update the image icon
        updateImage(imageFile);

        // Requirement: Display the selection using a message box
        JOptionPane.showMessageDialog(this, "You selected: " + selectedPet, 
                "Pet Selection", JOptionPane.INFORMATION_MESSAGE);
    }

    // Helper method to safely load and scale images
    private void updateImage(String filename) {
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/images/" + filename));
            // Optional: Scale image if it's too large
            Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
        } catch (Exception ex) {
            // Placeholder text if image files are missing during testing
            imageLabel.setText("[" + filename + " placeholder]");
        }
    }

    public static void main(String[] args) {
        // Run UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new RadioButtonDemo());
    }
}
