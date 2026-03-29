package Ex10_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        ArrayList<Student>list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true){
            try {
                System.out.println("----MENNU---");
                System.out.println("1. Thêm sinh viên");
                System.out.println("2. Hiên thị danh sách");
                System.out.println("3. Thoát");
                System.out.println("Lựa chọn từ 1-3 : ");
                int Choice = Integer.parseInt(sc.nextLine());
                switch (Choice) {
                    case 1 :
                        System.out.println("Nhập tên sinh viên :");
                        String name = sc.nextLine();
                        System.out.println("Nhập tuổi :");
                        int age = Integer.parseInt(sc.nextLine());
                        System.out.println("Nhập điểm trung bình : ");
                        double grade = Double.parseDouble(sc.nextLine());
                        list.add(new Student(name,age,grade));
                        System.out.println("Đã thêm sinh viên .");
                        break;
                    case 2 :
                        System.out.println("Hiển thị danh sách siên viên.");
                        if (list.isEmpty()){
                            System.out.println("Danh sách trống!!");
                        }else {
                           for (Student s : list){
                               System.out.println(s);
                           }
                        }
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập đúng định dạng số ,");
            }
        }
    }
}
