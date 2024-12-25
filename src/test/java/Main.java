import java.io.File;

import static org.example.net.client.NetClient.getAvailablePort;

public class Main {
    public static void main(String[] args) {
//        CommandParsing.PARSING.parsingText("file help", Command::execute);
//        System.out.println(System.getProperty("user.dir"));
//        File file = new File("E:\\wudu\\Documents\\java\\OKHttp\\static\\client");
//        printFile(file);
//        FileCommand fileCommand = new FileCommand();
//        Class<? extends Command> classType = FileCommand.class;
//        System.out.println(fileCommand.getClass().equals(classType));

        System.out.println(getAvailablePort());

    }

    private static void printFile(File file){
        if (file.isFile()){
            System.out.println(file.getAbsolutePath());
        }else {
            File[] directory = file.listFiles();
            if (directory != null){
                if (directory.length == 0){
                    System.out.println(file.getAbsolutePath() + "\\");
                }
                for(File file1 : directory){
                    printFile(file1);
                }
            }
        }
    }
}