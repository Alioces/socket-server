import org.example.net.command.CommandFactory;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println(CommandFactory.FACTORY.getAllRegisteredCommandNames());
        CommandFactory.FACTORY.create("file",null).execute();
    }
}