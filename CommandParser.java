import exceptions.*;
public class CommandParser {

    public static Command parse(String input) {
        String[] tokens = input.trim().split("\\s+");

        if (tokens.length == 0)
            throw new InvalidCommandException("Empty command");

        CommandType type;
        try {
            type = CommandType.valueOf(tokens[0].toUpperCase());
        } catch (Exception e) {
            throw new InvalidCommandException("Invalid command type");
        }

        switch (type) {
            case PUT:
                if (tokens.length < 3)
                    throw new InvalidCommandException("PUT needs key and value");
                Integer key = Integer.parseInt(tokens[1]);
                String value = tokens[2];
                Long ttl = null;
                if (tokens.length == 4) {
                    ttl = Long.parseLong(tokens[3]);
                    if (ttl <= 0)
                        throw new InvalidTTLException("TTL must be positive");
                }
                return new Command(type, key, value, ttl);

            case GET:
            case DELETE:
                if (tokens.length != 2)
                    throw new InvalidCommandException("Command needs key");
                return new Command(type, Integer.parseInt(tokens[1]), null, null);

            case START:
            case STOP:
            case EXIT:
                return new Command(type, null, null, null);

            default:
                throw new InvalidCommandException("Unknown command");
        }
    }
}

