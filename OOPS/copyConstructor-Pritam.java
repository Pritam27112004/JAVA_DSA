class copyConstructor{
    public static void main(String[] args) {
      Student s1 = new Student();
      s1.name = "Pritam";
      s1.roll = 11;
            s1.marks[0] = 90;
        s1.marks[1] = 80;
        s1.marks[2] = 70;
      s1.password = "1234";
        
      Student s2 = new Student(s1);
      s2.password = "xysz";
         //now let me change the marks of s1
      s1.marks[0] = 100;
    //   for(int i =0;i<3;i++){
    //     System.out.println(s2.marks[i]); //marks of s1 will be printed 90,80,70
    //     //after changing the s1.marks[0] value to 100
    //     //s2.marks[0] wil xhange to 100 for 90  as this constractor is copying by referance (shallwow coppy constractor)



    //   }

    //now after using deep copy constructor
      for(int i =0;i<3;i++){
        System.out.println(s2.marks[i]);//90 80 70
        //the changed value is not reflected in s2 
      }

      
//Note : both roll(int (premitive data type))(call by value) , name (string) (immutable in nature) are act as deep copy , like 
//for shallow copy example of we try to chaneg s1.roll = 30(some other value) then s1 = 30, s2 = 11 , behave like deep copy 



    }
}

class Student{
    String name ;
    int roll;
    String password;
    int marks[];


    //copy constructor
    //---Shallow copy constractor----
    // Student(Student s1){

    //     //s1 er property s2 te copy korlo
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.password = s1.password;
    //     this.marks = s1.marks;

    // }
    //--deep copy constractor--
    Student(Student s1){
    marks  = new int[3];
    this.name = s1.name;
    this.roll = s1.roll;
    for(int i =0;i<marks.length;i++){
        this.marks[i] = s1.marks[i];
    }
    }
    Student(){
        marks = new int[3];
        System.out.println("Constructor is called");
    }
    Student(String name){
        marks = new int[3];
        this.name = name;
    }
    Student(int roll){
        marks = new int[3];
        this.roll = roll;
    }
}

//lazy copy -- https://stackoverflow.com/questions/7698312/why-lazy-copy-when-we-have-deep-copy-and-shallow-copy