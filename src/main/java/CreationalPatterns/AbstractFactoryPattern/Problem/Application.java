package CreationalPatterns.AbstractFactoryPattern.Problem;

//Windows UI Components
class WindowsButton{
    public void render(){
        System.out.println("Rendering windows button");
    }
}
class WindowsScrollBar{
    public void scroll(){
        System.out.println("Rendering windows scrollbar");
    }
}

//Mac UI Components
class MacOSButton{
    public void render(){
        System.out.println("Rendering mac os button");
    }
}
class MacOSScrollBar{
    public void scroll(){
        System.out.println("Rendering mac os scrollbar");
    }
}

public class Application {
    public static void main(String[] args) {
        //Windows UI
        WindowsButton button = new WindowsButton();
        WindowsScrollBar scrollBar = new WindowsScrollBar();

        button.render();
        scrollBar.scroll();
    }
}
