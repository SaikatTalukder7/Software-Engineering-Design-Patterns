public class AppConfig {
    private static final AppConfig instance = new AppConfig();

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return instance;
    }

    public String getCurrency() {
        return "Tk.";
    }
}
