#!/bin/bash
# Di chuyển vào thư mục src
cd src
# Compile tất cả file .java
javac *.java
# Nếu compile lỗi thì dừng
if [ $? -ne 0 ]; then
  echo "Compile lỗi!"
  exit 1
fi
# Chạy chương trình
java Main
