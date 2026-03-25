interface Iworkable{
    void work();
}
abstract class Employee implements Iworkable{
    protected String type;
    protected String id;
    protected String name;
    protected double baseSalary;

    public Employee(String type, String id, String name, double baseSalary){
        this.type = type;
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    abstract public double calculatePay();
    
    /*
    Không bắt buộc implements hàm wrok() của interface 
     Vì Emplyee là 1 abstract class nên:
     - Không cần phải override hết các abstract methods của interface
     - abstract class được phép chứa abstract methods
     - abstracts methods của interface chưa được implements trong Emplyee thì sẽ được implements ở subclass của Emplyee
     - "Lớp thường" bắt buộc phải implements toàn bộ những abstract methods chưa được implements thì mới có thể khởi tạo được;
    */
    public void work(){
        System.out.println("DA HOAN THANH HOP DONG!");
    }
}

class OfficeWorker extends Employee{

    public OfficeWorker(String type, String id, String name, double baseSalary){
        super(type, id, name, baseSalary);
    }
    @Override
    public double calculatePay(){
        return this.baseSalary;
    }

    @Override
    public void work(){
        System.out.println("DANG SOAN THAO VAN BAN....");
    }
    public String toString(){
        return this.name + " - Pay: " + String.format("%.1f", calculatePay());
    }
    public String getType(){return this.type;}
}

class Teachnician extends Employee{
    protected double overtimeHours;
    
    public Teachnician(String type, String id, String name, double baseSalary, double overtimeHours){
        super(type, id, name, baseSalary);
        this.overtimeHours = overtimeHours;
    }
    @Override
    public double calculatePay(){
        return baseSalary + overtimeHours * 20000L;
    }

    @Override
    public void work(){
        System.out.println("LAP DAT THIET BI...");
    }
    public String toString(){
        return this.name + " - Pay: " + String.format("%.1f", calculatePay());
    }
    public String getType(){return this.type;}
}

public class Main{
    public static void main(String[] args) {
        System.out.println("BAT DAU:");
        int n = 3;
        Employee[] arr = new Employee[n];
        arr[0] = new OfficeWorker("O", "E01", "NguyenVanA", 5000000D);
        arr[1] = new Teachnician("T", "E02", "TranThiB", 5000000D, 30D);
        arr[2] = new OfficeWorker("O", "E03", "LeVanC", 4500000D);

        double total = 0;
        for (Employee x : arr){
            total += x.calculatePay();
            System.out.println(x);
            x.work();
            System.out.println();
        }
        System.out.println(total);
        System.out.println("KET THUC!");
    }
}

