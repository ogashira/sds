package components.calcComponents;

import java.util.ArrayList;
import java.util.List;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

import csves.DownLoadCsv;

public class Ps {

    private List<String[]> psData;
    private String file;
    private String encode;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();
    private final String PROPERTY_PATH_LINUX = "/mnt/c/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_WIN = "C:/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_MAC = "/Users/ogashira/Documents/"
                                   + "MyProgram/sds/masterData/sds.properties"; 
    private final String PROPERTY_PATH_SONOTA = "./sds.properties"; 



    public Ps(){
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "ps090907Linux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "ps090907Win";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "ps090907Mac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "ps090907Sonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("ps090907.csv読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "shift-JIS";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        psData = dlCsv.getCsvData();
    }

    //全てのpsﾃﾞｰﾀ
    public List<String[]> getPsData() {
        return psData;
    }


    public List<String[]> getPsPurpose(String sikakariHb) {
        List<String[]> psPurpose = new ArrayList<>();
        for (String[] line : psData) {
            if( line[0].equals(sikakariHb)) {
                psPurpose.add(line);
            }
        }
        return psPurpose;
    }

    //PSのトータル
    public float getTotal(List<String[]> psPurpose) {
        float total = 0;
        for (String[] line : psPurpose) {
            total += Float.parseFloat(line[3]);
        }
        return total;
    }

    //トータル1としたときの配合
    public void getPsRate(List<String[]> psPurpose, float total) {
        for (String[] line : psPurpose) {
            line[3] = Float.toString(Float.parseFloat(line[3]) / total);
        }
    }

}
