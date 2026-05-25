import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Node {
    int x, y;
    String name;
    int cap;

    Node(int x, int y, String name, int cap) {
        this.x = x;
        this.y = y;
        this.name = name;
        this.cap = cap;
    }
}

class Edge {
    Node from, to;
    int w;

    Edge(Node f, Node t, int w) {
        from = f;
        to = t;
        this.w = w;
    }
}

public class Main extends JFrame {

    java.util.List<Node> nodes = new ArrayList<>();
    java.util.List<Edge> edges = new ArrayList<>();

    JTextArea output = new JTextArea();
    int count = 0; // used for auto node naming

    public Main() {

        setTitle("Treasure Hunt - Footer Output UI");
        setSize(950, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------------- GRAPH CANVAS ----------------
        JPanel canvas = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // draw edges
                for (Edge e : edges) {
                    g.drawLine(e.from.x, e.from.y, e.to.x, e.to.y);
                    g.drawString("" + e.w,
                            (e.from.x + e.to.x) / 2,
                            (e.from.y + e.to.y) / 2);
                }

                // draw nodes
                for (Node n : nodes) {
                    g.setColor(Color.ORANGE);
                    g.fillOval(n.x - 15, n.y - 15, 30, 30);
                    g.setColor(Color.BLACK);
                    g.drawString(n.name, n.x - 10, n.y - 20);
                }
            }
        };

        canvas.setBackground(Color.WHITE);

        // ---------------- ADD NODE ON CLICK ----------------
        canvas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                char name = (char) ('A' + count++);
                int cap = 20 + new Random().nextInt(6);

                nodes.add(new Node(e.getX(), e.getY(), "" + name, cap));
                repaint();
            }
        });

        // ---------------- RUN BUTTON ----------------
        JButton run = new JButton("RUN");
        run.addActionListener(e -> simulate(canvas));

        JPanel right = new JPanel(new FlowLayout());
        right.add(run);

        // ---------------- OUTPUT FOOTER ----------------
        output.setEditable(false);
        output.setBackground(Color.BLACK);
        output.setForeground(Color.GREEN);
        output.setFont(new Font("Consolas", Font.PLAIN, 13));

        JScrollPane footer = new JScrollPane(output);
        footer.setPreferredSize(new Dimension(950, 150));

        // ---------------- MAIN LAYOUT ----------------
        setLayout(new BorderLayout());

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.add(canvas, BorderLayout.CENTER);

        add(centerWrapper, BorderLayout.CENTER);
        add(right, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    // ---------------- SIMULATION LOGIC ----------------
    void simulate(JPanel canvas) {

        try {

            // need minimum nodes for game
            if (nodes.size() < 4) {
                output.setText("Need at least 4 nodes");
                return;
            }

            // assign special nodes
            Node src = nodes.get(0);
            src.name = "East-Blue";
            src.cap = 0;

            Node d1 = nodes.get(1);
            Node d2 = nodes.get(2);
            Node d3 = nodes.get(3);

            d1.name = "Cave";
            d2.name = "Mountain";
            d3.name = "Sea-Floor";

            d1.cap = d2.cap = d3.cap = 0;

            // treasure hunters
            String[] hunters = {"Luffy", "Law", "Blackbeard"};

            java.util.List<Node> dests = Arrays.asList(d1, d2, d3);
            Collections.shuffle(dests); // random assignment

            StringBuilder sb = new StringBuilder();

            double best = -1e9;
            String winner = "";

            // simulate each hunter
            for (int i = 0; i < 3; i++) {

                Node dest = dests.get(i);

                // shortest path storage
                Map<Node, Integer> dist = new HashMap<>();
                Map<Node, Node> parent = new HashMap<>();

                for (Node n : nodes)
                    dist.put(n, Integer.MAX_VALUE);

                dist.put(src, 0);

                Queue<Node> q = new LinkedList<>();
                q.add(src);

                // BFS-based shortest path (simplified Dijkstra)
                while (!q.isEmpty()) {
                    Node u = q.poll();

                    for (Edge e : edges) {
                        if (e.from == u) {
                            Node v = e.to;
                            int nd = dist.get(u) + e.w;

                            if (nd < dist.get(v)) {
                                dist.put(v, nd);
                                parent.put(v, u);
                                q.add(v);
                            }
                        }
                    }
                }

                // if no path exists
                if (!dist.containsKey(dest) ||
                        dist.get(dest) == Integer.MAX_VALUE) {

                    sb.append(hunters[i] + " → "
                            + dest.name + " : NO PATH\n\n");
                    continue;
                }

                int distance = dist.get(dest);

                Node pred = parent.get(dest);
                if (pred == null)
                    continue;

                // cost calculation
                int food = (distance / 5) * 100;
                int fuel = distance * 40;

                double value = 500; // simplified treasure value
                double profit = value - (food + fuel);

                // determine winner
                if (profit > best) {
                    best = profit;
                    winner = hunters[i];
                }

                sb.append("Hunter: " + hunters[i] + "\n");
                sb.append("Destination: " + dest.name + "\n");
                sb.append("Profit: " + profit + "\n\n");
            }

            sb.append("🏆 WINNER: " + winner);

            output.setText(sb.toString());
            canvas.repaint();

        } catch (Exception ex) {
            output.setText("ERROR: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Main().setVisible(true);
    }
}
