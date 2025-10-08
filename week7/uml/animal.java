package week7.uml;

public class animal {
    protected String name;
    protected int age;

    public animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public animal() {
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name){

    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){

    }

    public void makeSound(){

    }

    public String toString(){
        return name;
    } 

}
