package gui;

import java.util.List;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

import csves.DownLoadCsv;

class CheckGhsDb2 {


    private List<String[]> ghsDb2;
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




    CheckGhsDb2(){
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "ghsDb2Linux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "ghsDb2Win";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "ghsDb2Mac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "ghsDb2Sonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("ghs_db_2の読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "utf-8";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        ghsDb2 = dlCsv.getCsvData();
    }

    //全てのpsﾃﾞｰﾀ
    public List<String[]> getGhsDb2() {
        return ghsDb2;
    }


    String[] getExistData(String hinban) {
    	/*
    	 * SDS表示名、比重、塗料外観をinputFormに表示させる。
    	 * 国連ｸﾗｽ、国連番号などは、実際は使っていない。
    	 * これらは、引火点などから計算して求める。また、
    	 * 単体の場合はUserが入力する。
    	 */
    	String[] existData = new String[8];
        for (String[] line : ghsDb2) {
            if( line[0].equals(hinban)) {
            	existData[0] = line[0];  //品番
            	existData[1] = line[1];  //SDS表示名
            	existData[2] = line[6];  //比重
            	existData[3] = line[4];  //塗料外観
            	existData[4] = line[12]; //国連分類ｸﾗｽ3など
            	existData[5] = line[13];  //国連番号1263など
            	existData[6] = line[15];  //容器等級2,3など
            	existData[7] = line[14];  //国連輸送名（品名）
            	break;
            }
        }
        return existData;
    }

}
