Giải thích:

Khi lập trình, IDE chỉ kiểm tra các lỗi cú pháp (syntax checking) trong quá trình gõ code. Vì vậy một số lỗi về kiểu dữ liệu (type mismatch) có thể chưa được phát hiện ngay.

Đến khi chương trình được biên dịch bằng Java compiler (javac), compiler sẽ thực hiện semantic analysis và static type checking. Lúc này hệ thống mới phát hiện rằng String không tương thích với Integer, nên sẽ báo lỗi compile-time error.

Tóm tắt:

IDE → kiểm tra syntax error khi gõ.
javac → kiểm tra type checking / semantic error khi compile.
Vì vậy lỗi String ≠ Integer chỉ xuất hiện khi compile.