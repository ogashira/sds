package components.calcComponents;

import java.util.List;

import csves.DownLoadCsv;
import structures.StructPhysicalData;


public class MeasuredFlashPoint {

    private List<String[]> measuredFlashPointData;
    private String sikakariHb;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();


    public MeasuredFlashPoint(String hinban){

        String file;
        String encode;

        Sikakari sikakari = new Sikakari(hinban);
        sikakariHb = sikakari.getSikakariHb();


        if (OS_NAME.startsWith("linux")) {
            file = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/flashpoint.csv";
        } else if (OS_NAME.startsWith("windows")) {
            file = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/flashpoint.csv";
        } else if (OS_NAME.startsWith("mac")) {
            file = "/Users/ogashira/documents/MyProgram/sdsJava/masterData/flashpoint.csv";
        } else {
            file = "./flashpoint.csv";
        }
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
