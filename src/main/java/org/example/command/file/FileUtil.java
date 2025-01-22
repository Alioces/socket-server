package org.example.command.file;

import org.example.exception.CommandRuntimeException;

import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.util.Set;

class FileUtil{
    public static void scanDirectory(Writer out, File file){
        try {
            if (file.isFile()){
                out.write(file.getAbsolutePath() + "\n");
                out.flush();
            }else {
                File[] directory = file.listFiles();
                if (directory != null){
                    if (directory.length == 0){
                        out.write(file.getAbsolutePath() + "\\\n");
                        out.flush();
                    }
                    for(File file1 : directory){
                        scanDirectory(out, file1);
                    }
                }
            }
        } catch (IOException e) {
            throw new CommandRuntimeException("连接失败!");
        }
    }

    public static void scanDirectory(Set<String> paths, File file){
        if (file.isFile()){
            paths.add(file.getAbsolutePath() + " f");
        }else {
            File[] directory = file.listFiles();
            if (directory != null){
                if (directory.length == 0){
                    paths.add(file.getAbsolutePath() + " d");
                }
                for(File file1 : directory){
                    scanDirectory(paths, file1);
                }
            }
        }
    }
}