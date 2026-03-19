package ra.business;

import ra.entity.ChessPlayer;

import java.util.*;

public class PlayerBusiness {
    private static PlayerBusiness instance;

    private PlayerBusiness(){
        System.out.println("Kết nối với PlayerBusiness");
    }

    public static PlayerBusiness getInstance() {
        if (instance == null) {
            instance = new PlayerBusiness();
        }
        return instance;
    }

    List<ChessPlayer> list = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void displayAllPlayers() {
        try {
            if (list.isEmpty()) {
                System.out.println("Danh sách cờ thủ rỗng");
            } else {
                for (ChessPlayer chessPlayer : list) {
                    chessPlayer.displayData();
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi hiển thị danh sách");
        }
    }

    public void addPlayer() {
        try {
            ChessPlayer newPlayer = new ChessPlayer();
            newPlayer.inputData(scanner);

            Optional<ChessPlayer> otp = list.stream().filter(p -> p.getPlayerId().equals(newPlayer.getPlayerId())).findFirst();
            if (otp.isEmpty()) {
                list.add(newPlayer);
            } else {
                System.out.println("Mã cờ thủ đã tồn tại");
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi thêm cờ thủ");
        }
    }

    public void updatePlayer(String id, Scanner scanner) {
        try {
            if (list.isEmpty()) {
                System.out.println("Danh sách cờ thủ rỗng");
                return;
            }

            Optional<ChessPlayer> otp = list.stream().filter(p -> p.getPlayerId().equalsIgnoreCase(id)).findFirst();
            if (otp.isEmpty()) {
                System.out.println("Mã cờ thủ không tồn tại trong hệ thống");
            } else {
                ChessPlayer p = otp.get();

                while(true) {
                    System.out.println("Nhập tên cờ thủ:");
                    String name = scanner.nextLine();
                    if (!name.trim().isEmpty()) {
                        p.setPlayerName(name);
                        break;
                    } else {
                        System.out.println("Tên cờ thủ không hợp lệ");
                    }
                }

                while (true) {
                    try {
                        System.out.println("Nhập tuổi cờ thủ:");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        if (age >= 18) {
                            p.setAge(age);
                            break;
                        } else {
                            System.out.println("Tuổi không hợp lệ");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi nhập tuổi");
                        scanner.nextLine();
                    }
                }

                while (true) {
                    try {
                        System.out.println("Nhập elo cờ thủ:");
                        int elo = scanner.nextInt();
                        scanner.nextLine();
                        if (elo >= 0) {
                            p.setElo(elo);
                            break;
                        } else {
                            System.out.println("Elo không hợp lệ");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi nhập elo");
                        scanner.nextLine();
                    }
                }

                System.out.println("Cập nhật thông tin cờ thủ thành công");
                p.displayData();
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi cập nhật thông tin cờ thủ");
        }
    }

    public void findPlayer(String keyword) {
        try {
            List<ChessPlayer> result = list.stream().filter(p -> p.getPlayerName().toLowerCase().contains(keyword.toLowerCase())).toList();
            if (result.isEmpty()) {
                System.out.println("Mã cờ thủ không tồn tại trong hệ thống");
            } else {
                System.out.println("Tìm thấy " + result.size() + " kết quả:");
                for (ChessPlayer p : result) {
                    p.displayData();
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi tìm kiếm cờ thủ");
        }
    }

    public void deletePlayer(String id) {
        try {
            boolean removed = list.removeIf(p -> p.getPlayerId().equals(id));
            if (removed) {
                System.out.println("Xóa cờ thủ " + id + " thành công");
            } else {
                System.out.println("Mã cờ thủ không tồn tại trong hệ thống");
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi xóa cờ thủ");
        }
    }

    public void sortPlayer(){
        try {
            List<ChessPlayer> result = list.stream().filter(p -> p.getElo() >= 1500).toList();
            if (result.isEmpty()) {
                System.out.println("Không có cờ thủ nào trên 1500 Elo");
            } else {
                System.out.println("Danh sách cờ thủ xuất sắc:");
                for (ChessPlayer p : result) {
                    p.displayData();
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi lọc cờ thủ");
        }
    }

    public void arrangePlayer() {
        try {
            System.out.println("Danh sách cờ thủ theo Elo giảm dần:");
            list.stream().sorted((a, b) -> (b.getElo() - a.getElo())).forEach(ChessPlayer::displayData);
        } catch (Exception e) {
            System.out.println("Lỗi khi sắp xếp cờ thủ");
        }
    }

}
