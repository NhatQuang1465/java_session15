package lesson1;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieManager<Movie> manager = new MovieManager<>();

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Sửa phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");
            System.out.print("Chọn: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    addMovie(sc, manager);
                    break;

                case 2:
                    updateMovie(sc, manager);
                    break;

                case 3:
                    deleteMovie(sc, manager);
                    break;

                case 4:
                    manager.displayMovies();
                    break;

                case 5:
                    searchMovie(sc, manager);
                    break;

                case 6:
                    System.out.println("Các phim có rating > 8.0:");
                    manager.filterByRating(8.0);
                    break;

                case 7:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addMovie(Scanner sc, MovieManager<Movie> manager) {

        try {
            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập tên phim: ");
            String title = sc.nextLine();

            System.out.print("Nhập đạo diễn: ");
            String director = sc.nextLine();

            System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
            LocalDate releaseDate =
                    LocalDate.parse(sc.nextLine());

            System.out.print("Nhập rating: ");
            double rating =
                    Double.parseDouble(sc.nextLine());

            Movie movie = new Movie(
                    id,
                    title,
                    director,
                    releaseDate,
                    rating
            );

            manager.addMovie(movie);

            System.out.println("Thêm phim thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Rating hoặc ID phải là số!");
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày! (yyyy-MM-dd)");
        }
    }

    private static void updateMovie(
            Scanner sc,
            MovieManager<Movie> manager) {

        try {
            System.out.print("Nhập ID phim cần sửa: ");
            int id = Integer.parseInt(sc.nextLine());

            Movie movie = manager.findById(id);

            if (movie == null) {
                System.out.println("Không tìm thấy phim!");
                return;
            }

            System.out.print("Tên mới: ");
            movie.setTitle(sc.nextLine());

            System.out.print("Đạo diễn mới: ");
            movie.setDirector(sc.nextLine());

            System.out.print("Ngày phát hành mới (yyyy-MM-dd): ");
            movie.setReleaseDate(
                    LocalDate.parse(sc.nextLine()));

            System.out.print("Rating mới: ");
            movie.setRating(
                    Double.parseDouble(sc.nextLine()));

            System.out.println("Cập nhật thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Rating phải là số!");
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày!");
        }
    }

    private static void deleteMovie(
            Scanner sc,
            MovieManager<Movie> manager) {

        try {
            System.out.print("Nhập ID phim cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            if (manager.deleteMovie(id)) {
                System.out.println("Xóa thành công!");
            } else {
                System.out.println("Không tìm thấy phim!");
            }

        } catch (NumberFormatException e) {
            System.out.println("ID phải là số!");
        }
    }

    private static void searchMovie(
            Scanner sc,
            MovieManager<Movie> manager) {

        System.out.print("Nhập tên phim cần tìm: ");
        String title = sc.nextLine();

        Movie movie = manager.searchByTitle(title);

        if (movie != null) {
            System.out.println(movie);
        } else {
            System.out.println("Không tìm thấy phim");
        }
    }
}