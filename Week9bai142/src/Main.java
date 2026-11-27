import java.util.ArrayList;
import java.util.List;

class ReportTemplate implements Cloneable {
    private String title;
    private String footer;
    private List<String> sections;

    public ReportTemplate(String title, String footer, List<String> sections) {
        this.title = title;
        this.footer = footer;
        this.sections = new ArrayList<>(sections);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public List<String> getSections() {
        return sections;
    }

    @Override
    public ReportTemplate clone() {
        try {
            ReportTemplate copy = (ReportTemplate) super.clone();
            copy.sections = new ArrayList<>(this.sections);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return "ReportTemplate{" +
                "title='" + title + '\'' +
                ", footer='" + footer + '\'' +
                ", sections=" + sections +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {
        List<String> baseSections = List.of("Tổng quan", "Phân tích", "Kết luận");
        ReportTemplate original = new ReportTemplate(
                "Báo cáo mẫu chuẩn",
                "Tài liệu nội bộ - 2026",
                baseSections
        );

        ReportTemplate copy1 = original.clone();
        copy1.setTitle("Báo cáo doanh thu Quý I");
        copy1.getSections().add("Phụ lục doanh thu");

        ReportTemplate copy2 = original.clone();
        copy2.setTitle("Báo cáo vận hành hệ thống");

        System.out.println("Bản gốc:  " + original);
        System.out.println("Bản sao 1: " + copy1);
        System.out.println("Bản sao 2: " + copy2);
    }
}
