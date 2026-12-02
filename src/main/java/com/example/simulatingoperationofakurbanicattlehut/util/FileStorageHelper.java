package com.example.simulatingoperationofakurbanicattlehut.util;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class FileStorageHelper {

        public static <T> void writeList(String filePath, List<T> list) {
            try {
                File file = new File(filePath);
                file.getParentFile().mkdirs();

                ObjectOutputStream out = new ObjectOutputStream(
                        new FileOutputStream(file)
                );

                out.writeObject(list);
                out.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static <T> List<T> readList(String filePath) {
            File file = new File(filePath);

            if (!file.exists()) {
                return new ArrayList<>();
            }

            try (ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(file))) {

                return (List<T>) in.readObject();

            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
                return new ArrayList<>();
            }
        }
    }
