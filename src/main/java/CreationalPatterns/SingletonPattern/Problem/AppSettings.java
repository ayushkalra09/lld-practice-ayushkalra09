package CreationalPatterns.SingletonPattern.Problem;

public class AppSettings {
    private String databaseUrl;
    private String apiKey;

    public AppSettings(){
        //Read settings from a config file
        databaseUrl = "testUrl";
        apiKey = "testKey";
    }

    public String getDatabaseUrl(){
        return databaseUrl;
    }
    public String getApiKey(){
        return apiKey;
    }
}
