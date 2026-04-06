import java.io.*;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class GameProgress implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int health;
    private final int weapons;
    private final int lvl;
    private final double distance;

    public GameProgress(int health, int weapons, int lvl, double distance) {
        this.health = health;
        this.weapons = weapons;
        this.lvl = lvl;
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "GameProgress{" +
                "health=" + health +
                ", weapons=" + weapons +
                ", lvl=" + lvl +
                ", distance=" + distance +
                '}';
    }

    public static String saveGame(String link, GameProgress gameProgress) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(link))) {
            oos.writeObject(gameProgress);
        } catch (IOException e) {
            e.getMessage();
        }
        return link;
    }

    public static String zipFiles(String zipPath, List<String> stringLists) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath))) {
            for (String stringList : stringLists) {
                File file = new File(stringList);
                try (FileInputStream fileInputStream = new FileInputStream(file)) {
                    ZipEntry entry = new ZipEntry(stringList);
                    zos.putNextEntry(entry);
                    byte[] bytes = new byte[fileInputStream.available()];
                    fileInputStream.read(bytes);
                    zos.write(bytes);
                    zos.closeEntry();
                } catch (IOException ex) {
                    ex.getMessage();
                }
            }
        } catch (Exception ex) {
            ex.getMessage();
        }
        for (String stringList : stringLists) {
            File file = new File(stringList);
            file.delete();
        }

        return zipPath;
    }
}

