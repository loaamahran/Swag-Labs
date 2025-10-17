package Utilities;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class DataUtils {
    private static final String TestDataPath="src/test/resources/TestData/";
    //final result will be src/test/resources/TestData/loginData.json
    public static String getJsonData(String fileName,String field) throws FileNotFoundException//field ely hwa key jsoon
    {
//ageeb elfile save as file
        FileReader reader=new FileReader(TestDataPath+fileName+".json");
        JsonElement jsonElement= JsonParser.parseReader(reader);//b3ml parse ll json file yrg3ly k json element
        return jsonElement.getAsJsonObject().get(field).getAsString();}
    public static String getPropertyValue(String fileName,String field) throws IOException {
        Properties properties=new Properties();
        //Kda wslt any 3mlt load ll property file bta3y
        properties.load(new FileInputStream(TestDataPath+fileName+".properties"));
        return properties.getProperty(field);
    }}
