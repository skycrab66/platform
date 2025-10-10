package com.fbi.platform.common.utils;

import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.util.Iterator;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Slf4j
public final class IoUtil {
    private IoUtil() {
    }

    public static Iterator<String> fileLineIterator(String path) {
        try{
            BufferedReader reader = new BufferedReader(new FileReader(path));
            Iterator<String> iterator = reader.lines().iterator();
            return iterator;
        }catch (FileNotFoundException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static BufferedWriter newWriter(String path) {
        try{
            return new BufferedWriter(new FileWriter(new File(path)));
        }catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static String pathJoin(String parent, String child) {
        String joinedPath = new File(parent, child).getPath();
        return joinedPath;
    }

    public static void makeDirsIfNotExist(String dir) {
        File file = new File(dir);
        if(!file.exists()) {
            file.mkdirs();
        }
    }
}
