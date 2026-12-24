import java.util.Scanner;

public class LuyenTap2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int soLuongHocVien = 0;
        double tongDiem = 0.0;
        double diemCaoNhat = -1.0;
        double diemThapNhat = 11.0;

        while (true) {
            System.out.println("====== MENU ======");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int luaChon;
            if (scanner.hasNextInt()) {
                luaChon = scanner.nextInt();
            } else {
                System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập số 1, 2 hoặc 3.");
                scanner.next();
                continue;
            }

            switch (luaChon) {
                case 1:
                    System.out.println("\n--- Nhập điểm học viên (nhập -1 để dừng) ---");
                    while (true) {
                        System.out.print("Nhập điểm: ");
                        if (!scanner.hasNextDouble()) {
                            System.out.println("Điểm không hợp lệ. Nhập lại.");
                            scanner.next();
                            continue;
                        }

                        double diem = scanner.nextDouble();

                        if (diem == -1) {
                            break;
                        }

                        if (diem < 0 || diem > 10) {
                            System.out.println("Điểm không hợp lệ. Nhập lại.");
                            continue;
                        }

                        String xepLoai = xepLoaiHocLuc(diem);
                        System.out.println("Học lực: " + xepLoai);

                        if (soLuongHocVien == 0) {
                            diemCaoNhat = diem;
                            diemThapNhat = diem;
                        } else {
                            if (diem > diemCaoNhat) {
                                diemCaoNhat = diem;
                            }
                            if (diem < diemThapNhat) {
                                diemThapNhat = diem;
                            }
                        }

                        soLuongHocVien++;
                        tongDiem += diem;
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("\n--- KẾT QUẢ ---");
                    if (soLuongHocVien == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double diemTrungBinh = tongDiem / soLuongHocVien;
                        System.out.println("Số học viên đã nhập: " + soLuongHocVien);
                        System.out.printf("Điểm trung bình: %.2f%n", diemTrungBinh);
                        System.out.printf("Điểm cao nhất: %.2f%n", diemCaoNhat);
                        System.out.printf("Điểm thấp nhất: %.2f%n", diemThapNhat);
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Kết thúc chương trình.");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn 1, 2 hoặc 3.\n");
                    break;
            }
        }
    }

    private static String xepLoaiHocLuc(double diem) {
        if (diem < 5.0) {
            return "Yếu";
        } else if (diem < 7.0) {
            return "Trung bình";
        } else if (diem < 8.0) {
            return "Khá";
        } else if (diem < 9.0) {
            return "Giỏi";
        } else {
            return "Xuất sắc";
        }
    }
}
