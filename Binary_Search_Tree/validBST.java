class validateBST{
    class Node{
        int data;
        Node left ,right;
        public Node(int data){
            this.data = data;
        }
    }
    static class Info{
        boolean isBST;
        int size;
        int min;
        int max;
        public Info(boolean isBST,int s,int mi,int ma){
            this.isBST = isBST;
            this.size = s;
            this.min = mi;
            this.max = ma;
        }
    }
    public static maxValidBSTSize = 0;
    public static Info largestBST(Node root){
        if(root == null){
            return Info(true,0,Integer.MAX_VALUE,Integer.MIN_VALUE);
        }
        //take the info of left and right subtree
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);


        //now calculate self info
        int size = leftInfo.size+rightInfo.size+1;
        int min = Math.min(Math.min(leftInfo.min,rightInfo.min),root.data);
        int max = Math.max(Math.max(leftInfo.max,rightInfo.max),root.data);
             //chaeck weather the root is BST or not
             if(root.data<=leftInfo.max || root.data>=rightInfo.min){
                return new Info(false,size,min,max);
             }
             if(leftInfo.isBST && rightInfo.isBST){
                maxValidBSTSize = Math.max(maxValidBSTSize,size);
                return new Info(true,size,min,max);
             }
     return new Info(false,size,min,max);
    }
    public static void main(String args[]){

    }
}