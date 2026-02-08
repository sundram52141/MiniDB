public class CommandExecutor implements Runnable {

    private final Command command;
    private final InMemoryDatabase<String> db;

    public CommandExecutor(Command command, InMemoryDatabase<String> db) {
        this.command = command;
        this.db = db;
    }

    @Override
    public void run() {
        switch (command.getType()) {
            case PUT:
                db.put(command.getKey(), command.getValue(), command.getTtl());
                break;
            case GET:
                System.out.println("Value: " + db.get(command.getKey()));
                break;
            case DELETE:
                db.delete(command.getKey());
                break;
            case START:
                db.start();
                break;
            case STOP:
                db.stop();
                break;
            default:
                break;
        }
    }
}

