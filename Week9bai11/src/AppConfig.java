public class AppConfig {
    private static AppConfig instance = null;

    private String appName;
    private String version;
    private String logLevel;

    private AppConfig() {
        this.appName = "MyApp";
        this.version = "1.0.0";
        this.logLevel = "INFO";
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println(AppConfig.getInstance().hashCode());
        });

        Thread t2 = new Thread(() -> {
            System.out.println(AppConfig.getInstance().hashCode());
        });

        t1.start();
        t2.start();
    }
}
