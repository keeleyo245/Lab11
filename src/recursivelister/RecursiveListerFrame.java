package recursivelister;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.*;

public class RecursiveListerFrame extends JFrame {

    private JTextArea outputArea;

    public RecursiveListerFrame() {
        setTitle("Recursive Directory Lister");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        buildGUI();
        setVisible(true);
    }

    private void buildGUI() {

        JLabel titleLabel = new JLabel("Recursive Directory Lister", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton startButton = new JButton("Start");
        JButton quitButton = new JButton("Quit");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        startButton.addActionListener(e -> chooseDirectory());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void chooseDirectory() {

        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            outputArea.setText("");
            Path selectedDir = chooser.getSelectedFile().toPath();
            listDirectoryRecursive(selectedDir);
        }
    }

    private void listDirectoryRecursive(Path path) {


        if (Files.isRegularFile(path)) {
            outputArea.append(path.toString() + "\n");
            return;
        }

        if (Files.isDirectory(path)) {
            outputArea.append("[DIR] " + path.toString() + "\n");

            try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
                for (Path entry : stream) {
                    listDirectoryRecursive(entry);
                }
            } catch (IOException ex) {
                outputArea.append("ERROR accessing: " + path + "\n");
            }
        }
    }
}