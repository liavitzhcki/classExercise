public class SmartScene implements Clickable{
    private Clickable[] clickables = new Clickable[3];
    private Button button;

    public boolean isFound(Clickable device) {
        for (int i = 0; i < this.clickables.length; i++) {
            if(this.clickables[i] != null && this.clickables[i] == device)
                return false;
        }
        return true;
    }

    public int isFull() {
        for (int i = 0; i < this.clickables.length; i++) {
            if (this.clickables[i] == null)
                return i;
        }
        return -1;
    }

    public void addDevice(Clickable device) {
        int i = isFull();
        if (i != -1 && isFound(device)) {
            clickables[i] = device;
            return;
        }
        System.out.println("failed to add device");
    }

    public void connect(Button button) {
        this.button = button;
        button.addListener(this);
    }

    public void disconnect(Button button) {
        button.removeListener(this);
    }

    @Override
    public void onClick() {
        for (Clickable clickable : clickables) {
            if (clickable != null)
                clickable.onClick();
        }
    }
}
