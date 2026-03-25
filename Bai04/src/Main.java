interface IData {
void show(); // Mặc định là public abstract
// java sẽ hiểu là: "public abstract void show();"
}

class DataManager implements IData {
// Cố tình KHÔNG ghi public
public void show() { 
System.out.println("Show Data");
}
}

public class Main{
    public static void main(String[] args) {
        System.out.println("TRUOC KHI SUA: show() in DataManager cannot implement show() in IData\r\n" + //
                        "attempting to assign weaker access privileges; was public");
        System.out.println("SAU KHI SUA: Show Data");
    }
}

/*
--> Lỗi: attempting to assign weaker access privileges; was public 1 error
Trong interface các methods mặc định là public (public abstract)
- Phương thức được địng nghĩa lại có phạm vi truy cập "không chặt hơn" phạm vi truy cập của lớp cơ sở
*/