public  class CopyDemo1 {
    static void main() {
        //目标：使用字节流完成对文件的复制
        //源文件："C:\Users\Administrator\Pictures\Screenshots\屏幕截图 2025-09-30 165131.png"
        //目标文件 C:\Users\Administrator\Desktop\learn\learn-java\src\io\2
        //copyFile("C:\\Users\\Administrator\\Pictures\\Screenshots\\屏幕截图 2025-09-30 165131.png", "C:\\Users\\Administrator\\Desktop\\learn\\learn-java\\src\\io\\2");

        copyFile("C:\\Users\\Administrator\\Pictures\\Screenshots\\屏幕截图 2025-09-30 165131.png", "C:\\Users\\Administrator\\Desktop\\learn\\learn-java\\src\\io\\2");

    }
    public static void copyFile(String srcPath, String destPath) throws Exception {
        try(
        //1.创建输入流对象
        FileInputStream fis = new FileInputStream(srcPath);
        //2.创建输出流对象
        FileOutputStream fos = new FileOutputStream(destPath);
        )
        //3.完成文件复制
        int b;
        while ((b = fis.read()) != -1) {
            fos.write(b);
        }
        System.out.println("复制完毕");

    }catch (Exception e){
           e.printStackTrace();
       }
       }
}