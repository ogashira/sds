package components.calcComponents;

import java.util.ArrayList;
import java.util.List;

import csves.DownLoadCsv;

public class Ps {

    private List<String[]> psData;
    private String file;
    private String encode;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();

    public Ps(){
        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/ps090907.csv";

        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/ps090907.csv";

        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/ps090907.csv";

        } else {
            file = "./ps090907.csv";
        }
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
