import org.example.command.Command;
import org.example.command.CommandFactory;
import org.example.command.CommandParsing;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        CommandParsing.PARSING.parsingText("file help", Command::execute);
    }
}