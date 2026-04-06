import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String path1 = "D:\\Games\\savegames\\save1.dat";
        String path2 = "D:\\Games\\savegames\\save2.dat";
        String path3 = "D:\\Games\\savegames\\save3.dat";

        GameProgress gameProgress1 = new GameProgress(5, 10, 15, 1);
        GameProgress gameProgress2 = new GameProgress(6, 7, 9, 11);
        GameProgress gameProgress3 = new GameProgress(7, 11, 15, 4);

        GameProgress.saveGame(path1, gameProgress1);
        GameProgress.saveGame(path2, gameProgress2);
        GameProgress.saveGame(path3, gameProgress3);

        List <String> listFiles = new ArrayList<>();
        listFiles.add(path1);
        listFiles.add(path2);
        listFiles.add(path3);

        GameProgress.zipFiles("D:\\Games\\savegames\\zip.zip", listFiles);
    }
}
