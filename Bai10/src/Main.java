import java.util.ArrayList;
import java.util.Scanner;

abstract class MediaItem{
    protected String type;
    protected String id;
    protected String name;
    protected String userName;
    protected int size;

    public MediaItem(String type, String id, String name, String userName, int size) {
        this.type = type;
        this.id = id;
        this.name = name;
        this.userName = userName;
        this.size = size;
    }
}

class Book extends MediaItem{
    public Book(String type, String id, String name, String userName, int size) {
        super(type, id, name, userName, size);
    }
    public String toString(){
        return this.name + " - " + this.userName + " - " + this.size;
    }
} 

class DVD extends MediaItem{
    public DVD(String type, String id, String name, String userName, int size) {
        super(type, id, name, userName, size);
    }
    public String toString(){
        return this.name + " - " + this.userName + " - " + this.size;
    }
}

class LibrarySection<T extends MediaItem>{
    ArrayList<T> arr = new ArrayList<>();

    public void addMediaItem(T m){
        arr.add(m);
    }
    public void removeMediaItem(T m){
        arr.remove(m);
    }
    public void showInventory(){
        for (T x : arr){
            System.out.println(x);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibrarySection<Book> b = new LibrarySection<>();
        LibrarySection<DVD> d = new LibrarySection<>();
        System.out.println("NHAP VAO: ");
        System.out.println("4\r\n" + //
                        "B M01 LapTrinhJava NguyenVanA 350\r\n" + //
                        "D M02 Avengers Russo 120\r\n" + //
                        "B M03 CauTrucDuLieu LeVanB 280\r\n" + //
                        "D M04 Interstellar Nolan 169\r\n" + //
                        "");
        System.out.println("INPUT: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++){
            String[] parts = sc.nextLine().split(" ");
            if (parts[0].equals("B")){
                b.addMediaItem(new Book(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
            }
            else if (parts[0].equals("D")){
                d.addMediaItem(new DVD(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
            }
        }

        System.out.println();
        System.out.println("OUTPUT: ");
        System.out.println("KHU VUC SACH: ");
        b.showInventory();
        System.out.println();
        System.out.println("KHU VUC DVD: ");
        d.showInventory();
        System.out.println("*END !");
    }
}
