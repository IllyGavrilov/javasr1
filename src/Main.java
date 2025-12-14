interface Command {
    void execute();
}

class Light {
    public void turnOn() {
        System.out.println("Світло: УВІМКНЕНО (Light is ON)");
    }

    public void turnOff() {
        System.out.println("Світло: ВИМКНЕНО (Light is OFF)");
    }
}

class Television {
    public void on() {
        System.out.println("Телевізор: УВІМКНЕНО. Канал 1.");
    }

    public void off() {
        System.out.println("Телевізор: ВИМКНЕНО.");
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }
}

class TVOnCommand implements Command {
    private Television tv;

    public TVOnCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.on();
    }
}

class TVOffCommand implements Command {
    private Television tv;

    public TVOffCommand(Television tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.off();
    }
}

class RemoteControl {
    private Command slot;

    public void setCommand(Command command) {
        this.slot = command;
    }

    public void pressButton() {
        if (slot != null) {
            System.out.print("[Remote]: Натиснуто кнопку -> ");
            slot.execute();
        } else {
            System.out.println("[Remote]: Кнопка не налаштована.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Самостійна робота №1: Патерн Command ---\n");

        Light livingRoomLight = new Light();
        Television samsungTV = new Television();

        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);
        Command tvOn = new TVOnCommand(samsungTV);
        Command tvOff = new TVOffCommand(samsungTV);

        RemoteControl remote = new RemoteControl();

        System.out.println("--- Керування світлом ---");
        remote.setCommand(lightOn);
        remote.pressButton();

        remote.setCommand(lightOff);
        remote.pressButton();

        System.out.println("\n--- Керування телевізором ---");
        remote.setCommand(tvOn);
        remote.pressButton();

        remote.setCommand(tvOff);
        remote.pressButton();
    }
}