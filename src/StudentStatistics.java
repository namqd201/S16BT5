import java.util.*;
import java.util.stream.Collectors;

public class StudentStatistics {
    public static void main(String[] args) {
        // 1. Khởi tạo danh sách ít nhất 10 sinh viên thuộc nhiều chuyên ngành
        List<Student> students = Arrays.asList(
                new Student("An", "IT", 8.5),
                new Student("Bình", "IT", 7.0),
                new Student("Chi", "Marketing", 9.0),
                new Student("Dũng", "IT", 6.5),
                new Student("Giang", "Marketing", 8.0),
                new Student("Hạnh", "Design", 7.5),
                new Student("Khôi", "Design", 8.8),
                new Student("Lan", "IT", 9.2),
                new Student("Minh", "Business", 7.2),
                new Student("Nam", "Business", 6.0)
        );

        // 2. Thống kê sinh viên theo chuyên ngành dùng groupingBy và counting()
        // Trả về một Map<String, Long> với Key là tên ngành và Value là số lượng
        Map<String, Long> majorStats = students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));

        // 3. Sắp xếp kết quả theo số lượng sinh viên giảm dần
        // Dùng entrySet().stream().sorted() để xử lý Map
        System.out.println("--- THỐNG KÊ SINH VIÊN THEO CHUYÊN NGÀNH (GIẢM DẦN) ---");
        majorStats.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> {
                    // 4. In kết quả ra màn hình theo format yêu cầu
                    System.out.println("Chuyên ngành: " + entry.getKey());
                    System.out.println("- Số lượng sinh viên: " + entry.getValue());
                    System.out.println("-------------------------");
                });
    }
}