package BehaviouralPatterns.TemplatePattern;

abstract class DataParser{
    //Template Method Define the steps of the algortihm
    public final void parse(){
        openFile();
        parseData();
        closeFile();
    }

    protected void openFile(){
        System.out.println("Opening file");
    }

    protected void closeFile(){
        System.out.println("Closing file");
    }

    protected abstract void parseData();
}

//CSV Parser
class CSVParser2 extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV Data");
    }
}

//JSON Parser
class JSONParser2 extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing JSON Data");
    }
}

public class TemplatePattern {
    public static void main(String[] args) {
        DataParser csvParser = new CSVParser2();
        DataParser jsonParser = new JSONParser2();

        csvParser.parse();
        jsonParser.parse();
    }
}
