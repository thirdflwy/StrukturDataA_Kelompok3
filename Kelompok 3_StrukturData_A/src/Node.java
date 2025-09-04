import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class Node {
    int dt;
    Node left, right;

    public Node(int dt) {
        this.dt = dt;
        left = right = null;
    }
}

class BinaryTree extends JPanel {
    Node root;

    public BinaryTree() {
        root = null;
    }

    public void isi(int o) {
        Node y = new Node(o);
        if (root == null) {
            root = y;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();

            if (temp.left == null) {
                temp.left = y;
                return;
            } else {
                queue.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = y;
                return;
            } else {
                queue.add(temp.right);
            }
        }
    }

    // Method traverse inorder (optional cek)
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.dt + " ");
            inorder(node.right);
        }
    }

    // Method untuk menggambar tree - panggil di paintComponent
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (root != null) {
            drawTree(g, root, getWidth() / 2, 30, getWidth() / 4);
        }
    }

    // Rekursif untuk menggambar node dan garis
    private void drawTree(Graphics g, Node node, int x, int y, int xOffset) {
        g.setColor(Color.BLACK);

        // Gambar node
        g.fillOval(x - 15, y - 15, 30, 30);
        g.setColor(Color.WHITE);
        g.drawString(Integer.toString(node.dt), x - 6, y + 4);
        g.setColor(Color.BLACK);

        // Gambar anak kiri dengan garis
        if (node.left != null) {
            g.drawLine(x, y, x - xOffset, y + 60);
            drawTree(g, node.left, x - xOffset, y + 60, xOffset / 2);
        }

        // Gambar anak kanan dengan garis
        if (node.right != null) {
            g.drawLine(x, y, x + xOffset, y + 60);
            drawTree(g, node.right, x + xOffset, y + 60, xOffset / 2);
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.isi(2);
        tree.isi(4);
        tree.isi(6);
        tree.isi(8);
        tree.isi(10);

        // Tampilkan hasil inorder traversal di console
        System.out.print("Inorder traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        // Setup JFrame untuk output gambar tree
        JFrame frame = new JFrame("Binary Tree Visualisasi");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.add(tree);
        frame.setVisible(true);
    }
}
