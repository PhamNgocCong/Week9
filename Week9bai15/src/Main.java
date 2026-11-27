class Logger {
    private static Logger instance;

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

interface Export {
    void export(String data);
}

class PdfExport implements Export {
    @Override
    public void export(String data) {
        System.out.println("Export PDF: " + data);
    }
}

class ExcelExport implements Export {
    @Override
    public void export(String data) {
        System.out.println("Export Excel: " + data);
    }
}

abstract class ExportFactory {
    public abstract Export createExport();
}

class PdfExportFactory extends ExportFactory {
    @Override
    public Export createExport() {
        return new PdfExport();
    }
}

class ExcelExportFactory extends ExportFactory {
    @Override
    public Export createExport() {
        return new ExcelExport();
    }
}

class OldPlayer {
    void playFile(String name) {
        System.out.println("Playing old file: " + name);
    }
}

interface Player {
    void play(String name);
}

class PlayerAdapter implements Player {
    private OldPlayer oldPlayer;

    public PlayerAdapter(OldPlayer oldPlayer) {
        this.oldPlayer = oldPlayer;
    }

    @Override
    public void play(String name) {
        oldPlayer.playFile(name);
    }
}

class Config {
    private String env;
    private int timeout;

    public Config(String env, int timeout) {
        this.env = env;
        this.timeout = timeout;
    }

    public Config copy() {
        return new Config(this.env, this.timeout);
    }

    public void setEnv(String env) {
        this.env = env;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public void show() {
        System.out.println("Env: " + env + " | Timeout: " + timeout);
    }
}

public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        logger1.log("Khoi dong ung dung");
        System.out.println("Cung 1 Logger: " + (logger1 == logger2));

        ExportFactory pdfFactory = new PdfExportFactory();
        ExportFactory excelFactory = new ExcelExportFactory();
        Export pdf = pdfFactory.createExport();
        Export excel = excelFactory.createExport();
        pdf.export("BaoCao.pdf");
        excel.export("BangDiem.xlsx");

        Player player = new PlayerAdapter(new OldPlayer());
        player.play("baihat.mp3");

        Config goc = new Config("Prod", 3000);
        Config banSao = goc.copy();
        banSao.setEnv("Dev");
        banSao.setTimeout(5000);

        goc.show();
        banSao.show();
    }
}
