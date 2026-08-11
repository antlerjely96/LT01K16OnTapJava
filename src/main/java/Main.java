public class Main {
    public static void main(String[] args) {
        /*
            Biến (Variable): lưu trữ dữ liệu từ bàn phím nhập vào và hệ thống trả về
                - Đặc điểm
                    + Duy nhất
                    + Có 1 kiểu dữ liệu nhất định
                - Quy tắc đặt tên biến
                    + Chỉ chứa chữ cái, chữ số, _
                    + Không bắt đầu bằng số
                    + Không trùng từ khóa
                    + Phân biệt hoa thường
                - Khai báo biến:
                    + Khai báo và không gán giá trị
                        <kiểu_dữ_liệu> <tên_biến>;
                    + Khai báo và gán giá trị
                        <kiểu_dữ_liệu> <tên_biến> = <giá_trị>;

            Kiểu dữ liệu (data type): kiểu của giá trị mà biến lưu được
                int: số nguyên
                float/double: số thực
                char: ký tự
                string: chuỗi
                boolean: true hoặc false

            Từ khóa (keyword): từ được xây sẵn trong ngôn ngữ lập trình, có chức năng cố định, không thể thay đổi chức năng

            Toán tử (Operator): ký hiệu thể hiện các phép toán
                - Toán tử số học: +, -, *, /, %, ++, --
                - Toán tử quan hệ: >, <, >=, <=, ==, !=
                - Toán tử logic: &&, ||, !
                - Toán tử gán: =, +=, -=, *=, /=, %=

            Cấu trúc điều khiển rẽ nhánh (Condition): thực hiện 1 khối lệnh dựa trên 1 điều kiện
                if(condition){
                    code block;
                }

                if(condition){
                    code block 1;
                } else {
                    code block 2;
                }

                if(condition 1){
                    code block 1;
                } else if(condition 2){
                    code block 2;
                } ...
                else {
                    code block n;
                }

                if(condition 1){
                    if(condition 2){
                        code block;
                    }
                }

            Cấu trúc lựa chọn (switch - case):
                switch(<biến>){
                    case <giá_trị>:
                        code block;
                        break;
                    ...
                    default:
                        code block n;
                        break;
                }

            Vòng lặp (loop): thực hiện 1 khối lệnh nhiều lần
                for(tham số 1; tham số 2; tham số 3){
                    code block;
                }

                tham số 1;
                while(tham số 2){
                    code block;
                    tham số 3;
                }

                tham số 1;
                do{
                    code block;
                    tham số 3;
                } while (tham số 2);

                do {
                    tham số 1;
                    code block;
                    tham số 3;
                } while(tham số 2);

                Tham số 1: thời điểm bắt đầu vòng lặp => xác định điểm bắt đầu của vòng lặp đầu tiên
                Tham số 2: điều kiện duy trì vòng lặp => xác định điểm kết thúc
                Tham số 3: Bước nhảy của vòng lặp => xác định điểm bắt đầu của vòng lặp tiếp theo

                for(<kiểu_dữ_liệu> <tên_biến> : <Danh_sách_hoặc_mảng>){
                    code block;
                }

            Mảng (Array): tập hợp các phần tử có cùng kiểu dữ liệu, được phân biệt bằng chỉ số index
                - Index luôn bắt đầu từ 0
                - Khai báo mảng:
                    + Khai báo mảng không gán giá trị
                        <kiểu_dữ_liệu>[] <tên_mảng> = new <kiểu_dữ_liệu>[<số_phần_tử>];
                    + Khai báo mảng gán giá trị
                        <kiểu_dữ_liêu>[] <tên mảng> = {<giá_trị_1>, ...};
                - Truy xuất phần tử:
                    <tên_mảng>[<index>]
                Truy xuất lần lượt các phần tử: dùng vòng vặp chạy theo index

            Method: thực hiện 1 chức năng của chương trình
            Khai báo
                public <kiểu_dữ_liệu> <tên_method>(<Kiểu_dữ_liệu> <tên_tham_số>, ...){
                    Code block;
                    return <1_giá_trị_có_kiểu_dữ_liệu_giống_kiểu_dữ_liệu_method>;
                }
            Gọi method
                <tên_method>(<Danh_sách_đối_số>);
            Lưu ý:
                + Tên tham số không quan trọng mà quan trọng là truyền đúng đối số tương ứng
                    . Số lượng đối số = số lượng tham số
                    . Kiểu dữ liệu đối số = kiểu dữ liệu của tham số tương ứng
         */

        /*
            1.  Nhập mảng số nguyên có n phần tử
            a. Tìm min, max
            b. Sắp xếp mảng tăng dần
            c. Tách mảng trên thành 2 mảng: 1 mảng lưu phần tử giá trị chẵn,
                1 mảng lưu phần tử giá trị lẻ
         */

        /*
            OOP (Object-oriented programming - Lập trình hướng đối tượng)
                - Đưa đối tượng vào trong code
                - Đối tượng gồm:
                    + Thuộc tính: Thể hiện thông tin của đối tượng
                    + Phương thức: Hành vi của đối tượng

                - Lớp (Class): Khuôn mẫu thể hiện các thuộc tính, phương thức của đối tượng
                    Khai báo class
                        public class <tên_class>{
                            <access_modifier> <kiểu_dữ_liệu> <tên_thuộc_tính>;
                            <access_modifier> <kiểu_dữ_liệu> <tên_method>(<kiểu_dữ_liệu> <tên_tham_số>, ...){
                                code block;
                            }
                        }
                - Đối tượng (Object): Thể hiện cụ thể của 1 class
                    Khởi tạo đối tượng không gán giá trị thuộc tính
                        <tên_class> <tên_object> = new <tên_class>();
                    Khởi tạo đối tượng gán giá trị thuộc tính
                        <tên_class> <tên_object> = new <tên_class>(<giá_trị_1>, <giá_trị_2>, ...);
                    Khởi tạo mảng các đối tượng:
                        Khai báo mảng các đối tượng: <Tên_class>[] <Tên_mảng> = new <Tên_class>[<số_phần_tử>];
                        Khởi tạo từng phần tử trong mảng là 1 object: <Tên_class> <tên_mảng>[<index>] = new <Tên_class>();

                - Tính chất của OOP
                    + Tính kế thừa (Inheritance): 1 class có thể kế thừa thuộc tính, phương thức của class khác
                        . class con có tất cả thuộc tính, phương thức của class cha, class con có thể có những thuộc tính, phương thức riêng mà class cha không có.
                        . 1 class cha có thể có n class con, 1 class con chỉ có 1 class cha
                        public <tên_class_con> extends <tên_class_cha>{
                            Thuộc tính;
                            Phương thức
                        }
                    + Tính đa hình (Polymorphism): 1 method có thể được thực hiện khác nhau bởi các class khác nhau
                        . Nạp chồng (Overload): trong 1 class có nhiều method giống tên, khác tham số
                        . Ghi đè (Override): trong class cha con, có 1 method giống tên, tham số
                    + Tính đóng gói (Encapsulation): Thể hiện phạm vi truy cập của 1 thuộc tính hoặc phương thức thông qua access modifier
                        . public: truy cập từ mọi nơi trong project
                        . private: truy cập trong class. 1 thuộc tính private muốn có thể truy cập thì phải thông qua getter, setter
                        . protected: truy cập từ các class con bao gồm cả cùng package và khác package
                        . default: truy cập từ các class cùng package
                    + Tính trừu tượng (Abstraction): đưa ra khung, không có chi tiết
                        . Bán trừu tượng - Abstract class: chứa thuộc tính, phương thức thông thường, phương thức trừu tượng (Abstract method)
                            Khai báo
                                public abstract class <tên_class>{
                                    <access_modifier> <kiểu_dữ_liệu> <tên_thuộc_tính>;
                                    <access_modifier> <kiểu_dữ_liệu> <tên_method>(<kiểu_dữ_liệu> <tên_tham_số>, ...){
                                        code block;
                                    }
                                    <access_modifier> abstract <kiểu_dữ_liệu> <tên_method>(<kiểu_dữ_liệu> <tên_tham_số>, ...);
                                }
                        . Trừu tượng toàn phần - Interface: phương thức trừu tượng
                            Khai báo
                                public interface <tên_interface>{
                                    <access_modifier> abstract <kiểu_dữ_liệu> <tên_method>(<kiểu_dữ_liệu> <tên_tham_số>, ...);
                                }
                        Không thể tạo đối tượng cho abstract class và interface

                        Lưu ý:
                            class extends class
                            class extends abstract class
                            abstract class extends abstract class
                            interface extends interface
                            class implement interface

                Constructor: 1 phương thức đặc biệt, không có kiểu dữ liệu, có tên trùng với class chứa nó
                    - 2 loại constructor:
                        Constructor không có tham số
                            public <Tên_class>(){
                                code block;
                            }
                        Constructor có tham số
                            public <Tên_class>(tham số){
                                code block;
                            }
                    - Lưu ý:
                        - Trong class mặc định có constructor không có tham số
                        - Khi khai báo 1 constructor bất kỳ => constructor không có tham số mặc định biến mất => muốn dùng lại thì phải khai báo lại
         */

        /*
        1.	Xây dựng hệ thống quản lý nhân sự cơ bản
            a.	Viết Class cơ sở có tên là NhanVien (Employee). Lớp này phải có các trường dữ liệu private sau: MaSo (string), HoTen (string), và LuongCoBan (double). Tạo các properties công khai (public) để truy cập và thay đổi các trường dữ liệu này một cách hợp lý. Cài đặt một Constructor cho phép khởi tạo đối tượng với đủ 3 thông tin trên.
            b.	Viết Class NhanVienChinhThuc (FullTimeEmployee) kế thừa từ lớp NhanVien. Thêm một trường dữ liệu private mới cho lớp con là Thuong (Bonus - double) và một property công khai tương ứng.
            c.	Định nghĩa một Interface có tên là IInThongTin (IPrintable) với một phương thức công khai duy nhất: InChiTiet() (PrintDetails) không có tham số và không trả về giá trị. Thực thi (Implement) interface IInThongTin cho lớp NhanVienChinhThuc. Phương thức InChiTiet() phải in ra màn hình tất cả thông tin chi tiết (Mã số, Họ tên, Lương cơ bản, Thưởng) của nhân viên đó.
            d.	Trong lớp cơ sở NhanVien, định nghĩa một phương thức virtual tên là TinhLuongThucLinh() (CalculateActualSalary) trả về double. Phương thức này mặc định trả về LuongCoBan. Trong lớp NhanVienChinhThuc, ghi đè (override) phương thức TinhLuongThucLinh() để tính toán tổng lương thực lĩnh bao gồm LuongCoBan cộng với Thuong.
            e.	Viết một Class CongTy (Company) chứa một List (hoặc Collection tương đương) các đối tượng thuộc kiểu NhanVien. Cài đặt một phương thức TinhTongLuongPhaiTra() (CalculateTotalSalary) trong lớp CongTy để duyệt qua toàn bộ danh sách nhân viên và sử dụng tính năng Đa hình (Polymorphism) để tính và trả về tổng lương thực lĩnh (sử dụng phương thức TinhLuongThucLinh()) cho tất cả nhân viên trong công ty.
            f.	Trong hệ thống, cần áp dụng mức thuế khác nhau cho từng loại nhân viên (ví dụ: Nhân viên chính thức có thuế 10%, nhân viên thời vụ có thuế 5%). Yêu cầu sinh viên không được thay đổi cấu trúc của lớp NhanVien hiện tại. Sử dụng Abstract Class (hoặc Interface nâng cao) và áp dụng một mẫu thiết kế (ví dụ: Strategy Pattern đơn giản) để tính toán Tiền Thuế của một nhân viên, sau đó điều chỉnh phương thức TinhTongLuongPhaiTra() trong lớp CongTy.
                i.	Định nghĩa một Abstract Class (hoặc Interface) có tên ThueStrategy (TaxStrategy) với một phương thức trừu tượng TinhTienThue(double luong)
                ii.	Tạo hai lớp dẫn xuất cụ thể (ví dụ: ThueNVCThuc và ThueNVThoiVu) để thực thi logic tính thuế riêng (10% và 5%).
                iii.	Cập nhật lớp NhanVien để chứa một thuộc tính (property) ThueApDung kiểu ThueStrategy
                iv.	Cập nhật phương thức TinhTongLuongPhaiTra() trong lớp CongTy để nó truyền lương thực lĩnh của mỗi nhân viên vào ThueApDung của nhân viên đó để tính thuế, sau đó trừ đi tiền thuế đó để tính tổng lương ròng thực tế công ty phải chi trả.
         */
    }
}
