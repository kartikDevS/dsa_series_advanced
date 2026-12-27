class AVLNode {
    int data;
    AVLNode left;
    AVLNode right;
    int ht;

    AVLNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.ht = 1;
    }
}

class AVLTree {
    AVLNode root;

    AVLTree() {
        this.root = null;
    }

    int height(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return node.ht;
    }

    AVLNode createNode(int ele) {
        return new AVLNode(ele);
    }

    int balanceFactor(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode temp = x.right;

        x.right = y;
        y.left = temp;

        y.ht = max(height(y.left), height(y.right)) + 1;
        x.ht = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode temp = y.left;

        y.left = x;
        x.right = temp;

        x.ht = max(height(x.left), height(x.right)) + 1;
        y.ht = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    AVLNode insertNode(AVLNode node, int x) {
        if (node == null) {
            System.out.println("Successfully inserted.");
            return createNode(x);
        }

        if (x < node.data) {
            node.left = insertNode(node.left, x);
        } else if (x > node.data) {
            node.right = insertNode(node.right, x);
        } else {
            System.out.println("Element " + x + " already exists in the AVL tree.");
            return node;
        }

        node.ht = 1 + max(height(node.left), height(node.right));

        int balance = balanceFactor(node);

        // Left-Left (LL)
        if (balance > 1 && x < node.left.data) {
            return rotateRight(node);
        }

        // Left-Right (LR)
        if (balance > 1 && x > node.left.data) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right-Right (RR)
        if (balance < -1 && x > node.right.data) {
            return rotateLeft(node);
        }

        // Right-Left (RL)
        if (balance < -1 && x < node.right.data) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    AVLNode minValueNode(AVLNode node) {
    AVLNode current = node;
    while (current != null && current.left != null) {
        current = current.left;
    }
    return current;
}

    AVLNode deleteNode(AVLNode node, int ele) {
        if (node == null) {
            System.out.println("Cannot find " + ele + " in the AVL tree.");
            return null;
        }

        if (ele < node.data) {
            node.left = deleteNode(node.left, ele);
        } else if (ele > node.data) {
            node.right = deleteNode(node.right, ele);
        } else {
            // Case 1: Only right child
            if (node.left == null && node.right != null) {
                System.out.println("Deleted " + ele + " from the AVL tree.");
                return node.right;
            }
            // Case 2: Only left child
            else if (node.right == null && node.left != null) {
                System.out.println("Deleted " + ele + " from the AVL tree.");
                return node.left;
            }
            // Case 3: No children (leaf)
            else if (node.left == null && node.right == null) {
                System.out.println("Deleted " + ele + " from the AVL tree.");
                return null;
            }
            // Case 4: Two children -> replace with inorder successor (smallest in right subtree)
            else {
                AVLNode temp = minValueNode(node.right);
                int successorData = temp.data;
                node.data = successorData;
                node.right = deleteNode(node.right, successorData);
            }
        }

        if (node == null) {
            return null;
        }

        node.ht = 1 + max(height(node.left), height(node.right));

        int balance = balanceFactor(node);

        // Left-Left (LL)
        if (balance > 1 && balanceFactor(node.left) >= 0) {
            return rotateRight(node);
        }

        // Left-Right (LR)
        if (balance > 1 && balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right-Right (RR)
        if (balance < -1 && balanceFactor(node.right) <= 0) {
            return rotateLeft(node);
        }

        // Right-Left (RL)
        if (balance < -1 && balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    void preorder(AVLNode node) {
        if (node != null) {
            System.out.print(node.data + "(" + balanceFactor(node) + ") ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    void inorder(AVLNode node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + "(" + balanceFactor(node) + ") ");
            inorder(node.right);
        }
    }
}

public class AVL_Tree {
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();
        int[] values = {30, 20, 40, 10, 25, 50, 5};

        for (int v : values) {
            tree.root = tree.insertNode(tree.root, v);
        }

        tree.inorder(tree.root);
        System.out.println();
    }
}
