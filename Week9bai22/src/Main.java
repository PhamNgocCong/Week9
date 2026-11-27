interface Notifier{
    void send(String msg);
}
class EmailNotifier implements Notifier {
    @Override
    public void send(String msg) {
        System.out.println("Gui Email: " + msg);
    }
}
abstract class NotifierDecorator implements Notifier {
    protected Notifier wrappee;

    public NotifierDecorator(Notifier wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void send(String msg) {
        wrappee.send(msg);
    }
}
class SMSNotifier extends NotifierDecorator {
    public SMSNotifier(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("Gui SMS: " + msg);
    }
}

class FacebookNotifier extends NotifierDecorator {
    public FacebookNotifier(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("Gui Facebook: " + msg);
    }
}
public class Main {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();
        notifier = new FacebookNotifier(notifier);
        notifier = new SMSNotifier(notifier);

        notifier.send("Co thong bao moi!");
    }
}
