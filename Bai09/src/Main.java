import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Product{
    protected String type;
    protected String id;
    protected String name;

    public Product(String type, String id, String name) {
        this.type = type;
        this.id = id;
        this.name = name;
    }

    public abstract String getInfo();

}

class Food extends Product{
    protected String expiryDate;

    public Food(String type, String id, String name, String expiryDate){
        super(type, id, name);
        this.expiryDate = expiryDate;
    }

    @Override
    public String getInfo(){
        return this.name + " - " + this.expiryDate;
    }
}

class Electronic extends Product{
    protected String warrantyMonths;

    public Electronic(String type, String id, String name, String warrantyMonths){
        super(type, id, name);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getInfo(){
        return this.name + " - " + this.warrantyMonths + " thang bao hanh.";
    }
}

class Warehouse<T extends Product>{
    protected ArrayList<T> arr = new ArrayList<>();

    public void addProduct(T d){
        arr.add(d);
    }
    public void removeProduct(T d){
        arr.remove(d);
    }
    public void showInventory(){
        for (T x : arr){
            System.out.println(x.getInfo());
        }
    }
}

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Warehouse<Food> f = new Warehouse<>();
        Warehouse<Electronic> e = new Warehouse<>();
        System.out.println("NHPA VAP: ");
        System.out.println("5\r\n" + //
                        "F P01 Gao 2026-12-31\r\n" + //
                        "E P02 Tivi 24\r\n" + //
                        "F P03 Sua 2026-06-01\r\n" + //
                        "E P04 TuLanh 36\r\n" + //
                        "F P05 BanhMi 2026-03-25\r\n" + //
                        "");
        System.out.println("INPUT: ");

        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++){
            String[] parts = sc.nextLine().split(" ");
            if (parts[0].equals("F")){
                f.addProduct(new Food(parts[0], parts[1], parts[2], parts[3]));
            }
            else if (parts[0].equals("E")){
                e.addProduct(new Electronic(parts[0], parts[1], parts[2], parts[3]));
            }
        }

        System.out.println();
        System.out.println("START: ");
        System.out.println("KHO THUC PHAM: ");
        f.showInventory();
        System.out.println();
        System.out.println("KHO DIEN TU: ");
        e.showInventory();
        System.out.println("END !");


    }
}