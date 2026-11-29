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



        return root;
    }

    public static void printNodes(treeNode root)
    {
        if(root==null)
        {
            return;
        }
        System.out.println(root.data);
        printNodes(root.left);
        printNodes(root.right);

    }
    static void main(String[] args)
    {
        treeNode root=createBinaryTree();

        printNodes(root);


    }
}
