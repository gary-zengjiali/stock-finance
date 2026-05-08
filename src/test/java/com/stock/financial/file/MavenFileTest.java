package com.stock.financial.file;

import org.apache.commons.lang3.StringUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName: MavenFileTest
 * @description: TODO
 * @author: gary
 * @date: Created in 2022/12/23
 * @Version: 1.0
 **/
public class MavenFileTest {

    public static void main(String[] args) {
        Map<String, String> vMap = getAllVersion();
        Path path = Paths.get("/Users/gary/Documents/gradle.txt");
        try {
            List<String> list = Files.readAllLines(path);
            for (String s : list) {

                if (StringUtils.isBlank(s)) {
                    continue;
                }

                if (s.startsWith("#") || s.startsWith("         #")) {
                    continue;
                }
                if (s.startsWith("//") || s.startsWith("         //")) {
                    continue;
                }
                String version = "";
                if (s.indexOf("${") != -1) {
                    version = s.substring(s.indexOf("${") + 2, s.lastIndexOf("}"));
                }

                String c = s.replace("implementation group: '", "<dependency><groupId>");
                c = c.replace("', name: '", "</groupId><artifactId>");

                if (c.indexOf("', version: \"") != -1) {
                    c = c.replace("', version: \"", "</artifactId><version>");
                }
                if (c.indexOf("', version:  \"") != -1) {
                    c = c.replace("', version:  \"", "</artifactId><version>");
                }
                if (c.indexOf("', version: '") != -1) {
                    c = c.replace("', version: '", "</artifactId><version>");
                }
                if (c.indexOf("',  version: \"") != -1) {
                    c = c.replace("',  version: \"", "</artifactId><version>");
                }



                if(c.lastIndexOf("}\"")!=-1) {
                    c = c.replace("}\"", "}</version></dependency>");
                }

                if(c.lastIndexOf("'")!=-1) {
                    c = c.replace("'", "</version></dependency>");
                }

                if(StringUtils.isNotBlank(version)) {
                    c = c.replace("${" + version + "}", vMap.get(version));
                }

                System.out.println(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Map<String, String> getAllVersion() {
        Map<String, String> vMap = new HashMap<>();
        Path path = Paths.get("/Users/gary/Documents/version.txt");
        try {
            List<String> list = Files.readAllLines(path);
            for (String s : list) {
                if (s.startsWith("#")) {
                    continue;
                }
                String[] vs = s.split("=");
                vMap.put(vs[0].trim(), vs[1]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return vMap;
    }
}
