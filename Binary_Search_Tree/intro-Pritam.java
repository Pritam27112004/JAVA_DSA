public class intro{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static Node insert(Node root,int val){
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(root.data > val){
            //insert in left subtree
            root.left  = insert(root.left,val);
        }
        if(root.data < val){
            //insert in right subtree
            root.right = insert(root.right,val);
        }
        return root;
    }
    //printing thev BST
    public static void inorder(Node root){
        if(root == null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data +" ");
        inorder(root.right);
    }
    //searching in BST
    public static boolean search(Node root,int key){
        if(root == null){
            return false;
        }
        if(root.data == key){
            return true;
        }
        if(root.data>key){
            return search(root.left,key);
        }else{
            return search(root.right,key);
        }
    }

    //delete node
    public static Node delete(Node root,int val){
        //first searching thbe node to be deleted
        if(root.data<val){
            root.right = delete(root.right,val);
        }
        else if(root.data > val){
            root.left = delete(root.left,val);
        }
        else{ //when root data is equal to the value
        //case 1: no child
        if(root.left == null && root.right == null){
            return null;
        }
          //case 2 single chinld
          if(root.left == null){
            return root.right;
          }else if(root.right == null){
            return root.left;
          }

          //case 3 both children

          Node IS = findInOrderSuccessor(root.right);
          root.data = IS.data;
          root.right = delete(root.right,IS.data);


        }
        return root;
    }
    public static Node findInOrderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }
    //print in range
    public static void printRange(Node root,int k1,int k2){
        //base case
        if(root == null){
            return;
        }
        //the root lies between k1 and k2
        if(root.data>=k1 && root.data<=k2){
            printRange(root.left,k1,k2);
            System.out.print(root.data+" ");
            printRange(root.right,k1,k2);
        }
        //csse2
        else if(root.data<k1){
            printRange(root.right,k1,k2);
        }
        else{
            printRange(root.left,k1,k2);
        }
    }
    //Printing all paths from root to leaf of BST
    public static void printPath(ArrayList<Integer> path){
        for(int i = 0;i<path.size();i++){
            System.out.print(path.get(i));
        }
        System.out.println();
    }
    public static void AllPathsRoot2Leaf(Node root,ArrayList<Integer> path){
        if(root == null) return;
       path.add(root.data);
       if(root.left == null && root.right == null) printPath(path);
       AllPathsRoot2Leaf(root.left,path);
       AllPathsRoot2Leaf(root.right,path);
       path.remove(path.size()-1);
    }
    //validate BST
    //for initial call pass root and min=null , max = null
    public static boolean validateBST(Node root,Node min,Node max){
        if(root == null) return true;
        if(min != null && root.data <= min.data) return false;
        if(max != null && root.data >=max.data) return false;
        return (validateBST(root.left,min,root)) && (validateBST(root.right,root,max));
    }
    //create balanced BST from sorted array
    public Node createBST(int[] nums,int sp,int ep){
        if(sp>ep) return null;
        int mid = (sp+ep)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = createBST(nums,sp,mid-1);
        root.right = createBST(nums,mid+1,ep);
        return root;
    }
    public static void main(String args[]){
        int values[] = {8,5,3,1,4,6,10,11,14};
        Node root = null; //initialise the root with null
        //creating the BST
        for(int i = 0;i<values.length;i++){
            root = insert(root,values[i]);
        }
        //inorder(root); //1 2 3 4 5 7 
        //searching in BST
        //System.out.print(search(root,11)); //false
        
        
        //delete node
        //root = delete(root,1);
       // System.out.println();
        //inorder(root); //3 4 5 6 8 10 11 14 
        

        //print in range
        printRange(root,5,12);//5 6 8 10 11
        printRange(root,10,12); //10 11
    }
}