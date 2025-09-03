package utilityFiles;

import java.util.Properties;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

	@DataProvider(name = "credentialsProvider")
    public Object[][] getCredentials() {
        Properties props = DatasetFromPropFile.getProperties();

        int count = 0;
        for (Object key : props.keySet()) {
            if (key.toString().startsWith("username")) {
                count++;
            }
        }

        Object[][] data = new Object[count][2];

        for (int i = 1; i <= count; i++) {
            String username = props.getProperty("username" + i);
            String password = props.getProperty("password" + i);
            data[i - 1][0] = username;
            data[i - 1][1] = password;
        }

        return data;
    }
	
	
}
