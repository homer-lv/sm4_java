# 设置JDK路径
$jdkPath = 'C:\Program Files\Java\jdk-1.8\bin'
$env:PATH = "$jdkPath;$env:PATH"

# 编译Java文件
javac -encoding UTF-8 -cp ".;lib\hutool-all-5.8.39.jar" SM4.java SM4Test.java

# 运行程序
java -cp ".;lib\hutool-all-5.8.39.jar" SM4Test