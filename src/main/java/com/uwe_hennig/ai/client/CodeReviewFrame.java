/// @(#)CodeReviewFrame.java
/// Copyright (c) 2026 Uwe Hennig
/// All rights reserved.
package com.uwe_hennig.ai.client;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.formdev.flatlaf.FlatDarkLaf;

import com.uwe_hennig.ai.request.JavaSourcePromptBuilder;
import com.uwe_hennig.ai.request.SystemReviewPrompt;
import com.uwe_hennig.ai.system.OllamaConnectionConfig;
import com.uwe_hennig.ai.system.OllamaModelConfig;
import com.uwe_hennig.ai.system.OllamaRequestConfig;

/// CodeReviewFrame
///
/// @author Uwe Hennig
@SuppressWarnings("serial")
public class CodeReviewFrame extends JFrame {
    private final JTextField pathField = new JTextField(35);
    private final JTextArea resultArea = new JTextArea(20, 60);
    private final JButton runButton = new JButton("Start analysis");
    private final Map<SystemReviewPrompt, JCheckBox> checkBoxes = new EnumMap<>(SystemReviewPrompt.class);

    private final OllamaClient ollamaClient;

    public CodeReviewFrame(OllamaClient ollamaClient) {
        super("Ollama Code Reviewer");
        this.ollamaClient = ollamaClient;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 1. ABOVE: File path selection
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        JButton browseButton = new JButton("Select file...");
        browseButton.addActionListener(e -> chooseFile());

        topPanel.add(new JLabel("Java-Datei:"), BorderLayout.WEST);
        topPanel.add(pathField, BorderLayout.CENTER);
        topPanel.add(browseButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 2. LINKS: EnumMap as a list of tick boxes
        JPanel checkPanel = new JPanel();
        checkPanel.setLayout(new BoxLayout(checkPanel, BoxLayout.Y_AXIS));
        checkPanel.setBorder(BorderFactory.createTitledBorder("Exams"));

        for (SystemReviewPrompt prompt : SystemReviewPrompt.values()) {
            JCheckBox cb = new JCheckBox(prompt.name(), false);
            checkBoxes.put(prompt, cb);
            checkPanel.add(cb);
        }
        add(new JScrollPane(checkPanel), BorderLayout.WEST);

        // 3. CENTRE: Results display
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultScroll.setBorder(BorderFactory.createTitledBorder("Result"));
        add(resultScroll, BorderLayout.CENTER);

        // 4. BELOW: Start button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        runButton.addActionListener(e -> startReview());
        bottomPanel.add(runButton);
        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser(Path.of("src", "main", "java").toFile());
        chooser.setFileFilter(new FileNameExtensionFilter("Java-Dateien (*.java)", "java"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            pathField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void startReview() {
        String pathText = pathField.getText().trim();
        if (pathText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a Java file first.");
            return;
        }

        // Alle angehakten Enums einsammeln
        List<SystemReviewPrompt> selected = checkBoxes.entrySet().stream()
            .filter(entry -> entry.getValue().isSelected())
            .map(Map.Entry::getKey)
            .toList();

        if (selected.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one exam.");
            return;
        }

        runButton.setEnabled(false);
        resultArea.setText("Analysis " + Path.of(pathText).getFileName() + "...\n\n");

        new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                String minifiedCode = JavaSourcePromptBuilder.fromFile(Path.of(pathText));

                for (SystemReviewPrompt check : selected) {
                    publish("⏳ Checking: " + check.title() + "...\n");
                    String response = ollamaClient.send(check, minifiedCode);
                    publish("▶ " + check.name() + ":\n" + response + "\n----------------------------------------\n");
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                chunks.forEach(resultArea::append);
            }

            @Override
            protected void done() {
                runButton.setEnabled(true);
                try {
                    get();
                    resultArea.append("\n✅ Analysis completed.");
                } catch (Exception ex) {
                    resultArea.append("\n❌ Error: " + ex.getCause().getMessage());
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        FlatDarkLaf.setup();
        SwingUtilities.invokeLater(() -> {
            var client = new OllamaClient(
                OllamaConnectionConfig.createDefault(),
                OllamaModelConfig.createDefault(),
                OllamaRequestConfig.createDefault()
            );
            new CodeReviewFrame(client).setVisible(true);
        });
    }
}
