import javax.swing.*;
import java.awt.*;

public class GridBagForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GridBagLayout Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        Container container = frame.getContentPane();
        container.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        container.add(new JLabel("Enter Name"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        container.add(new JTextField(15), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        container.add(new JLabel("Enter address"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        container.add(new JTextField(15), gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        container.add(new JLabel("Select Gender"), gbc);

        gbc.gridx = 1;
        JRadioButton male = new JRadioButton("Male");
        container.add(male, gbc);

        gbc.gridx = 2;
        JRadioButton female = new JRadioButton("Female");
        container.add(female, gbc);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        gbc.gridx = 0;
        gbc.gridy = 3;
        container.add(new JLabel("City"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        String[] cities = {"Biratnagar", "Kathmandu", "Bhaktpur", "Pokhara"};
        JList<String> cityList = new JList<>(cities);
        cityList.setVisibleRowCount(4);
        JScrollPane scrollPane = new JScrollPane(cityList);
        container.add(scrollPane, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        container.add(new JTextField(10), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        container.add(new JTextField(10), gbc);

        frame.setVisible(true);
    }
}
