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

    public static int countNumOfNodes(treeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int myCount=1;
        int leftSubTreeCount=countNumOfNodes(root.left);
        int rightSubTree=countNumOfNodes(root.right);
        int totalCount=leftSubTreeCount+rightSubTree+myCount;

        return totalCount;
    }

    public static int findMinimumValue(treeNode root)
    {
        if(root==null)
        {
            return Integer.MAX_VALUE;
        }

        int leftSubTree=findMinimumValue(root.left);
        int rightSubTree=findMinimumValue(root.right);

        int min=Math.min(leftSubTree,rightSubTree);
        min=Math.min(root.data,min);

        return min;

    }

    public static int findMaxValue(treeNode root)
    {
        if(root==null)
        {
            return Integer.MIN_VALUE;
        }

        int leftSubTree=findMaxValue(root.left);
        int rightSubTree=findMaxValue(root.right);

        int max=Math.max(leftSubTree,rightSubTree);
        max=Math.max(max,root.data);

        return max;
    }

    public static boolean findKeyInTree(treeNode root, int key)
    {
        if(root==null)
        {
            return false;
        }
        if(root.data==key)
        {
            System.out.println("key found in a root node");
            return true;
        }
        boolean leftSubTree=findKeyInTree(root.left,key);

        boolean rightSubTree=findKeyInTree(root.right,key);

        boolean isResultFound=leftSubTree || rightSubTree;
        return isResultFound;

    }

    public static int countLeafNodes(treeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int totalCount=0;
        int leftSubTree=countLeafNodes(root.left);
        int rightSubTree=countLeafNodes(root.right);

        if(root.left == null && root.right == null)
        {
            totalCount++;
        }
        totalCount=totalCount+leftSubTree+rightSubTree;
        return totalCount;
    }

    public static int countNonLeafNodes(treeNode root)
    {
        if(root==null)
        {
            System.out.println("root is nul;");
            return 0;
        }
        int totalCount=0;
        int leftSubTree=countNonLeafNodes(root.left);
        int rightSubTree=countNonLeafNodes(root.right);
        if(root.left!=null && root.right!=null)
        {
            totalCount++;
        }
        totalCount=totalCount+leftSubTree+rightSubTree;

        return totalCount;

    }

    public static int sumOfLeafNodes(treeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int sumOfLeaf=0;

        int leftSubTree=sumOfLeafNodes(root.left);
        int rightSubTree=sumOfLeafNodes(root.right);

        if(root.left ==null && root.right ==null)
        {
            sumOfLeaf+=root.data;
        }
        sumOfLeaf=sumOfLeaf+leftSubTree+rightSubTree;
        return sumOfLeaf;

    }

    // Find the number of nodes in the left subtree
    public static int getCountOfLeftSubtree(treeNode root)
    {
        if(root==null)
        {
            return 0;
        }
        int totalCount=0;
        int leftSubTreeCount=getCountOfLeftSubtree(root.left);
        if(root.left!=null){
            System.out.println(root.left.data);
            totalCount++;
        }
        totalCount=totalCount+leftSubTreeCount;

        return totalCount;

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

        System.out.println();
        int totalNodes=countNumOfNodes(root);
        System.out.println("Total Number of Nodes: "+totalNodes);

        System.out.println();
        int resultNode=findMinimumValue(root);
        System.out.println("The smallest value in the tree is : "+resultNode);

        System.out.println();
        int resultNodeMax=findMaxValue(root);
        System.out.println("The Max value in the tree is : "+resultNodeMax);

        System.out.println();
        boolean findKey=findKeyInTree(root,40);
        System.out.println(findKey);

        System.out.println();
        int totalCount=countLeafNodes(root);
        System.out.println(totalCount);

        System.out.println();
        int nonLeafCount=countNonLeafNodes(root);
        System.out.println(nonLeafCount);

        System.out.println();
        int sumOfLeaf=sumOfLeafNodes(root);
        System.out.println("Sum of the leaf nodes are: "+sumOfLeaf);

        System.out.println();
        int countLeftSubtree=getCountOfLeftSubtree(root);
        System.out.println(countLeftSubtree);
    }
}
