/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
class animal{ 
    void eat(){
        System.out.println("animal is eating");
    }
    
    }
class dog extends animal{
    void walk(){
        System.out.println("dog is walking");
    }
}
class labra extends dog{
    
}
public class Main
{ 
	public static void main(String[] args) {
	    dog d1=new dog();
	    d1.eat();
	    labra l1=new labra();
	    l1.walk();
	    
	}
}