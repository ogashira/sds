package csves;

import java.util.List;

import components.calcComponents.SolventDb;
import structures.StructNite;





public class UpdateCsv {



    public static void updateSolventDb(List<StructNite> multiStructNite){
        
        final String OS_NAME = System.getProperty("os.name").toLowerCase();

        String filePath = "";

        if (OS_NAME.startsWith("linux")) {
            filePath = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("windows")) {
            filePath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";
        } else if (OS_NAME.startsWith("mac")) {
            filePath = "/Users/ogashira/documents/MyProgram/sds/masterData/溶剤DB.csv";
        } else { 
            filePath = "./溶剤DB.csv";
        }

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
