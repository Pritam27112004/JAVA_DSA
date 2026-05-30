public class PrefixProblem{
    static class Node{
        Node[] childern = new Node[26];
        boolean eow = false;
        int frequency;
        public Node(){
            for(int i = 0;i<26;i++){
                childern[i] = null;
            }
            frequency = 1;
        }
    }
    public static Node root = new Node();
    public static void insert(String key){
        Node cur = root;
        for(int i = 0;i<key.length();i++){
            int indx = key.charAt(i)-'a';
            if(cur.childern[indx] == null){
                cur.childern[indx] = new Node();
            }else{
                cur.childern[indx].frequency++;
            }
            cur = cur.childern[indx];
        }
        cur.eow = true;
    }
    public static void searchPrefix(Node root,String ans){
        if(root == null) return;
        if(root.frequency==1){
            System.out.println(ans);

            return;
        } 
        for(int i = 0;i<root.childern.length;i++){
            if(root.childern[i]!= null){
                searchPrefix(root.childern[i],ans+(char)(i+'a'));
            }
        }
    }
    public static void main(String args[]){
      root.frequency = -1;
      String[] arr = {"zebra","dog","dove","duck"};
      for(int i = 0;i<arr.length;i++){
        insert(arr[i]);
      }
      searchPrefix(root,"");
    }
}