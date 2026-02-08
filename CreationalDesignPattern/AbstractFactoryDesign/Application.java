package CreationalDesignPattern.AbstractFactoryDesign;

interface  Button {
    void render();
}
interface  Scrollbar {
    void scroll();
}
class WindowButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering window button");
    }
}

class WindowScrollBar implements Scrollbar{
    @Override
    public void scroll() {
        System.out.println("Rendering window scrollbar");
    }
}

class MacOsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering MacOs button");
    }
}
class MacOsScrollBar implements Scrollbar {
    @Override
    public void scroll() {
        System.out.println("Rendering MacOs scrollbar");
    }
}

interface UIFactory {
    Button createButton();
    Scrollbar createScroll();
}

class WindowFactory implements  UIFactory {
    @Override
    public Button createButton() {
       return  new WindowButton();
    }

    @Override
    public Scrollbar createScroll() {
        return new WindowScrollBar();
    }
}
class  MacOsFactory implements UIFactory{
    @Override
    public Button createButton() {
        return  new MacOsButton();
    }

    @Override
    public Scrollbar createScroll() {
            return new MacOsScrollBar();
    }
}

public class Application {
    private final Button button;
    private final Scrollbar scrollbar;

    public Application(UIFactory factory){
        this.button = factory.createButton();
        this.scrollbar = factory.createScroll();
    }

    public void renderUI(){
        button.render();
        scrollbar.scroll();
    }

    public static void main(String[] args) {
        UIFactory windowFactory = new WindowFactory();
        UIFactory macOsFactory = new MacOsFactory();
        Application apps = new Application(windowFactory);
        Application app2 = new Application(macOsFactory);

        apps.renderUI();
        app2.renderUI();

    }
}
