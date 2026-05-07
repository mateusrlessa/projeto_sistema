package simulator;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;

public class GUI extends JFrame {
    private JTextField seqField;
    private JTextField framesField;
    private JTextArea outputArea;
    private ChartPanel chartPanel;

    public GUI() {
        super("Simulador de Algoritmos de Substituição de Páginas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout());
        JPanel inputs = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputs.add(new JLabel("Sequência (ex: 7,0,1,2,0,3,0,4): "));
        seqField = new JTextField(30);
        seqField.setText("7,0,1,2,0,3,0,4");
        inputs.add(seqField);
        inputs.add(new JLabel("Frames:"));
        framesField = new JTextField("3", 3);
        inputs.add(framesField);
        JButton runBtn = new JButton("Executar");
        inputs.add(runBtn);
        JButton exportBtn = new JButton("Exportar (PNG + resumo)");
        inputs.add(exportBtn);
        top.add(inputs, BorderLayout.NORTH);

        outputArea = new JTextArea(6, 80);
        outputArea.setEditable(false);
        JScrollPane sp = new JScrollPane(outputArea);

        chartPanel = new ChartPanel();

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(chartPanel, BorderLayout.CENTER);
        getContentPane().add(sp, BorderLayout.SOUTH);

        runBtn.addActionListener(e -> runSimulation());
        exportBtn.addActionListener(e -> exportResults());
    }

    private void runSimulation() {
        String seqText = seqField.getText().trim();
        if (seqText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe a sequência de páginas.");
            return;
        }
        String[] parts = seqText.split("[,\\s]+");
        List<Integer> pages = new ArrayList<>();
        try {
            for (String s : parts) if (!s.isEmpty()) pages.add(Integer.parseInt(s));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Sequência inválida. Use números separados por vírgula ou espaço.");
            return;
        }
        int frames = 3;
        try {
            frames = Integer.parseInt(framesField.getText().trim());
            if (frames < 1) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número de frames inválido.");
            return;
        }

        int fifo = Simulator.fifo(pages, frames);
        int lru = Simulator.lru(pages, frames);
        int clock = Simulator.clock(pages, frames);
        int opt = Simulator.optimal(pages, frames);

        LinkedHashMap<String, Integer> results = new LinkedHashMap<>();
        results.put("FIFO", fifo);
        results.put("LRU", lru);
        results.put("Clock", clock);
        results.put("Ótimo", opt);

        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, Integer> en : results.entrySet()) {
            sb.append("Método ").append(i).append(" - ").append(en.getKey()).append(": ")
                    .append(en.getValue()).append(" faltas de página\n");
            i++;
        }
        outputArea.setText(sb.toString());
        chartPanel.setData(results);
    }

    private void exportResults() {
        if (chartPanel == null) return;
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Salvar imagem (PNG)");
        chooser.setSelectedFile(new File("results.png"));
        int res = chooser.showSaveDialog(this);
        if (res == JFileChooser.APPROVE_OPTION) {
            File imgFile = chooser.getSelectedFile();
            try {
                BufferedImage img = new BufferedImage(chartPanel.getWidth(), chartPanel.getHeight(), BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2 = img.createGraphics();
                chartPanel.paint(g2);
                g2.dispose();
                ImageIO.write(img, "png", imgFile);
                // save summary
                JFileChooser chooser2 = new JFileChooser();
                chooser2.setDialogTitle("Salvar resumo (TXT)");
                chooser2.setSelectedFile(new File("summary.txt"));
                int res2 = chooser2.showSaveDialog(this);
                if (res2 == JFileChooser.APPROVE_OPTION) {
                    File txtFile = chooser2.getSelectedFile();
                    java.nio.file.Files.writeString(txtFile.toPath(), outputArea.getText());
                    JOptionPane.showMessageDialog(this, "Exportado: " + imgFile.getName() + " e " + txtFile.getName());
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao exportar: " + ex.getMessage());
            }
        }
    }

    static class ChartPanel extends JPanel {
        private Map<String, Integer> data = new LinkedHashMap<>();

        ChartPanel() {
            setPreferredSize(new Dimension(900, 380));
        }

        void setData(Map<String, Integer> d) {
            this.data = d;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (data == null || data.isEmpty()) return;
            int width = getWidth();
            int height = getHeight();
            int padding = 60;
            int availableWidth = width - padding * 2;
            int barCount = data.size();
            int barWidth = Math.max(40, availableWidth / barCount - 20);
            int max = Collections.max(data.values());
            int x = padding;
            int idx = 0;
            for (Map.Entry<String, Integer> e : data.entrySet()) {
                int val = e.getValue();
                int barHeight = (max == 0) ? 0 : (int) ((double) val / max * (height - padding * 2));
                int y = height - padding - barHeight;
                g.setColor(new Color(100 + (idx * 50) % 155, 130, 200));
                g.fillRect(x, y, barWidth, barHeight);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, barWidth, barHeight);
                g.drawString(e.getKey() + " (" + val + ")", x, height - padding + 15);
                x += barWidth + 20;
                idx++;
            }
        }
    }
}
