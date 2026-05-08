package com.stock.financial.thread;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class InputTest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("请输入一个带中文的字符串，和要截取的字节数：");
            String str = scan.next();
            int    num = scan.nextInt();

            byte[] buf = str.getBytes(StandardCharsets.UTF_8);
            if (num <= buf.length) {
                System.out.println("请输入正确，即将截取字符串...");
                int times = 0;
                for (int i = 0; i < num; i++) {
                    if (buf[i] < 0) {
                        times++;
                    }
                }
                if (times % 2 == 1) {
                    num--;
                }
                String out = new String(buf, 0, num);
                System.out.println("截取的字符串是：" + out);
                System.out.println();
            } else {
                try {
                    throw new IllegalArgumentException("截取字符串超出字符串长度...");
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
