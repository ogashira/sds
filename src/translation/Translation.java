package csves;

import java.util.*;

public class Translation {

    private List<String[]> translationData;
    private String file;
    private String encode;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();

    public Translation(){
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/ghs_db関連/和中訳db.csv";
        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/ghs_db関連/和中訳db.csv";
        } else if (OS_NAME.startsWith("mac")) {
            file = "~/documents/MyProgram/sdsJava/masterData/和中訳db.csv";
        } else { 
            file = "./和中訳db.csv";
        }

        encode = "UTF-8";
        DownLoadCsv dl_csv = new DownLoadCsv(file, encode);
        translationData = dl_csv.getCsvData();
    }

    public List<String[]> getTranslationData() {
        return translationData;
    }

}
