interface Button {
    void render();
}

interface Checkbox {
    void render();
}

class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Hiển thị Button theo phong cách Windows.");
    }
}

class WindowsCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Hiển thị Checkbox theo phong cách Windows.");
    }
}

class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Hiển thị Button theo phong cách macOS.");
    }
}

class MacCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Hiển thị Checkbox theo phong cách macOS.");
    }
}

interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class WindowsFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

public class Main {
    private final Button button;
    private final Checkbox checkbox;

    public Main(UIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.render();
    }

    public static void main(String[] args) {
        String config = (args.length > 0) ? args[0] : "win";

        UIFactory factory;
        if ("win".equals(config)) {
            factory = new WindowsFactory();
        } else if ("mac".equals(config)) {
            factory = new MacFactory();
        } else {
            throw new IllegalArgumentException("Tham số không hợp lệ (chỉ hỗ trợ 'win' hoặc 'mac'): " + config);
        }

        Main app = new Main(factory);
        app.renderUI();
    }
}
