package csves;

import java.util.List;

import components.calcComponents.SolventDb;
import structures.StructNite;





public class UpdateCsv {



    public static void updateSolventDb(List<StructNite> multiStructNite){

        final String filePath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/溶剤DB.csv";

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
                    solLine[37] = Float.toString((niteLine.rangeOfDisplay)/100);
                }
            }
        }

        CreateCsv createCsv = new CreateCsv();
        createCsv.toCsv(solventDbAll, filePath, encode);

    }

}
