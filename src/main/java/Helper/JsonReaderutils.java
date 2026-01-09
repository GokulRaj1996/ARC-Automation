package Helper;

import com.google.gson.stream.JsonReader;
import io.grpc.internal.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Scanner;

public class JsonReaderutils {

    /**
     * Returns the key corresponding to the given value in the JSON object.
     *
     * @return The key associated with the value as a String, or a message indicating value not found.
     */
    public static String getValueByKey( String fileName ,String key) throws Exception {

        String jsonString = String.valueOf(loadJsonFromResource(fileName+".json"));
        JSONObject jsonObj = new JSONObject(jsonString);
        if (jsonObj.has(key)) {
            System.out.println(jsonObj.get(key).toString());
            return jsonObj.get(key).toString(); // Return value as a String
        } else {
            return "Key not found"; // Return a message if the key is not found
        }
    }
    /**
     * Reads JSON from a file located in the resources folder.
     *
     * @param fileName The name of the file in the resources folder.
     * @return A JSONObject containing the data from the file.
     * @throws Exception if an error occurs while reading the file.
     */
    public static JSONObject loadJsonFromResource(String fileName) throws Exception {
        InputStream is = JsonReader.class.getClassLoader().getResourceAsStream("testDataFiles/"+fileName);

        if (is == null) {
            throw new IllegalArgumentException("File not found: " + fileName);
        }
        try (Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name())) {
            String json = scanner.useDelimiter("\\A").next();
            return new JSONObject(json);
        }
    }

    public static void main(String[] args) {
        try {
            // Load JSON from file in the resources folder
            //   String jsonString = String.valueOf(loadJsonFromResource("data.json"));

            // Test with different keys
            String[] keysToFind = {"name", "age", "city", "occupation", "country", "nonexistentKey"};

                String value = getValueByKey( "Testdata" ,"limitvalue");

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
