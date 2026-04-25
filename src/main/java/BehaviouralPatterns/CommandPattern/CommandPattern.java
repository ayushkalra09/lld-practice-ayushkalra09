package BehaviouralPatterns.CommandPattern;

interface Command{
    void execute();
}

//Concrete Classes for Commands
class BoldCommand implements Command{
    private TextEditor2 editor;

    public BoldCommand(TextEditor2 editor){
        this.editor = editor;
    }

    @Override
    public void execute() {
        editor.boldText();
    }
}

class ItalicCommand implements Command{
    private TextEditor2 editor;

    public ItalicCommand(TextEditor2 editor){
        this.editor = editor;
    }

    @Override
    public void execute() {
        editor.italicizeText();
    }
}

class UnderlineCommand implements Command{
    private TextEditor2 editor;

    public UnderlineCommand(TextEditor2 editor){
        this.editor = editor;
    }

    @Override
    public void execute() {
        editor.underlineText();
    }
}

//Button Class
class Button{
    private Command command;
    public void setCommand(Command command){
        this.command = command;
    }
    public void click(){
        command.execute();
    }
}

class TextEditor2{
    public void boldText(){
        System.out.println("Text has been bolded.");
    }
    public void italicizeText(){
        System.out.println("Text has been italicized.");
    }
    public void underlineText(){
        System.out.println("Text has been underlined.");
    }
}

public class CommandPattern {
    public static void main(String[] args) {
        TextEditor2 textEditor2 = new TextEditor2();

        //Button
        Button button = new Button();
        button.setCommand(new BoldCommand(textEditor2));

        button.click();

        button.setCommand(new ItalicCommand(textEditor2));
        button.click();
    }
}
