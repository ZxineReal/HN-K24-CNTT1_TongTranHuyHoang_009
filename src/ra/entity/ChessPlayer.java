package ra.entity;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ChessPlayer {
    private String playerId;
    private String playerName;
    private int age;
    private int elo;

    public ChessPlayer() {
    }

    public ChessPlayer(String playerId, String playerName, int age, int elo) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.age = age;
        this.elo = elo;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getElo() {
        return elo;
    }

    public void setElo(int elo) {
        this.elo = elo;
    }

    public void inputData(Scanner scanner){
        try {
            while (true) {
                System.out.println("Nhập ID cờ thủ:");
                String id = scanner.nextLine();
                if (!id.trim().isEmpty()) {
                    this.playerId = id;
                    break;
                } else {
                    System.out.println("ID cờ thủ không hợp lệ");
                }
            }

            while(true) {
                System.out.println("Nhập tên cờ thủ:");
                String name = scanner.nextLine();
                if (!name.trim().isEmpty()) {
                    this.playerName = name;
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
                        this.age = age;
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
                        this.elo = elo;
                        break;
                    } else {
                        System.out.println("Elo không hợp lệ");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Lỗi nhập elo");
                    scanner.nextLine();
                }
            }

            System.out.println("Thêm cờ thủ thành công!");

        } catch (Exception e){
            System.out.println("Lỗi khi nhập thông tin cờ thủ");
        }
    }

    public void displayData() {
        System.out.println("ID: " + playerId + " | Name: " + playerName + " | Age: " + age + " | Elo: " + elo);
    }
}
