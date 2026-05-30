import java.util.*;
public class intro{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree{
       static int idx = -1;
       public static Node buildTree(int nodes[]){
          idx++;
          if(nodes[idx] == -1){      
            return null;
          }
          Node newNode = new Node(nodes[idx]);
          newNode.left = buildTree(nodes);
          newNode.right = buildTree(nodes);
          return newNode;
       }
       public static void preorderTraversal(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
       }
       public static void inorderTraversal(Node root){
        if(root == null){
            return;
        }
        inorderTraversal(root.left);
        System.out.print(root.data+" ");
        inorderTraversal(root.right);
       }
       public static void postorderTraversal(Node root){
        if(root == null){
            return ;
        }
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.data+" ");
       }
       public static void levelorderTraversal(Node root){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty()){
            Node curNode = q.remove();
            if(curNode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(curNode.data+" ");
                if(curNode.left != null){
                    q.add(curNode.left);
                }if(curNode.right != null){
                    q.add(curNode.right);
                }
            }

        }
       }
       //calculating height
       public static int height(Node root){
        if(root == null){
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);
        return  Math.max(lh,rh)+1;
       }
       //calculating number of nodes
       public static int countNodes(Node root){
        if(root == null){
            return 0;
        }
        int leftCount = countNodes(root.left);
        int rightCount = countNodes(root.right);
        return leftCount + rightCount + 1;
       }
       //sum of nodes
       public static int sumNodes(Node root){
        if(root == null){
            return 0;
        }
        int leftSum = sumNodes(root.left);
        int rightSum = sumNodes(root.right);
        return leftSum + rightSum + root.data;
       }
    }
    //calculating diameter of binary tree ---- approach 1
    public static int diameter(Node root){
        if(root == null){
            return 0;
        }
        //1. calculating ld,rd,lh,rh
        int ld = diameter(root.left);
        int lh = BinaryTree.height(root.left); //--as the height() is called outside binarry tree class so its written as BinarryTree.height();
        int rd = diameter(root.right);
        int rh = BinaryTree.height(root.right);

        //2. calculating self diameter when its passing thbrough root
        int selfDiam = lh+rh+1;
        //returning maximum diameter between left and right diameter and self diameter
        return Math.max(Math.max(ld,rd),selfDiam);
    }
    //calculating diameter --- approach 2
    // static class Info {
    // int diam;
    // int ht;

    // public Info(int diam, int ht) {
    //     this.diam = diam;
    //     this.ht = ht;
    //   }
    // }

    // public static Info diameter(Node root) {
    // if (root == null) {
    //     return new Info(0, 0);
    // }
    // Info leftInfo = diameter(root.left);
    // Info rightInfo = diameter(root.right);
    // int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
    // int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;
    // return new Info(diam, ht);
    // }
    

    //calculating top view
    static class Info{
        Node node;
        int hd; //horizontal distance
        public Info(Node node,int hd){
            this.node  = node;
            this.hd = hd;
        }
    }
    public static void topView(Node root){
        //level order traversal
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer,Node> map = new HashMap<>();
        int min = 0, max = 0;
        q.add(new Info(root,0));
        q.add(null);
        while(!q.isEmpty()){
            Info curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }else{
               if(!map.containsKey(curr.hd)){ //first time hd is occuring
               map.put(curr.hd,curr.node);
            }
            if(curr.node.left != null){
                q.add(new Info(curr.node.left,curr.hd-1));
                min = Math.min(min,curr.hd-1);
            }
            if(curr.node.right != null){
                q.add(new Info(curr.node.right,curr.hd+1));
                max = Math.max(max,curr.hd+1);
            }
          }
        }   
        //print the top view
        for(int i = min;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }
    //keth level of tree
    public static void klevel(Node root,int level,int k){
        if(root == null){
            return;
        }
        if(level == k){
            System.out.print(root.data+" ");
            return;
        }
        klevel(root.left,level+1,k);
        klevel(root.right,level+1,k);
    }
    //lowest common ancestor
    public static boolean getPath(Node root,int n,ArrayList<Node> path){
      if(root == null){
        return false;
      }
      path.add(root);
      if(root.data == n){
        return true;
      }
      boolean foundLeft = getPath(root.left,n,path);
      boolean foundRight = getPath(root.right,n,path);
      if(foundLeft || foundRight){
        return true;
      }
      path.remove(path.size()-1);
      return false;
    }
    public static Node lca(Node root,int n1,int n2){
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root,n1,path1);
        getPath(root,n2,path2);
    //last common ancestor
       int i = 0;
       while(i<path1.size() && i<path2.size()){
        if(path1.get(i) != path2.get(i)){
            break;
        }
        i++;
       }
       //last equal node -- i-1
       Node lca = path1.get(i-1);
       return lca;
    }
    //lowest common ancestor --- approach 2
    public static Node lca2(Node root,int n1,int n2){
        //if  root is the n1 or n2 then the lowest common ancestor is root
        if(root == null ||  root.data == n1 || root.data == n2){
            return root;
        }
        //check for left subtree
        Node leftLca = lca2(root.left,n1,n2);
        //checking for right subtree
        Node rightLca = lca2(root.right,n1,n2);
        //left die value aslo and righe die value na asle then left value is the answer
        if(rightLca == null){
            return leftLca;
        }
        if(leftLca == null){
            return rightLca;
        }
        return root;

    }
    //minimum distance between two nodes
    public static int lcaDist(Node lca,int n){
        if(lca == null){
            return -1;
        }
        if(lca.data == n){
            return 0;
        }
         int leftdist = lcaDist(lca.left,n);
         int rightdist = lcaDist(lca.right,n);

         if(leftdist == -1 && rightdist == -1){
            return -1;
         }else if(leftdist == -1){
            return rightdist + 1;
         }else{
            return leftdist +1;
         }
    }
    public static int minDistance(Node root,int n1,int n2){
        //finding the common ancestor
        Node lca = lca2(root,n1,n2);
        //finding the distance between lca and each n1 ad n2
        int distance1 = lcaDist(lca,n1);
        int distance2 = lcaDist(lca,n2);
        return distance1 + distance2;

    }
    //finding kth ancestor
    public static int kthAncestor(Node root,int n,int k){
        if(root == null){
            return -1;
        }
        if(root.data == n){
            return 0;
        }
        int leftDist = kthAncestor(root.left,n,k);
        int rightDist = kthAncestor(root.right,n,k);
        if(leftDist == -1 && rightDist == -1){
            return -1;
        }
        int max = Math.max(leftDist,rightDist);
        if(max+1 == k){
            System.out.println(root.data);
        }
        return max+1;
    }
    //finding sum tree
    public static int transformSumTree(Node root){
        if(root == null){
            return 0;
        }
        int leftChild = transformSumTree(root.left);
        int rightChild = transformSumTree(root.right);
        int data = root.data;
        int newLeft = root.left == null? 0 : root.left.data;
        int newRight = root.right == null? 0 : root.right.data;
        root.data = newLeft + leftChild + newRight+ rightChild;
        return data;
    }
    public static void preorderTraversal2(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        preorderTraversal2(root.left);
        preorderTraversal2(root.right);
       }


    public static void main(String args[]){
        // int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        // BinaryTree tree = new BinaryTree();
        // Node root = tree.buildTree(nodes);
        // System.out.println(root.data); //1 -- as the root of the biary tree is one
        //  //printing the tree -- recursively by preorder traversal
        //  tree.preorderTraversal(root);//1 2 4 5 3 6 
        //  System.out.println();
        //  //printing the tree--in order traversal
        //  tree.inorderTraversal(root);//4 2 5 1 3 6 
        //   System.out.println();
        //  //postorder traversal
        //  tree.postorderTraversal(root);//4 5 2 6 3 1

        //  System.out.println();
        //  //levelorder traversal
        //  tree.levelorderTraversal(root);
        //  //1
        //  //2 3
        //  //4 5 6
        //  //calculating height of the tree
        //  System.out.println("Height of the tree is "+tree.height(root)); //Height of the tree is 3

        //  //calculating number of nodes
        //  System.out.println("Number of nodes in the tree is "+tree.countNodes(root)); //Number of nodes in the tree is 6

        //  //calculating sum of nodes
        //  System.out.println("Sum of nodes in the tree is "+tree.sumNodes(root)); //Sum of nodes in the tree is 21
       Node root = new Node(1);
       root.left = new Node(2);
       root.right = new Node(3);
       root.left.left = new Node(4);
       root.left.right = new Node(5);
       System.out.print(diameter(root)); //4
       //approach 2 --- finding diameter --- 
           //diameter
           //System.out.println(diameter(root).diam);
           //height
           //System.out.println(diameter(root).ht);

       //top view
        topView(root);
        //printing node at kth level
        klevel(root,0,2); //4 5
        System.out.println();
        
        //lowest common ansestor
        System.out.println(lca(root,2,3).data);//1

        //lowest common ancestor approach 2
        System.out.println(lca2(root,2,3).data);//1 


        //finding minimum distance between 2 nodes
        System.out.println(minDistance(root,2,3)); //2 

        //finding kth ansestor
        System.out.println(kthAncestor(root,4,1)); //2

        //sum tree
        transformSumTree(root);
        preorderTraversal2(root); //14 9 0 0 0
    }
}