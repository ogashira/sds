package components.calcComponents;

import java.util.ArrayList;
import java.util.List;

import csves.DownLoadCsv;
import csves.GetPath;


public class Ps {

    private List<String[]> psData;
    private String file;
    private String encode;


    public Ps(){
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = GetPath.getPath("ps090907");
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
