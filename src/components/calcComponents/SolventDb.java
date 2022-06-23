package components.calcComponents;

import java.util.*;
import csves.DownLoadCsv;

public class SolventDb {

    private List<String[]> solventDbData;
    private List<String[]> solventDbAll;
    private String file;
    private String encode;
    private Map<String, Float> dupliBunkai;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();

/*
List<String[]> solventDbDataは、原料分解して、重複を削除したMap<String,
Float> dupliBunkaiのｷｰで抽出した溶剤dbのﾃﾞｰﾀ。
*/


    public SolventDb(Map<String, Float> dupliBunkai) {
        
        this.dupliBunkai = dupliBunkai;
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/溶剤DB.csv";
        } else { 
            file = "./溶剤DB.csv";
        }
        encode = "UTF-8";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        //仕掛品原料の重複を除いた溶剤dBのﾃﾞｰﾀ
        solventDbData = dlCsv.getCsvData(this.dupliBunkai);
    }


    public SolventDb() {
        
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/溶剤DB.csv";
        } else { 
            file = "./溶剤DB.csv";
        }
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
