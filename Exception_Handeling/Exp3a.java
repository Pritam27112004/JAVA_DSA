// 2. throws: Declares exceptions that a method might throw, 
//informing the caller to handle them. It is mainly used with checked exceptions (explained below). 
// If a method calls another method that throws a checked exception, and it doesn’t catch it, it must declare that exception in its throws clause

import java.io.*;
class Exp3a{
    static void readFile(String fileName) throws IOException{
        FileReader file = new FileReader(fileName);
    }
    public static void main(String args[]){
        try{
            readFile("text.txt");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
//text.txt (The system cannot find the file specified)




