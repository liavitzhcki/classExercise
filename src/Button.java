public class Button {

    private Clickable[] listener = new Clickable[5];

    public boolean isFound(Clickable listener) {
        for (int i = 0; i < this.listener.length; i++) {
            if(this.listener[i] != null && this.listener[i] == listener)
                return false;
        }
        return true;
    }

    public int isFull() {
        for (int i = 0; i < this.listener.length; i++) {
            if (this.listener[i] == null)
                return i;
        }
        return -1;
    }

    public void removeListener(Clickable listener) {
        int i;
        for (i = 0; i < this.listener.length; i++) {
            if (this.listener[i] == listener)
                break;
        }
        if (i == 5) {
            System.out.println("listener not found");
            return;
        }
        this.listener[i] = null;
        for (int j = i; j < this.listener.length - 1; j++) {
            this.listener[j] = this.listener[j + 1];
        }
    }

    public void addListener(Clickable listener) {
        int i = isFull();
        if (i != -1 && isFound(listener)) {
            this.listener[i] = listener;
            return;
        }
        System.out.println("failed to add listener");

    }

    public void click() {
        for (Clickable clickable : listener) {
            if (clickable != null)
                clickable.onClick();
        }
    }
}
