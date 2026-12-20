public class SmartDoor implements  Clickable{
    private boolean isOpen = false;
    private Button button;

    @Override
    public void onClick() {
        if (isOpen) {
            isOpen = false;
            System.out.println("door is closed");
        }
        else {
            isOpen = true;
            System.out.println("door is open");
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
