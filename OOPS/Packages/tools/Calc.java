//declaring package
//if i want to include calc as a package then i need o include it inside tools folder 
//and here in this folder i will declare i as a package 
//package packagename;
package tools;
class Calc{
    int x;
    int y;
    Calc(int x,int y){
        this.x = x;
        this.y = y;
    }
    int sum(){
        return (this.x+this.y);
    }
}