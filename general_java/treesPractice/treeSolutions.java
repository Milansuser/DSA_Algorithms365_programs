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

    public static void preOrderTraversal(treeNode root)
    {
        if(root==null)
        {
            return;
        }
        System.out.println(root.data);
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);

    }

    public static void inOrderTraversal(treeNode root)
    {
        if(root==null)
        {
            return;
        }
        inOrderTraversal(root.left);
        System.out.println(root.data);
        inOrderTraversal(root.right);
    }

    public static void postOrderTraversal(treeNode root)
    {
        if(root==null)
        {
            return;
        }

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.println(root.data);
    }
    static void main(String[] args)
    {
        treeNode root=createBinaryTree();
        System.out.println();
        System.out.println("PreOrder Traversal");
        preOrderTraversal(root);
        System.out.println();
        System.out.println("inOrder Traversal");
        inOrderTraversal(root);
        System.out.println();
        System.out.println("PostOrder Traversal");
        postOrderTraversal(root);
    }
}
