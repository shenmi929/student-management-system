package utils;

import java.util.Scanner;

public class InputUtil {
    private static Scanner sc = new Scanner(System.in);

    //获取整数
    public static int getInt(){
        while(true){
            try{
                int num = sc.nextInt();
                return num;
            } catch (Exception e) {
                System.out.println("输入错误，请重新输入整数：");
                sc.nextLine();
            }
        }
    }

    //获取字符串
    public static String getString(){
        return sc.next();
    }

    //获取双精度浮点数
    public static double getDouble(){
        while(true){
            try{
                double num = sc.nextDouble();
                return num;
            }catch (Exception e){
                System.out.println("输入错误，请重新输入小数：");
                sc.nextLine();
            }
        }
    }
}
