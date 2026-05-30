class Static{
    public static void main(String args[]){
        Student s1 = new Student();
        s1.SchoolName = "PP";
        Student s2 = new Student();

        System.out.println(s2.SchoolName); //PP
        //we havent declasred the value for s2.SchoolName but it is schowing PP that means
        //for static variable if we change the value for any object then
         //the value will be changed for all the objects variables 
         //Note : static variable created once in teh memory
         
    }    
}

class Student{
    String name;
    int roll;
    static String SchoolName;
    static String schoolName; //this school name will be same throughout all objects
    void setName(String Name){
       this.name = Name;
    }
    String getName(){
        return this.name;
    }
    void setRoll(int roll){
       this.roll = roll;
    }
    int getRoll(){
        return this.roll;
    }
}