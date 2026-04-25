package BehaviouralPatterns.CommandPattern;

class TextEditor{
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

//UI Button Classes
class BoldButton{
    private TextEditor textEditor;
    public BoldButton(TextEditor textEditor){
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.boldText();
    }
}

class ItalicButton{
    private TextEditor textEditor;
    public ItalicButton(TextEditor textEditor){
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.italicizeText();
    }
}

class UnderlineButton{
    private TextEditor textEditor;
    public UnderlineButton(TextEditor textEditor){
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.underlineText();
    }
}

public class WithoutCommandPattern {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        BoldButton boldButton = new BoldButton(textEditor);
        ItalicButton italicButton = new ItalicButton(textEditor);
        boldButton.click();
        italicButton.click();
    }
}
