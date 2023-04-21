package ghs.hazardToHealth.skinIrritation;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;

class SkinIrritation {

	private List<String[]> listSkinIrritation;
	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;


	SkinIrritation(List<String[]> listFilterdGmiccs, float nonListRatio){
		String filePath = GetPath.getPath("skinIrritation");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listSkinIrritation = dl.getCsvData();

		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;
	}


	List<String[]> getListSkinIrritation(){
		return listSkinIrritation;
	}

	Map<String, Float> getMapSkinIrritationRatio(){
		Map<String, Float> mapSkinIrritationRatio = new HashMap<>();
		//gmiccsの皮膚刺激性の列
		int kubunCol = Integer.parseInt(listSkinIrritation.get(1)[14])-1;
		//HashMapのキーがnullだったら、valueにratioを入力
		//キーが既に存在していたら、valueのratioに加算する。
		float ratio = 0;
		for(String[] line: listFilterdGmiccs) {
			//文字に含まれる数字を半角にする。
			String kubun = Normalizer.normalize(line[kubunCol], Normalizer.Form.NFKC);
			if(mapSkinIrritationRatio.get(line[kubunCol])==null) {
				mapSkinIrritationRatio.put(kubun, Float.parseFloat(
						                            line[line.length -1]));
			} else {
				ratio = mapSkinIrritationRatio.get(line[kubunCol]);
				mapSkinIrritationRatio.put(kubun, ratio +=
						          Float.parseFloat(line[line.length -1]));
			}
		}

		// TODO 後で消す
		System.out.println("listFilterdGmiccs>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		for (String[] line: listFilterdGmiccs) {
			System.out.print(line[3] + "," + line[38] + "," + line[129]);
			System.out.println();
		}

		return mapSkinIrritationRatio;
	}

	Map<String, List<String>> getMapSkinIrritationCas(){

		Map<String, List<String>> mapSkinIrritationCas = new HashMap<>();

		//gmiccsの皮膚刺激性の列
		int kubunCol = Integer.parseInt(listSkinIrritation.get(1)[14])-1;
		//HashMapのキーがnullだったら、valueにcasNoのListを入力
		//キーが既に存在していたら、valueのListにcasNoをaddする。
		for(String[] line: listFilterdGmiccs) {
			if(mapSkinIrritationCas.get(line[kubunCol])==null) {
				List<String> newCasNos = new ArrayList<>();
				newCasNos.add(line[2]);
				mapSkinIrritationCas.put(line[kubunCol], newCasNos);
			} else {
				List<String> casNos = mapSkinIrritationCas.get(line[kubunCol]);
				casNos.add(line[2]);
				mapSkinIrritationCas.put(line[kubunCol], casNos);
			}
		}

		return mapSkinIrritationCas;
	}

	Map<String, String> getMapSkinIrritation(){
		Map<String, String> mapSkinIrritation = new HashMap<>();

		int rowCnt;
		int colCase;
		//colCase=1:case1, colCase=2:case2, colCase=3:case3, colCase=4:case12,
		//colCase=5:case123 caseもintで表して、for文で回す。
		for(rowCnt = 1; rowCnt < listSkinIrritation.size(); rowCnt++) {
			for(colCase =1; colCase < )
			String comparisonOperator = listSkinIrritation.get(rowCnt)[4];
			String strAte = listSkinIrritation.get(rowCnt)[5];
			boolean judge = this.judgeRow(comparisonOperator, strAte, ateMix);
			if(judge) {
				break;
			}
		}

		mapSkinIrritation.put("kubun", listSkinIrritation.get(rowCnt)[0]);
		mapSkinIrritation.put("pictogram", listSkinIrritation.get(rowCnt)[1]);
		mapSkinIrritation.put("signalWord", listSkinIrritation.get(rowCnt)[2]);
		mapSkinIrritation.put("hazardInfo", listSkinIrritation.get(rowCnt)[3]);
		return mapSkinIrritation;
	}

	private Map<String, Float> getSkinCasesRatio(Map<String, Float> mapSkinIrritationRatio) {
		Map<String,Float> skinCasesRatio = new HashMap<>();

		skinCasesRatio.put("case1", mapSkinIrritationRatio.get("区分1"));

		return skinCasesRatio;
	}


	private boolean judgeRow(String comparisonOperator, String strAte,
			                                                 float ateMix) {
		/*
		 * 表の比較演算子、表のATE（文字列）、ATEMixを受け取って、
		 * 判定する。比較演算子が"-"の時はtrue
		 */
		if(comparisonOperator.equals("-")) {
			return true;
		}
		if(comparisonOperator.equals("<=")) {
			if(ateMix <= Float.parseFloat(strAte)) {
				return true;
			}
			return false;
		}
		if(comparisonOperator.equals("<")) {
			if(ateMix < Float.parseFloat(strAte)) {
				return true;
			}
			return false;
		}
		if(comparisonOperator.equals(">=")) {
			if(ateMix >= Float.parseFloat(strAte)) {
				return true;
			}
			return false;
		}
		if(comparisonOperator.equals(">")) {
			if(ateMix > Float.parseFloat(strAte)) {
				return true;
			}
			return false;
		}


		return false;

	}
}
