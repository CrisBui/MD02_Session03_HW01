import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========== NHẬP THÔNG TIN HÓA ĐƠN =============");
        System.out.print("Nhập tên khách hàng: ");
        String customerName = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        String productName = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        float productPrice = Float.parseFloat(sc.nextLine());
        System.out.print("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean isMembership =  sc.nextBoolean();

        float totalPrice = productPrice * quantity;
        float VAT = totalPrice * 0.08f;
        float discount = 0;
        if (isMembership) {
            discount = totalPrice * 0.1f;
        }
        float total = totalPrice - discount + VAT;

        // in ra ket qua
        System.out.println("============ HÓA ĐƠN ============");
        System.out.printf("Khách hàng: %s", customerName);
        System.out.printf("\nSản phẩm: %s", productName);
        System.out.printf("\nGiá: %.2fVND", productPrice);
        System.out.printf("\nSố lượng: %d", quantity);
        System.out.printf("\nThành tiền: %.2f", totalPrice);
        System.out.printf("\nGiảm giá thành viên (10%): %.2f", discount);
        System.out.printf("\nTiền VAT (8%): %.2f", VAT);
        System.out.printf("\nTổng tiền thanh toán: %.2f", total);
        System.out.println("==================================");
        sc.close();
    }
}
