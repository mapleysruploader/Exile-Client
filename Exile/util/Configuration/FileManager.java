package Exile.util.Configuration;

import com.google.gson.Gson;

import java.io.*;

public class FileManager {

    private static Gson gson = new Gson();

    private static File ROOT_DIR = new File("Exile");
    private static File MODS_DIR = new File(ROOT_DIR, "Mods");

    public static void init() {
        if(!ROOT_DIR.exists()) ROOT_DIR.mkdirs();
        if(!MODS_DIR.exists()) MODS_DIR.mkdirs();
    }

    public static Gson getGson() {
        return gson;
    }

    public static File getModsDir() {
        return MODS_DIR;
    }

    public static boolean writeJsonToFile(File file, Object obj) {
        try {
            if(file.exists()) {
                file.createNewFile();
            }

            FileOutputStream outStream = new FileOutputStream(file);
            outStream.write(gson.toJson(obj).getBytes());
            outStream.close();
            return true;
        } catch (IOException e) {
            return false;
        }

    }
    public static <T extends Object> T readFromJson(File file, Class<T> c) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder builder = new StringBuilder();
            String line;

            while((line = bufferedReader.readLine()) != null) {
                builder.append(line);
            }
            bufferedReader.close();
            inputStreamReader.close();
            fileInputStream.close();

            return gson.fromJson(builder.toString(), c);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
