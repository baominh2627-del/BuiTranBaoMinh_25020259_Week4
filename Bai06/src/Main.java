import java.util.Arrays;

class ArrayUtils{
    public static <T> void swap(T[] array, int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    public static <T extends Comparable<T>> void sort(T[] array){
        for (int i = 0; i < array.length - 1; i++){
            for (int j = 0; j < array.length - 1; j++){
                if (array[j].compareTo(array[j + 1]) > 0){
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1]= temp;
                }
            }
        }
    }
}

class Student implements Comparable<Student>{
    protected String name;
    protected String birth;
    protected double gpa;

    public Student(String name, String birth, double gpa) {
        this.name = name;
        this.birth = birth;
        this.gpa = gpa;
    }
    public String getName(){return this.name;}
    public String getBirth(){return this.birth;}
    public double getGpa(){return this.gpa;}

    public String toString(){
        return this.name + " " + this.birth + " " + this.gpa;
    }

    // @Override
    // public int compareTo(Student other){
    //     if (this.gpa > other.getGpa()){
    //         return -1;
    //     }
    //     else {
    //         return 1;
    //     }
    // }

    // @Override
    // public int compareTo(Student other) {
    //     return Double.compare(this.gpa, other.gpa);
    // }
    
    @Override
    public int compareTo(Student other) {
        // ví dụ sắp xếp theo GPA tăng dần
        if (this.gpa > other.getGpa()){return -1;}
        else {return 1;}
    }

}


public class Main {
    public static void main(String[] args) {
        Integer[] a = {5, 1, 3, 2};
        String[] b = {"Java", "C++", "Python"};
        Student[] c = {new Student("Bui Tran Bao Minh", "02/06/2000", 4.0),
            new Student("Ling", "1/1/1999", 2.0),
            new Student("Long", "2/2/3000", 3.0)
        };

        ArrayUtils.sort(a);
        ArrayUtils.sort(b);
        ArrayUtils.sort(c);
        for (Integer x : a){
            System.out.print(x + " ");
        }
        System.out.println();
        for (String x : b){
            System.out.print(x + " ");
        }
        System.out.println();
        for (Student x : c){
            System.out.print(x + " | ");
        }

    }
}
