public class SmartLight implements Clickable {
    private boolean isTurnedOn = false;
    private Button button;

    @Override
    public void onClick() {
        if (isTurnedOn) {
            isTurnedOn = false;
            System.out.println("light turned off");
        }
        else {
            isTurnedOn = true;
            System.out.println("light turned on");
        }
    }

    public void connect(Button button) {
        this.button = button;
        button.addListener(this);
    }

    public void disconnect(Button button) {
        button.removeListener(this);
    }
}
