public class SmartAlarm implements Clickable{

    private int count = 0;
    private Button button;

    @Override
    public void onClick() {
        count++;
        System.out.println("alarm count = " +count);
    }

    public void connect(Button button) {
        this.button = button;
        button.addListener(this);
    }

    public void disconnect(Button button) {
        button.removeListener(this);
    }
}
