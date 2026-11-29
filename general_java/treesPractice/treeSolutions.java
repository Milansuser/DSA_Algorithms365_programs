package general_java.treesPractice;

public class treeSolutions
{
    public static treeNode createBinaryTree(){
        treeNode root=new treeNode(10);

        // children of root
        root.left=new treeNode(20);
        root.right=new treeNode(30);

        // children of first left child of root
        root.left.left=new treeNode(40);
        root.left.right=new treeNode(50);

        root.right.left=new treeNode(60);
        root.right.right=new treeNode(70);

        System.out.println(root.data);

        return root;
    }
    static void main(String[] args)
    {
        treeNode root=createBinaryTree();
        System.out.println(root.data);

    }
}
