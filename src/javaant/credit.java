package javaant;

import javax.swing.*;
import java.awt.*;

public class credit extends JPanel {

    credit() {

        setLayout(null);
        setBackground(new Color(238, 241, 255));

        // Heading
        JLabel heading = new JLabel("MEET OUR TEAM", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(40, 40, 40));
        heading.setBounds(350, 30, 600, 35);
        add(heading);
        
        // Team Name
        JLabel teamName = new JLabel("TEAM ORION", JLabel.CENTER);
        teamName.setFont(new Font("Arial", Font.BOLD, 30));
        teamName.setForeground(new Color(23, 74, 139));
        teamName.setBounds(350, 80, 600, 35);
        add(teamName);

        JLabel subtitle = new JLabel(
            "The Developers Behind Electricity Billing System",
            JLabel.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(Color.DARK_GRAY);
        subtitle.setBounds(300, 125, 700, 30);
        add(subtitle);

        // Team Panel
        JPanel teamPanel = new JPanel();
        teamPanel.setLayout(new GridLayout(1, 3, 35, 0));
        teamPanel.setBounds(100, 180, 1100, 430);
        teamPanel.setBackground(new Color(238, 241, 255));
        add(teamPanel);

        // Member 1
        teamPanel.add(createMember(
            "Kazi Saidul Islam",
            "316",
            "member6.png",
            "Batch- 69"
        ));

        // Member 2
        teamPanel.add(createMember(
            "Taqi Uddin Bhuiyan",
            "310",
            "member5.png",
            "Batch- 69"
        ));

        // Member 3
        teamPanel.add(createMember(
            "Al-Shahriar Ovik",
            "300",
            "member4.png",
            "Batch- 69"
        ));

        // Footer
        JLabel footer = new JLabel(
            "Thank You For Visiting Our Project!",
            JLabel.CENTER
        );
        footer.setFont(new Font("Arial", Font.BOLD, 20));
        footer.setForeground(new Color(84, 84, 84));
        footer.setBounds(300, 680, 700, 40);
        add(footer);
    }

    // Member Card
    private JPanel createMember(
        String name,
        String roll,
        String imageName,
        String designation
    ) {

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createLineBorder(
                new Color(210, 210, 210), 1
            )
        );

        // Member Image
        JLabel photo = new JLabel();
        photo.setHorizontalAlignment(JLabel.CENTER);
        photo.setBounds(65, 35, 220, 220);

        java.net.URL imageURL = getClass().getResource(
            "/icon/icon/" + imageName
        );

        if (imageURL != null) {

            ImageIcon icon = new ImageIcon(imageURL);

            Image img = icon.getImage().getScaledInstance(
                220, 220, Image.SCALE_SMOOTH
            );

            photo.setIcon(new ImageIcon(img));

        } else {

            photo.setText(name.substring(0, 1));
            photo.setFont(new Font("Arial", Font.BOLD, 65));
            photo.setOpaque(true);
            photo.setBackground(new Color(220, 225, 235));
        }

        card.add(photo);

        // Name
        JLabel memberName = new JLabel(name, JLabel.CENTER);
        memberName.setFont(new Font("Arial", Font.BOLD, 25));
        memberName.setBounds(20, 275, 310, 35);
        card.add(memberName);

        // Roll
        JLabel memberRoll = new JLabel(
            "Roll No: " + roll,
            JLabel.CENTER
        );
        memberRoll.setFont(new Font("Arial", Font.PLAIN, 18));
        memberRoll.setBounds(20, 320, 310, 25);
        card.add(memberRoll);

        // Designation
        JLabel memberDesignation = new JLabel(
            designation,
            JLabel.CENTER
        );
        memberDesignation.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );
        memberDesignation.setForeground(Color.GRAY);
        memberDesignation.setBounds(20, 355, 310, 25);
        card.add(memberDesignation);

        return card;
    }
}