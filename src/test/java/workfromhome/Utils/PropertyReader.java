package workfromhome.Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyReader {
    // responsibility if this class is to read and give the values mapped to the corresponding keys.
    // here we are going to use the property legacy class which is a part of collection framework in java.

    public static String readkey(String key){
        Properties properties = new Properties();

        try{
            // read the data.property file.
            FileInputStream fileInputStream = new FileInputStream("src/test/Resources/data.properties");
            properties.load(fileInputStream);
        }catch (Exception ex){
            System.out.printf("Error reading properties file %s",ex.getMessage()); // The string "%s" is a format specifier,takes the next input provided
        }
        return properties.getProperty(key);
    }


    // here we can do method overloading too just concept (but this is wrong need to correct the input key to the String)
//    public static  Integer readkey (Integer key){
//        Properties properties = new Properties();
//        try{
//            FileInputStream fileInputStream = new FileInputStream("src/test/java/workfromhome/Resources/data.properties");
//            properties.load(fileInputStream);
//        }
//        catch (Exception ex ){
//            System.out.printf(ex.getMessage());
//        }
//        return Integer.parseInt(properties.getProperty(String.valueOf(key)));
//        // OR
//       // return Integer.valueOf(properties.getProperty(String.valueOf(key)));
//    }

    // this one is better
    public static  Integer readkey2 (String key){
        Properties properties = new Properties();
        try{
            FileInputStream fileInputStream = new FileInputStream("src/test/Resources/data.properties");
            properties.load(fileInputStream);
        }
        catch (Exception ex ){
            System.out.printf(ex.getMessage());
        }
        return Integer.parseInt(properties.getProperty(key));
        // OR
        // return Integer.valueOf(properties.getProperty(key));
    }

    // concept still need to cover

    // Even the correct version has issues:
    //1️⃣ FileInputStream is not closed
    //→ Resource leak

    //2️⃣ Catching generic Exception
    //→ Bad practice

    //3️⃣ System.out.printf(ex.getMessage())
    //→ Incorrect logging usage

    //4️⃣ Possible NullPointerException
    //If key is missing



}
