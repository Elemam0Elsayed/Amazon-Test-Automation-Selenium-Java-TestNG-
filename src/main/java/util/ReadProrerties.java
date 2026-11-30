package util;


import org.apache.commons.io.FileUtils;

import java.io.File;
import java.util.Collection;
import java.util.Properties;

public class ReadProrerties {

  public static Properties LoadProperties() {
    Properties properties = new Properties();
    try {
        Collection<File> properiterFields ;
        properiterFields = FileUtils.listFiles(new File("src/main/resources"), new String[]{"properties"}, true);
        properiterFields.forEach(file -> {
          try {
            properties.load(FileUtils.openInputStream(file));
          } catch (Exception e) {
              System.out.println("Error loading properties file");
          }
          properties.putAll(System.getProperties());
          System.getProperties().putAll(properties);
        });


    } catch (Exception e) {
        System.out.println("Error loading properties file");
    }
    return null;
  }
  public static String getProperty(String key) {
      try {
          return System.getProperty(key);
      }
      catch (Exception e) {
          System.out.println("Error getting property value for key: " + key);
          return null;}

  }
}
