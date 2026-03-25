class Pair<K, V>{
    private K key;
    private V value;

    public Pair(K key, V value){
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }
    public String toString(){
        return this.key + " - " + this.value;
    }
}

public class Main {
    public static void main(String[] args) {
        Pair<String, Integer> p1 = new Pair<String, Integer>("TUOI", 20); // có thể dùng <>
        Pair<String, String> p2 = new Pair<String, String>("MA SV", "SV001");
        Pair<Integer, Double> p3 = new Pair<Integer, Double>(105, 21.5);
        // Gan sai
        //Pair<String, Integer> p4 = new Pair<String, Integer>("TUOI", "Minh");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        //System.out.println(p4);
        System.out.println("THANH CONG!");
    }
}
/*
Giải thích:

Khi lập trình, IDE chỉ kiểm tra các lỗi cú pháp (syntax checking) trong quá trình gõ code. Vì vậy một số lỗi về kiểu dữ liệu (type mismatch) có thể chưa được phát hiện ngay.

Đến khi chương trình được biên dịch bằng Java compiler (javac), compiler sẽ thực hiện semantic analysis và static type checking. Lúc này hệ thống mới phát hiện rằng String không tương thích với Integer, nên sẽ báo lỗi compile-time error.

Tóm tắt:

IDE → kiểm tra syntax error khi gõ.
javac → kiểm tra type checking / semantic error khi compile.
Vì vậy lỗi String ≠ Integer chỉ xuất hiện khi compile. */
