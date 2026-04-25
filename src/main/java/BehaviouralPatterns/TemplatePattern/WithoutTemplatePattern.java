package BehaviouralPatterns.TemplatePattern;

class CSVParser{
    public void parse(){
        openFile();
        //CSV Specific Parsing Logic
        System.out.println("Parsing a CSV File");
        closeFile();
    }

    private void openFile(){
        System.out.println("Opening file");
    }

    private void closeFile(){
        System.out.println("Closing file");
    }
}

class JSONParser{
    public void parse(){
        openFile();
        //JSON Specific Parsing Logic
        System.out.println("Parsing a JSON File");
        closeFile();
    }

    private void openFile(){
        System.out.println("Opening file");
    }

    private void closeFile(){
        System.out.println("Closing file");
    }
}

public class WithoutTemplatePattern {
    public static void main(String[] args) {
        CSVParser csvParser = new CSVParser();
        csvParser.parse();
        JSONParser jsonParser = new JSONParser();
        jsonParser.parse();
    }
}
