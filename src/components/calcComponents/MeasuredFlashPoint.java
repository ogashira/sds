package components.calcComponents;


import csves.DownLoadCsv;
import structures.StructPhysicalData;

import java.util.List;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;


public class MeasuredFlashPoint {

    private List<String[]> measuredFlashPointData;
    private String sikakariHb;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();
    private final String PROPERTY_PATH_LINUX = "/mnt/c/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_WIN = "C:/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_MAC = "/Users/ogashira/Documents/"
                                   + "MyProgram/sds/masterData/sds.properties"; 
    private final String PROPERTY_PATH_SONOTA = "./sds.properties"; 


    public MeasuredFlashPoint(String hinban){

        String file;
        String encode;

        Sikakari sikakari = new Sikakari(hinban);
        sikakariHb = sikakari.getSikakariHb();

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "flashPointLinux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "flashPointWin";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "flashPointMac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "flashPointSonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("flashpoint.csv読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "shift-JIS";

        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        measuredFlashPointData = dlCsv.getCsvData();
    }


    public List<StructPhysicalData> changeMeasuredFlashPoint(
                                     List<StructPhysicalData> listPhysicalData){
        for(String[] line : measuredFlashPointData) {
            if (line[0].equals(sikakariHb)){
                if(!(line[1].equals(""))){
                    float measuredFlashPoint = Float.parseFloat(line[1]);
                    for (StructPhysicalData physical : listPhysicalData){
                        if (physical.item.equals("引火点")){
                            physical.value = measuredFlashPoint;
                            physical.applicableSolvent.clear();
                            physical.applicableSolvent.add(line[2]);
                            break;
                        }
                    }
                }
                break;
            }
        }
        return listPhysicalData;
    }
}
