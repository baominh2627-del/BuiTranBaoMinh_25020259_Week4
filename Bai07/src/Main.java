import java.util.*;

class Student{
    protected String id;
    protected String name;
    protected double gpa;

    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public double getGpa(){return this.gpa;}

    public String toString(){return this.id + " " + this.name + " " + this.gpa;}

    
}

public class Main{
    /*4
S01 NguyenVanA 7.5
S02 TranThiB 4.5
S03 LeVanC 8.0
S04 PhamVanD 5.0
 */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("NHAP INPUT NAY: \r\n" + //
                        "4\r\n" + //
                        "S01 NguyenVanA 7.5\r\n" + //
                        "S02 TranThiB 4.5\r\n" + //
                        "S03 LeVanC 8.0\r\n" + //
                        "S04 PhamVanD 5.0");
        System.out.println("INPUT:  ");
    
        ArrayList<Student> students = new ArrayList<>();

        // Nhập các phần tử vào trong mảng students
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++){
            String[] parts = sc.nextLine().split(" ");
            students.add(
                new Student(parts[0], parts[1], Double.parseDouble(parts[2]))
            );
        }
        
        System.out.println("--------------------------------------------");
        System.out.println("OUTPUT: ");


        System.out.println("After removing GPA < 5.0: ");
        students.removeIf(x -> x.getGpa() < 5.0);
        students.forEach((Student x) -> System.out.println(x));

        System.out.println();
        System.out.println("After sortingby name: ");
        Collections.sort(students, (Student o1, Student o2) -> -Double.compare(o1.getGpa(), o2.getGpa()));
        students.forEach(x -> System.out.println(x));




        System.out.println("END !");

    }
}