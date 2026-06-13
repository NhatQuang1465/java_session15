package lesson3;


import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products =
            new ArrayList<>();

    static Map<String, Order> orders =
            new HashMap<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n============== MENU ==============");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("==================================");

            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    deleteProduct();
                    break;

                case 3:
                    displayProducts();
                    break;

                case 4:
                    createOrder();
                    break;

                case 5:
                    addProductToOrder();
                    break;

                case 6:
                    displayOrder();
                    break;

                case 0:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addProduct() {

        try {

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Tên SP: ");
            String name = sc.nextLine();

            System.out.print("Giá: ");
            double price =
                    Double.parseDouble(sc.nextLine());

            Product product =
                    new Product(id, name, price);

            products.add(product);

            System.out.println("Thêm thành công!");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("Dữ liệu không hợp lệ!");
        }
    }

    private static void deleteProduct() {

        try {

            System.out.print("Nhập ID cần xóa: ");
            int id =
                    Integer.parseInt(sc.nextLine());

            Product found = null;

            for (Product p : products) {

                if (p.getId() == id) {
                    found = p;
                    break;
                }
            }

            if (found == null) {
                throw new ProductNotFoundException(
                        "Không tìm thấy sản phẩm");
            }

            products.remove(found);

            System.out.println("Xóa thành công!");

        } catch (ProductNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void displayProducts() {

        if (products.isEmpty()) {

            System.out.println(
                    "Danh sách sản phẩm trống");
            return;
        }

        for (Product p : products) {
            System.out.println(p);
        }
    }

    private static void createOrder() {

        System.out.print("Nhập mã đơn: ");
        String orderCode = sc.nextLine();

        System.out.print("Nhập Order ID: ");
        int orderId =
                Integer.parseInt(sc.nextLine());

        Order order =
                new Order(orderId);

        orders.put(orderCode, order);

        System.out.println(
                "Tạo đơn hàng thành công!");
    }

    private static void addProductToOrder() {

        try {

            System.out.print("Mã đơn hàng: ");
            String orderCode = sc.nextLine();

            Order order =
                    orders.get(orderCode);

            if (order == null) {

                throw new OrderNotFoundException(
                        "Đơn hàng không tồn tại");
            }

            System.out.print("ID sản phẩm: ");
            int id =
                    Integer.parseInt(sc.nextLine());

            Product found = null;

            for (Product p : products) {

                if (p.getId() == id) {
                    found = p;
                    break;
                }
            }

            if (found == null) {

                throw new ProductNotFoundException(
                        "Không tìm thấy sản phẩm");
            }

            order.addProduct(found);

            System.out.println(
                    "Thêm sản phẩm vào đơn thành công!");

        } catch (OrderNotFoundException |
                 ProductNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void displayOrder() {

        try {

            System.out.print("Nhập mã đơn hàng: ");
            String orderCode = sc.nextLine();

            Order order =
                    orders.get(orderCode);

            if (order == null) {

                throw new OrderNotFoundException(
                        "Đơn hàng không tồn tại");
            }

            System.out.println(order);

        } catch (OrderNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }
}