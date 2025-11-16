package Test.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataReader
{
    public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException
    {
        String json= FileUtils.readFileToString(new File(System.getProperty("User.dir")+"\\src\\test\\java\\Test\\data\\PurchaseOrder.json"),
        StandardCharsets.UTF_8);


        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(
                json,new TypeReference<List<HashMap<String,String>>>() {} );

        return data;
    }
}
