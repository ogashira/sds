package csves;

import java.util.List;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

import components.calcComponents.SolventDb;
import structures.StructNite;





public class UpdateCsv {


    final String OS_NAME = System.getProperty("os.name").toLowerCase();
    private final String PROPERTY_PATH_LINUX = "/mnt/c/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_WIN = "C:/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_MAC = "/Users/ogashira/Documents/"
                                   + "MyProgram/sds/masterData/sds.properties"; 
    private final String PROPERTY_PATH_SONOTA = "./sds.properties"; 



    public static void updateSolventDb(List<StructNite> multiStructNite){
        

        String filePath = "";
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
    		System.out.println("UpdateCsvの溶剤DB読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	filePath = pr.getProperty(property);


        final String encode = "UTF-8";

        SolventDb solventDb = new SolventDb();
        List<String[]> solventDbAll = solventDb.getSolventDbAll();


        //niteのﾃﾞｰﾀは％表示なので、溶剤DBに記入するときは100で割る
        for(StructNite niteLine : multiStructNite){
            for(String[] solLine : solventDbAll){
                if(solLine[4].equals(niteLine.casNo)){
                    solLine[6] = Float.toString((niteLine.rangeOfNotification)/100);
                    solLine[7] = niteLine.prtrNo4;
                    solLine[19] = Float.toString(niteLine.niSsanEiPpm);
                    solLine[25] = niteLine.aneihouNo;
                    solLine[28] = niteLine.kasinhouNo;
                    solLine[29] = niteLine.kasinhouType;
                    solLine[30] = niteLine.prtrNo5;
                    solLine[31] = niteLine.prtrBunrui4;
                    solLine[32] = niteLine.prtrBunrui5;
                    solLine[33] = niteLine.tokkasokuKubun;
                    solLine[34] = niteLine.tokkasokuNo;
                    solLine[35] = Float.toString((niteLine.tokkasokuTargetRange)/100);
                    solLine[36] = niteLine.kanriNoudo;
                    solLine[37] = Float.toString((niteLine.rangeOfDisplay)/100);
                    solLine[38] = niteLine.yuukisokuKubun;
                    solLine[39] = niteLine.yuukisokuNo;
                    solLine[40] = niteLine.dokugekiBunrui;
                    solLine[41] = niteLine.dokugekiNo;
                    solLine[42] = niteLine.unNo;
                    solLine[43] = niteLine.unClass;
                    solLine[44] = niteLine.unName;
                    solLine[45] = niteLine.hsCode;
                    solLine[46] = niteLine.update;
                }
            }
        }

        CreateCsv createCsv = new CreateCsv();
        createCsv.toCsv(solventDbAll, filePath, encode);

    }

}
