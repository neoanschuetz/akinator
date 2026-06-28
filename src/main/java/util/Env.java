package util;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;

public class Env {

    private final Dotenv dotenv;

    public Env() {
        this(".env");
    }

    public Env(String path) {
        File file = new File(path);
        String dir = file.getParentFile() != null ? file.getParentFile().getPath() : ".";
        String name = file.getName();
        this.dotenv = Dotenv.configure()
                .directory(dir)
                .filename(name)
                .ignoreIfMissing()
                .load();
    }

    public String get(String key) {
        return dotenv.get(key);
    }

    public String get(String key, String defaultValue) {
        String val = dotenv.get(key);
        return val != null ? val : defaultValue;
    }

    public Integer getInteger(String key) {
        String val = dotenv.get(key);
        if (val == null) return null;
        try { return Integer.parseInt(val.trim()); }
        catch (NumberFormatException e) { return null; }
    }

    public int getInteger(String key, int defaultValue) {
        Integer val = getInteger(key);
        return val != null ? val : defaultValue;
    }

    public Double getDouble(String key) {
        String val = dotenv.get(key);
        if (val == null) return null;
        try { return Double.parseDouble(val.trim()); }
        catch (NumberFormatException e) { return null; }
    }

    public double getDouble(String key, double defaultValue) {
        Double val = getDouble(key);
        return val != null ? val : defaultValue;
    }

    public Boolean getBoolean(String key) {
        String val = dotenv.get(key);
        if (val == null) return null;
        return val.trim().equalsIgnoreCase("true");
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        Boolean val = getBoolean(key);
        return val != null ? val : defaultValue;
    }
}
