public class InsertionTrie{
    static class Node{
        Node Children [] = new Node[26];
        boolean eow = false;
        Node(){
            for(int i = 0;i<26;i++){
                Children[i] = null;
            }
        }
    }
    public static Node root = new Node();
    public static void insert(String word){
        Node curr = root;
        for(int level = 0 ; level < word.length() ; level++){
              //finding index of the charecter of the word
              int idx = word.charAt(level) - 'a';
              //checking in the childern array if at that index of the charecter whether the element exist or not
              if(curr.Children[idx] == null){
                curr.Children[idx] = new Node();
              }
              curr = curr.Children[idx];//updating the current to the next level
        }
        curr.eow = true;
    }
    //searching key in trie
    public static boolean search(String key){
        Node curr = root;
        for(int level = 0;level<key.length();level++){
        int idx = key.charAt(level) - 'a';
              if(curr.Children[idx] == null){
                return false;
              }
              curr = curr.Children[idx];//updating the current to the next level
        }
        return curr.eow == true;
    }

    
    public static void main(String args[]){
        String words[] = {"the","a","there","their","any","thee"};
        for(int i = 0;i<words.length;i++){
            insert(words[i]);
        }
        System.out.println(search("thor")); //false
        System.out.println(search("thee")); //true
        
    }
}