// class Constractor{
//public static void main(String args[]){}
//  //calling constructor
//  Student s1 = new Student();
//}
// }

// class Student{
//     String name;
//     int age;
// }

// class Constructor{
// public static void main(String[] args){
//  //calling constructor
//  Student s1 = new Student();//Constractor is called
//     }
// }

// class Student{
//     String name;
//     int age;
//     //defining a constractor
//     //if we dont define like previous code 
//     //java will create automatically by default
//     Student(){
//       System.out.println("Constractor is called");
//     }
// }



// class Constructor{
// public static void main(String[] args){
//  //calling constructor
//  Student s1 = new Student("Pritam",20);
//    System.out.println(s1.name); 
//    System.out.println(s1.age);
// //    Constractor is called
// // Pritam
// // 20
//    }
// }

// class Student{
//     String name;
//     int age;
//     Student(String name,int age){
//         this.name = name;//
//         this.age = age;
//       System.out.println("Constractor is called");
//     }
// }

class Constructor{
    public static void main(String[] args){
      Student s1 = new Student();
      Student s2 = new Student("Pritam");
      Student s3 = new Student(110);
      Student s4 = new Student("PP",22);//this will show error as tehre is no constructor 
      //exists which has first parameter as string and second one as int
      
    }
}

class Student{
    String name ;
    int roll;
    //types of constructor
    //nopn parameterized constractor
    Student(){
        System.out.println("Constructor is called");
    }
    //parameterized constractor
    Student(String name){
        this.name = name;
    }
    Student(int roll){
        this.roll = roll;
    }

}