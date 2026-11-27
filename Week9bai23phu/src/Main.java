interface ReportFormatter {
    String format(Report data);
}

class Report {
    private String title;
    private String content;

    Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    String getTitle() {
        return title;
    }

    String getContent() {
        return content;
    }
}

class JsonFormatter implements ReportFormatter {
    @Override
    public String format(Report data) {
        return "{\"title\":\"" + data.getTitle() + "\",\"content\":\"" + data.getContent() + "\"}";
    }
}

class XmlFormatter implements ReportFormatter {
    @Override
    public String format(Report data) {
        return "<report><title>" + data.getTitle() + "</title><content>" + data.getContent() + "</content></report>";
    }
}

class ReportService {
    private ReportFormatter formatter;

    ReportService(ReportFormatter formatter) {
        this.formatter = formatter;
    }

    String export(Report data) {
        return formatter.format(data);
    }
}

public class Main {
    public static void main(String[] args) {
        Report report = new Report("Báo cáo", "Nội dung");

        ReportService jsonService = new ReportService(new JsonFormatter());
        System.out.println(jsonService.export(report));

        ReportService xmlService = new ReportService(new XmlFormatter());
        System.out.println(xmlService.export(report));
    }
}
