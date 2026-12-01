package Lab9s1;

public class BinSerTreeeee {
    private Node firstn;
    private class Node{
        int value;
        Node left;
        Node right;
        public Node(int num){
        this.value=num;
        }
    }
    
    public boolean has(int num) {
        Node cur = firstn;
        while (cur != null) {
            if (cur.value == num) return true;
            cur = (num < cur.value) ? cur.left : cur.right;
        }
        return false;
    }

    public void insert(int num) {
        firstn = insertRec(firstn, num);
    }
    private Node insertRec(Node node, int num) {
        if (node == null){return new Node(num);}
        if (num < node.value){
            node.left  = insertRec(node.left,  num);
        }
        else if (num > node.value){
            node.right = insertRec(node.right, num);
        }
        return node;
    }

    public void delete(int num) {
        firstn = deleteRec(firstn, num);
    }
    private Node deleteRec(Node node, int num) {
        if (node == null){return null;}
        if (num < node.value){
            node.left  = deleteRec(node.left,  num);
        }
        else if (num > node.value){
            node.right = deleteRec(node.right, num);
        }
        else {
        if (node.left == null){return node.right;}
        if (node.right == null){return node.left;}
        node.value = minValue(node.right);
        node.right = deleteRec(node.right, node.value);
    }
    return node;
    }
    private int minValue(Node node) {
        while (node.left != null) node = node.left;
        return node.value;
    }
}
