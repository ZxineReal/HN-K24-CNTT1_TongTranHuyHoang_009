package ra.presentation;

import ra.business.PlayerBusiness;

import java.util.Scanner;

public class PlayerManagement {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        PlayerBusiness playerBusiness = PlayerBusiness.getInstance();
        int choice = 0;

        do {
            try {
                System.out.println("""
                        ************* Quản lý cờ thủ *************
                        1. Hiển thị danh sách toàn bộ cờ thủ
                        2. Thêm mới cờ thủ
                        3. Cập nhật thông tin theo mã cờ thủ
                        4. Xóa theo mã cờ thủ
                        5. Tìm kiếm cờ thủ theo tên
                        6. Lọc danh sách cờ thủ xuất sắc
                        7. Sắp xếp danh sách giảm dần theo Elo
                        8. Thoát
                        Lựa chọn của bạn:
                        """);
                choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        playerBusiness.displayAllPlayers();
                        break;
                    case 2:
                        do {
                            playerBusiness.addPlayer();
                            System.out.println("Bạn có muốn tiếp tục thêm cờ thủ không (Y/N)");
                        } while (scanner.nextLine().equalsIgnoreCase("Y"));
                        break;
                    case 3:
                        System.out.println("Mời bạn nhập ID cờ thủ cần cập nhật:");
                        String findId = scanner.nextLine();
                        playerBusiness.updatePlayer(findId, scanner);
                        break;
                    case 4:
                        System.out.println("Mời bạn nhập ID cờ thủ cần xóa:");
                        String deleteId = scanner.nextLine();
                        playerBusiness.deletePlayer(deleteId);
                        break;
                    case 5:
                        System.out.println("Nhập tên cờ thủ cần tìm kiếm:");
                        String keyword = scanner.nextLine();
                        playerBusiness.findPlayer(keyword);
                        break;
                    case 6:
                        playerBusiness.sortPlayer();
                        break;
                    case 7:
                        playerBusiness.arrangePlayer();
                        break;
                    case 8:
                        System.out.println("Thoát chương trình");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số");
            } catch (Exception e) {
                System.out.println("Xảy ra lỗi khi nhập lựa chọn");
            }
        } while (choice != 8);
    }
}
