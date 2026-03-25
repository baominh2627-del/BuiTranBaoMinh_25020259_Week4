interface CanFly{void fly();}
interface CanSwim{void swim();}
interface CanFight{void fight();}

class AcitionCharacter{
    public void fight(){
        System.out.println("Boxing...");
    }
}

class Hero extends AcitionCharacter implements CanFly, CanSwim, CanFight{
    // Vì lớp AcitionCharacter đã có hàm fight() nên không cần implement tại fight() nữa.
    public void swim(){System.out.println("Hero is swimming");}
    public void fly(){}

}


public class Main{
    public static void main(String[] args) {
        CanSwim h = new Hero();
        h.swim();
        CanFight h1 = (Hero) h;
        h1.fight();
    }
}