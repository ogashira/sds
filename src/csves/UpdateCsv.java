package csves;

import java.util.List;

import components.calcComponents.SolventDb;
import structures.StructNite;


public class UpdateCsv {


    public static void updateSolventDb(List<StructNite> multiStructNite){


        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	//PathsｸﾗｽのstaticﾒｿｯﾄﾞgetPath()で取得する。
    	String filePath = GetPath.getPath("solDb");


        final String encode = "UTF-8";

        SolventDb solventDb = new SolventDb();
        List<String[]> solventDbAll = solventDb.getSolventDbAll();


        //niteのﾃﾞｰﾀは％表示なので、溶剤DBに記入するときは100で割る
        //記入するとき、","は"、"に変換。floatの","は""にする。
        for(StructNite niteLine : multiStructNite){
        	if(niteLine.isSuccess) {
				for(String[] solLine : solventDbAll){
					if(solLine[4].equals(niteLine.casNo)){

						if(!(niteLine.rangeOfNotification==9999)) {
							solLine[6] = Float.toString((
							niteLine.rangeOfNotification)/100).replace(",", "");
						}

						if(!(niteLine.prtrNo4.equals("null"))) {
							solLine[7] = niteLine.prtrNo4.replace(",", "、");
						}

						if(!(niteLine.niSsanEiPpm==9999)) {
							solLine[19] = Float.toString(niteLine.niSsanEiPpm).
									                           replace(",", "");
						}

						if(!(niteLine.aneihouNo.equals("null"))) {
							solLine[25] = niteLine.aneihouNo.replace(",", "、");
						}

						if(!(niteLine.kasinhouNo.equals("null"))) {
							solLine[28] = niteLine.kasinhouNo.replace(",", "、");
						}

						if(!(niteLine.kasinhouType.equals("null"))) {
							solLine[29] = niteLine.kasinhouType.replace(",", "、");
						}

						if(!(niteLine.prtrNo5.equals("null"))) {
							solLine[30] = niteLine.prtrNo5.replace(",", "、");
						}

						if(!(niteLine.prtrBunrui4.equals("null"))) {
							solLine[31] = niteLine.prtrBunrui4.replace(",", "、");
						}

						if(!(niteLine.prtrBunrui5.equals("null"))) {
							solLine[32] = niteLine.prtrBunrui5.replace(",", "、");
						}

						if(!(niteLine.tokkasokuKubun.equals("null"))) {
							solLine[33] = niteLine.tokkasokuKubun.replace(",", "、");
						}

						if(!(niteLine.tokkasokuNo.equals("null"))) {
							solLine[34] = niteLine.tokkasokuNo.replace(",", "、");
						}

						if(!(niteLine.tokkasokuTargetRange==9999)) {
							solLine[35] = Float.toString((
							niteLine.tokkasokuTargetRange)/100).replace(",", "");
						}

						if(!(niteLine.kanriNoudo.equals("null"))) {
							solLine[36] = niteLine.kanriNoudo.replace(",", "、");
						}

						if(!(niteLine.rangeOfDisplay==9999)) {
							solLine[37] = Float.toString((
									  niteLine.rangeOfDisplay)/100).replace(",", "");
						}

						if(!(niteLine.yuukisokuKubun.equals("null"))) {
							solLine[38] = niteLine.yuukisokuKubun.replace(",", "、");
						}

						if(!(niteLine.yuukisokuNo.equals("null"))) {
							solLine[39] = niteLine.yuukisokuNo.replace(",", "、");
						}

						if(!(niteLine.dokugekiBunrui.equals("null"))) {
							solLine[40] = niteLine.dokugekiBunrui.replace(",", "、");
						}

						if(!(niteLine.dokugekiNo.equals("null"))) {
							solLine[41] = niteLine.dokugekiNo.replace(",", "、");
						}

						if(!(niteLine.unNo.equals("null"))) {
							solLine[42] = niteLine.unNo.replace(",", "、");
						}

						if(!(niteLine.unClass.equals("null"))) {
							solLine[43] = niteLine.unClass.replace(",", "、");
						}

						if(!(niteLine.unName.equals("null"))) {
							solLine[44] = niteLine.unName.replace(",", "、");
						}

						if(!(niteLine.hsCode.equals("null"))) {
							solLine[45] = niteLine.hsCode.replace(",", "、");
						}

						solLine[46] = niteLine.update;
					}
				}
        	}
        }

        CreateCsv createCsv = new CreateCsv();
        createCsv.toCsv(solventDbAll, filePath, encode);

    }

}
