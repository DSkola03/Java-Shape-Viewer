import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class ShapeGUI extends JFrame {

    private JComboBox<String> shapeSelector;
    private JPanel inputPanel;
    private JTextField input1, input2;
    private JLabel label1, label2;
    private JTextArea outputArea;
    private JButton calcButton;
    private DrawPanel drawPanel;

    private HashMap<String, String[]> paramLabels;

    public ShapeGUI() {
        setTitle("Shape Viewer");
        setSize(460, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        paramLabels = new HashMap<>();
        paramLabels.put("Circle", new String[]{"Radius"});
        paramLabels.put("Square", new String[]{"Side"});
        paramLabels.put("Triangle", new String[]{"Base", "Height"});
        paramLabels.put("Rectangle", new String[]{"Length", "Width"});
        paramLabels.put("Sphere", new String[]{"Radius"});
        paramLabels.put("Cube", new String[]{"Side"});
        paramLabels.put("Cone", new String[]{"Radius", "Height"});
        paramLabels.put("Cylinder", new String[]{"Radius", "Height"});
        paramLabels.put("Torus", new String[]{"Major Radius", "Minor Radius"});

        shapeSelector = new JComboBox<>(paramLabels.keySet().toArray(new String[0]));
        inputPanel = new JPanel(new FlowLayout());
        label1 = new JLabel();
        label2 = new JLabel();
        input1 = new JTextField(6);
        input2 = new JTextField(6);
        outputArea = new JTextArea(5, 35);
        outputArea.setEditable(false);
        calcButton = new JButton("Calculate");
        drawPanel = new DrawPanel();

        add(new JLabel("Select Shape:"));
        add(shapeSelector);
        add(inputPanel);
        add(calcButton);
        add(new JScrollPane(outputArea));
        add(drawPanel);

        updateInputFields((String) shapeSelector.getSelectedItem());

        shapeSelector.addActionListener(e -> {
            updateInputFields((String) shapeSelector.getSelectedItem());
            outputArea.setText("");
            drawPanel.clear();
        });

        calcButton.addActionListener(e -> calculateAndDraw());

        setVisible(true);
    }

    private void updateInputFields(String shape) {
        inputPanel.removeAll();
        String[] labels = paramLabels.get(shape);
        if (labels.length == 1) {
            label1.setText(labels[0] + ":");
            input1.setText("");
            inputPanel.add(label1);
            inputPanel.add(input1);
        } else {
            label1.setText(labels[0] + ":");
            label2.setText(labels[1] + ":");
            input1.setText("");
            input2.setText("");
            inputPanel.add(label1);
            inputPanel.add(input1);
            inputPanel.add(label2);
            inputPanel.add(input2);
        }
        inputPanel.revalidate();
        inputPanel.repaint();
    }

    private void calculateAndDraw() {
        String shapeName = (String) shapeSelector.getSelectedItem();
        try {
            double[] params;
            String[] labels = paramLabels.get(shapeName);
            if (labels.length == 1) {
                params = new double[]{Double.parseDouble(input1.getText())};
            } else {
                params = new double[]{Double.parseDouble(input1.getText()), Double.parseDouble(input2.getText())};
            }
            Shape shape = ShapeFactory.createShape(shapeName, params);
            if (shape == null) {
                outputArea.setText("Unknown shape.");
                drawPanel.clear();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(shape.describe()).append("\n");
            if (shape.getNumberOfDimensions() == 2) {
                sb.append(String.format("Area: %.3f\n", shape.getArea()));
            } else {
                sb.append(String.format("Volume: %.3f\n", shape.getVolume()));
            }
            outputArea.setText(sb.toString());
            drawPanel.setShape(shapeName.toLowerCase(), params);
        } catch (Exception ex) {
            outputArea.setText("Please enter valid numeric values.");
            drawPanel.clear();
        }
    }

    class DrawPanel extends JPanel {
        private String shape = "";
        private double[] params = new double[0];

        public DrawPanel() {
            setPreferredSize(new Dimension(400, 150));
            setBackground(Color.WHITE);
        }

        public void setShape(String shape, double... params) {
            this.shape = shape;
            this.params = params;
            repaint();
        }

        public void clear() {
            shape = "";
            params = new double[0];
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (shape.isEmpty()) return;

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            g2.setColor(Color.BLACK);

            int cx = w / 2, cy = h / 2;
            int scale = Math.min(w, h) / 5;

            switch (shape) {
                case "circle": {
                    int r = (int) (params[0] * scale);
                    g2.drawOval(cx - r, cy - r, 2 * r, 2 * r);
                    break;
                }
                case "square": {
                    int s = (int) (params[0] * scale);
                    g2.drawRect(cx - s / 2, cy - s / 2, s, s);
                    break;
                }
                case "triangle": {
                    int b = (int) (params[0] * scale), he = (int) (params[1] * scale);
                    int[] xs = {cx - b / 2, cx + b / 2, cx};
                    int[] ys = {cy + he / 2, cy + he / 2, cy - he / 2};
                    g2.drawPolygon(xs, ys, 3);
                    break;
                }
                case "rectangle": {
                    int l = (int) (params[0] * scale), wi = (int) (params[1] * scale);
                    g2.drawRect(cx - l / 2, cy - wi / 2, l, wi);
                    break;
                }
                case "sphere": {
                    int r = (int) (params[0] * scale);
                    g2.drawOval(cx - r, cy - r, 2 * r, 2 * r);
                    g2.drawString("Sphere", cx - r, cy - r - 5);
                    break;
                }
                case "cube": {
                    int s = (int) (params[0] * scale);
                    int off = s / 3;
                    g2.drawRect(cx - s / 2, cy - s / 2, s, s);
                    g2.drawRect(cx - s / 2 + off, cy - s / 2 - off, s, s);
                    g2.drawLine(cx - s / 2, cy - s / 2, cx - s / 2 + off, cy - s / 2 - off);
                    g2.drawLine(cx + s / 2, cy - s / 2, cx + s / 2 + off, cy - s / 2 - off);
                    g2.drawLine(cx - s / 2, cy + s / 2, cx - s / 2 + off, cy + s / 2 - off);
                    g2.drawLine(cx + s / 2, cy + s / 2, cx + s / 2 + off, cy + s / 2 - off);
                    g2.drawString("Cube", cx - s / 2, cy - s / 2 - 5);
                    break;
                }
                case "cone": {
                    int r = (int) (params[0] * scale);
                    int he = (int) (params[1] * scale);
                    g2.drawOval(cx - r, cy + he / 2 - r / 3, 2 * r, r / 2);
                    g2.drawLine(cx - r, cy + he / 2 - r / 6, cx, cy - he / 2);
                    g2.drawLine(cx + r, cy + he / 2 - r / 6, cx, cy - he / 2);
                    g2.drawString("Cone", cx - r, cy - he / 2 - 5);
                    break;
                }
                case "cylinder": {
                    int r = (int) (params[0] * scale);
                    int he = (int) (params[1] * scale);
                    g2.drawOval(cx - r, cy - he / 2 - r / 4, 2 * r, r / 2);
                    g2.drawOval(cx - r, cy + he / 2 - r / 4, 2 * r, r / 2);
                    g2.drawLine(cx - r, cy - he / 2, cx - r, cy + he / 2);
                    g2.drawLine(cx + r, cy - he / 2, cx + r, cy + he / 2);
                    g2.drawString("Cylinder", cx - r, cy - he / 2 - 5);
                    break;
                }
                case "torus": {
                    int R = (int) (params[0] * scale);
                    int r = (int) (params[1] * scale);
                    g2.drawOval(cx - R, cy - R / 2, 2 * R, R);
                    g2.setColor(getBackground());
                    g2.fillOval(cx - r, cy - r / 2, 2 * r, r);
                    g2.setColor(Color.BLACK);
                    g2.drawOval(cx - r, cy - r / 2, 2 * r, r);
                    g2.drawString("Torus", cx - R, cy - R / 2 - 5);
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShapeGUI::new);
    }
}
