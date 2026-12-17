package Trees;

import java.util.LinkedList;
import java.util.Queue;

class BTreeNode{
    int data;
    BTreeNode left = null;
    BTreeNode right = null;

    public BTreeNode(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
        }

        class OperationsOnBinaryTree {
            BTreeNode root;

            public BTreeNode insert(BTreeNode node, int data) {

                if(root == null){
                    return new BTreeNode(data);
                }
                if(node.left == null){
                    root.left = insert(node.left,data);
                }
                if(node.right == null){
                    root.right = insert(node.right,data);
                }
                else{
                    insert(node.left,data);
                }
                return node;
            }

            void levelOrderTraversal(BTreeNode root) {
                if (root == null) {
                    return;
                }

                Queue<BTreeNode> q = new LinkedList<BTreeNode>();

                q.add(root);
                q.add(null);

                while (!q.isEmpty()) {
                    BTreeNode currentNode = q.remove();

                    if (currentNode == null) {
                        System.out.println();
                        if (q.isEmpty()) {
                            break;
                        } else {
                            q.add(null);
                        }

                    } else {
                        System.out.println(currentNode.data + " ");
                        if (currentNode.left != null) {
                            q.add(currentNode.left);
                        }
                        if (currentNode.right != null) {
                            q.add(currentNode.right);
                        }

                    }
                }
            }
        }

public class BinaryTree {

    public static void main(String[] args)
    {
      OperationsOnBinaryTree tree = new OperationsOnBinaryTree();
      tree.root = tree.insert(tree.root,9);
      tree.insert(tree.root,12);
      tree.insert(tree.root,18);
      tree.insert(tree.root,34);
      tree.insert(tree.root,6);

        System.out.println("This is level Order traversal");
        tree.levelOrderTraversal(tree.root);
    }
}

