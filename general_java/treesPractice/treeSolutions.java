package general_java.treesPractice;

public class treeSolutions
{
    static void main(String[] args) {
        treeNode root=new treeNode(10);
        treeNode leftChild=new treeNode(20);
        treeNode rightChild=new treeNode(30);

        root.left=leftChild;
        root.right=rightChild;


    }
}
