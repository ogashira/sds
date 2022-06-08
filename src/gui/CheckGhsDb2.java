package gui;

import java.util.List;

import csves.DownLoadCsv;

public class CheckGhsDb2 {


    private List<String[]> ghsDb2;
    private String file;
    private String encode;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();

    public CheckGhsDb2(){
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/ghs_db関連/ghs_db_2.csv";

        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/ghs_db関連/ghs_db_2.csv";

        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/ghs_db_2.csv";

        } else {
            file = "./ghs_db_2.csv";
        }
        encode = "utf-8";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        ghsDb2 = dlCsv.getCsvData();
    }

    //全てのpsﾃﾞｰﾀ
    public List<String[]> getGhsDb2() {
        return ghsDb2;
    }


    public String[] getExistData(String hinban) {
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
