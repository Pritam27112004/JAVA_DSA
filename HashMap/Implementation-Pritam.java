import java.util.*;
public class Implementation{
    static class HashMap<K,V>{ //using <K,V> means we are making a geneic class here the k or v can be of any type
        private class Node{
            K key;
            V value;
            public Node(K key,V value){
                this.key = key;
                this.value = value;
            }
        }
        private int n;//size of linkedList
        private int N;//size of buckets array
        private LinkedList<Node> buckets[]; //N(buckets.length) --- normally we write private int buckets[];
        
        @SuppressWarnings("unchecked") //in java if we dont write the type of linkedlist then it gives a warning
        //so to supress that waring we unchecked that
        public HashMap(){
            this.n = 0;
            this.N = 4; //initialising the size of hashmap/buckets array
            this.buckets = new LinkedList[4];
            for(int i = 0;i<4;i++){
                this.buckets[i] = new LinkedList<>();

            }
        }

        private int hashFunction(K key){
           //in hash function we get the hash code
           int hc = key.hashCode(); //getting the hashCode for a perticular key
           //now the hash code may be positive /negetive / decimal so we need to make it absolute and then taking the modulo of the absolute value
           return Math.abs(hc) % N;
        }
        private int searchInLL(K key,int bi){
           LinkedList<Node> ll = buckets[bi];
           int di;
           for(int i = 0;i<ll.size();i++){
              Node node = ll.get(i);
              if(node.key == key){
                return di;
              }
              di++;
        }
        return -1;
    }
    private void rehash(){
       //storing the previous bucket in old bucket
       LinkedList<Node> oldBucket[] = buckets;
       //initialising the new bucket
       buckets = new LinkedList[N*2];
       N = N*2;
       for(int i = 0;i<buckets.length;i++){
        buckets[i] = new LinkedList<>();
       }

       //nodes -> add in bucket
       for(int i = 0;i<oldBucket.length;i++){
        LinkedList<Node> ll = oldBucket[i];
        for(int j = 0;j<ll.size();j++){
            Node node = ll.get(j); //removing linkedlist from old bucket
            put(node.key,node.value); //adding each node to new bucket
        }
       }
       
    }
    public void put(K key, V value){
            //getting the bucket index using hashFunction for a perticular key
           int bi = hashFunction(key);
           //after getting the bucket index we need to search the key whether its present in the linkedlist or not
           int di = searchInLL(key,bi);
           //now checking weather the node is present in the linkedlist or not
           if( di == -1){
            //node is absent
            buckets[bi].add(new Node(key,value));
            n++;
           }else{
            //node is present -- update the value
             Node node = buckets[bi].get(di);
             node.value = value;
           }
           double lambda = n/N;
           if(lambda > 2.0){
            //here k = 2.0/threshold value
            rehash(); //if the value of lambda increases than the k then we need to rehash
           }

        }
        public boolean containsKey(K key){

        }
        public V remove(K key){

        }
        public V get(K key){

        }
        public ArrayList<K> keySet(){

        }

    }
    public static void main(String args[]){
         HashMap<String,Integer> hm = new HashMap<>();
         hm.put("India",100);
         hm.put("usa",120);
         hm.put("UK",22);


    }
}