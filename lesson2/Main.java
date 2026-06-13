package lesson2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SubjectManager<Subject> manager = new SubjectManager<>();

        while (true) {

            System.out.println("\n===== QUẢN LÝ MÔN HỌC =====");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học theo tín chỉ");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    manager.displaySubjects();
                    break;

                case 2:
                    addSubject(sc, manager);
                    break;

                case 3:
                    deleteSubject(sc, manager);
                    break;

                case 4:
                    searchSubject(sc, manager);
                    break;

                case 5:
                    System.out.println("\nCác môn học có số tín chỉ > 3:");
                    manager.filterByCredits();
                    break;

                case 6:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addSubject(Scanner sc,
                                   SubjectManager<Subject> manager) {

        try {

            System.out.print("Nhập mã môn học: ");
            String code = sc.nextLine();

            System.out.print("Nhập tên môn học: ");
            String name = sc.nextLine();

            int credits;

            while (true) {

                try {

                    System.out.print("Nhập số tín chỉ: ");
                    credits = Integer.parseInt(sc.nextLine());

                    if (credits < 0 || credits > 10) {
                        throw new IllegalArgumentException(
                                "Số tín chỉ phải từ 0 đến 10");
                    }

                    break;

                } catch (NumberFormatException e) {
                    System.out.println("Tín chỉ phải là số nguyên!");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
            String startDate = sc.nextLine();

            Subject subject =
                    new Subject(code, name, credits, startDate);

            manager.addSubject(subject);

            System.out.println("Thêm môn học thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void deleteSubject(Scanner sc,
                                      SubjectManager<Subject> manager) {

        System.out.print("Nhập mã môn học cần xóa: ");
        String code = sc.nextLine();

        if (manager.removeSubject(code)) {
            System.out.println("Xóa môn học thành công!");
        } else {
            System.out.println("Không tìm thấy môn học có mã: " + code);
        }
    }

    private static void searchSubject(Scanner sc,
                                      SubjectManager<Subject> manager) {

        System.out.print("Nhập tên môn học cần tìm: ");
        String name = sc.nextLine();

        manager.searchByName(name);
    }
}