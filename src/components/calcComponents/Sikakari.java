package components.calcComponents;

import java.util.List;

import csves.DownLoadCsv;

public class Sikakari {

    private List<String[]> sikakariData;
    private String file;
    private String encode;
    private String hinban;
    private String sikakariHb;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();

    public Sikakari(String hinban){
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/仕掛品表.csv";
        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/仕掛品表.csv";
        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/仕掛品表.csv";
        } else {
            file = "./仕掛品表.csv";
        }
        encode = "shift-JIS";
        this.hinban = hinban;
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        sikakariData = dlCsv.getCsvData();
    }

    public List<String[]> getSikakariData() {
        return sikakariData;
    }

    public String getSikakariHb() {
        Boolean isMatch = false;
        for (String[] line : sikakariData) {
            if (line[0].equals(this.hinban)){
                sikakariHb = line[1];
                isMatch = true;
                break;
            }
        }
        if (isMatch == false) {
            sikakariHb = "noData";
        }
        return sikakariHb;
    }

}
