package pratice;

public class Person{
    public String name;
    public int age;
    public char sex;
    public double weight;

    public void eat(String sth){
        System.out.println(name+"喜欢吃"+sth);
    }

    public String showMessage(){
        return "person:"+name+"age"+age+"sex"+sex+"weight"+weight;
    }

}