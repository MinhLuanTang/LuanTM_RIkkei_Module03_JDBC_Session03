import java.util.Scanner;

public class LuyenTap3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int soNhanVien = 0;
        double tongLuong = 0.0;
        double luongCaoNhat = -1.0;
        double luongThapNhat = 500_000_001.0;
        double tongTienThuong = 0.0;

        while (true) {
            System.out.println("=========== MENU ===========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon;
            if (scanner.hasNextInt()) {
                luaChon = scanner.nextInt();
            } else {
                System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập số từ 1 đến 4.\n");
                scanner.next();
                continue;
            }

            switch (luaChon) {
                case 1:
                    System.out.println("--- Nhập lương nhân viên (nhập -1 để kết thúc) ---");
                    while (true) {
                        System.out.print("Nhập lương: ");
                        if (!scanner.hasNextDouble()) {
                            System.out.println("Lương không hợp lệ. Nhập lại.");
                            scanner.next();
                            continue;
                        }

                        double luong = scanner.nextDouble();

                        if (luong == -1) {
                            break;
                        }

                        if (luong < 0 || luong > 500_000_000) {
                            System.out.println("Lương không hợp lệ. Nhập lại.");
                            continue;
                        }

                        String phanLoai = phanLoaiThuNhap(luong);
                        System.out.println("→ Phân loại: " + phanLoai);

                        if (soNhanVien == 0) {
                            luongCaoNhat = luong;
                            luongThapNhat = luong;
                        } else {
                            if (luong > luongCaoNhat) {
                                luongCaoNhat = luong;
                            }
                            if (luong < luongThapNhat) {
                                luongThapNhat = luong;
                            }
                        }

                        soNhanVien++;
                        tongLuong += luong;
                        tongTienThuong += tinhThuong(luong);
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("\n--- Thống kê ---");
                    if (soNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double luongTrungBinh = tongLuong / soNhanVien;
                        System.out.println("Số nhân viên: " + soNhanVien);
                        System.out.printf("Tổng lương: %,.0f VND%n", tongLuong);
                        System.out.printf("Lương trung bình: %,.0f VND%n", luongTrungBinh);
                        System.out.printf("Lương cao nhất: %,.0f VND%n", luongCaoNhat);
                        System.out.printf("Lương thấp nhất: %,.0f VND%n", luongThapNhat);
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("\n--- Tính tổng số tiền thưởng nhân viên ---");
                    if (soNhanVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        System.out.printf("Tổng tiền thưởng nhân viên: %,.0f VND%n", tongTienThuong);
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Kết thúc chương trình.");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 4.\n");
                    break;
            }
        }
    }

    private static String phanLoaiThuNhap(double luong) {
        if (luong < 5_000_000) {
            return "Thu nhập thấp";
        } else if (luong <= 15_000_000) {
            return "Trung bình";
        } else if (luong <= 50_000_000) {
            return "Khá";
        } else {
            return "Cao";
        }
    }

    private static double tinhThuong(double luong) {
        if (luong <= 5_000_000) {
            return luong * 0.05;
        } else if (luong <= 15_000_000) {
            return luong * 0.10;
        } else if (luong <= 50_000_000) {
            return luong * 0.15;
        } else if (luong <= 100_000_000) {
            return luong * 0.20;
        } else {
            return luong * 0.25;
        }
    }
}
