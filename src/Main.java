

void main() {
    Button button = new Button();

    SmartLight light = new SmartLight();
    SmartAlarm alarm = new SmartAlarm();

    SmartScene scene = new SmartScene();
    scene.addDevice(light);
    scene.addDevice(alarm);
    scene.connect(button);

    button.click();
    button.click();
}