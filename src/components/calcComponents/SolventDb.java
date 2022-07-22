package components.calcComponents;

import java.util.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

import csves.DownLoadCsv;

public class SolventDb {

    private List<String[]> solventDbData;
    private List<String[]> solventDbAll;
    private String file;
    private String encode;
    private Map<String, Float> dupliBunkai;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();
    private final String PROPERTY_PATH_LINUX = "/mnt/c/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_WIN = "C:/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_MAC = "/Users/ogashira/Documents/"
                                   + "MyProgram/sds/masterData/sds.properties"; 
    private final String PROPERTY_PATH_SONOTA = "./sds.properties"; 



/*
List<String[]> solventDbDataは、原料分解して、重複を削除したMap<String,
Float> dupliBunkaiのｷｰで抽出した溶剤dbのﾃﾞｰﾀ。
*/


    public SolventDb(Map<String, Float> dupliBunkai) {
        
        this.dupliBunkai = dupliBunkai;
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "solDbLinux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "solDbWin";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "solDbMac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "solDbSonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("溶剤DB読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "UTF-8";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        //仕掛品原料の重複を除いた溶剤dBのﾃﾞｰﾀ
        solventDbData = dlCsv.getCsvData(this.dupliBunkai);

    }


    public SolventDb() {
        
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "solDbLinux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "solDbWin";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "solDbMac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "solDbSonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("溶剤DB読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "UTF-8";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        //仕掛品原料の重複を除いた溶剤dBのﾃﾞｰﾀ
        solventDbAll = dlCsv.getCsvData();
    }




    public List<String[]> getSolventDbData() {
        return solventDbData;
    }


    public List<String[]> getSolventDbAll() {
        return solventDbAll;
    }


    


}
