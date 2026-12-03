package semester1.practice13;

import java.util.HashMap;

public class Task24 {
    public static void run(){
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            Command command = commands.get(name);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Невідома команда: " + name);
            }
        }
    }
}

interface Command {
    void execute();
}

class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Доступні команди: /help, /status, /version");
    }
}

class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Система працює стабільно, усі сервіси онлайн");
    }
}

class VersionCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Версія застосунку: 2.4.0");
    }
}
