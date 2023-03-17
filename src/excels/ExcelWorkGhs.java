package excels;

import java.text.Normalizer;
import java.util.List;
import java.util.Map;

import excels.formats.IFSdsFormat;
import ghs.HandOverGhs;
import structures.StructInputForm;
import structures.StructPhysicalData;
import structures.StructSolDb;

class ExcelWorkGhs {

	private IFSdsFormat sdsFormat;
	private HandOverGhs handOverGhs;
	private StructInputForm inputForm;
	private List<StructSolDb> resultDb;
	private List<StructSolDb> listStructSol;
	private List<StructPhysicalData> listPhysicalData;




	ExcelWorkGhs(StructInputForm inputForm,
			       List<StructSolDb> listStructSol,
                   List<StructSolDb> resultDb,
                   List<StructPhysicalData> listPhysicalData,
                   IFSdsFormat sdsFormat                        ){

		this.inputForm = inputForm;
		this.listStructSol = listStructSol;
		this.resultDb = resultDb;
		this.listPhysicalData = listPhysicalData;
		this.sdsFormat = sdsFormat;

		float flashPoint = 9999;
		float boilingPoint = 9999;
		float ignitionPoint = 9999;

		for(StructPhysicalData line : this.listPhysicalData) {
			if (line.item.equals("引火点")) {
				flashPoint = line.value;
			}
			if (line.item.equals("沸点")) {
				boilingPoint = line.value;
			}
			if (line.item.equals("発火点")) {
				ignitionPoint = line.value;
			}
		}

		/*
		 * Single, -MT- ならば、resultDbを与えて、固体をインスタンス化する
		 * そうでなければ、flashPoint, boilingPoint を与えて液体を
		 * インスタンス化する。
		 */
		if(this.inputForm.singleMixture.equals("Single") &&
				                            inputForm.hinban.contains("-MT-")) {
			handOverGhs = new HandOverGhs(this.resultDb);
		}else {
			handOverGhs = new HandOverGhs(flashPoint, boilingPoint, ignitionPoint);
		}
	}

	void insertGhs() {
		//物理化学的危険性を挿入する
		this.insertPhysicalHazards();

        //急性毒性を挿入する
        this.insertAcuteToxicity();

        //sec3地域情報、sec15消防法を挿入する
        this.insertSyoubouhou();
	}


	private void insertPhysicalHazards() {

		Map<String, String> physicalHazardsMap;
		physicalHazardsMap = handOverGhs.getPhysicalHazardsMap();

		for(Map.Entry<String, String> entry : physicalHazardsMap.entrySet()) {
			sdsFormat.insertSection2(entry.getValue(), entry.getKey());
		}
	}


	private void insertAcuteToxicity() {

		//Section2
		Map<String,String> mapOral =            new HandOverGhs(
				                                   listStructSol).getMapOral();
		Map<String,String> mapTransdermal =     new HandOverGhs(
				                            listStructSol).getMapTransdermal();
		Map<String,String> mapInhalationGas =   new HandOverGhs(
				                          listStructSol).getMapInhalationGas();
		Map<String,String> mapInhalationSteam = new HandOverGhs(
				                        listStructSol).getMapInhalationSteam();
		Map<String,String> mapInhalationDust =  new HandOverGhs(
				                         listStructSol).getMapInhalationDust();

		sdsFormat.insertSection2(mapOral.get("kubun"),             "急毒経口");
		sdsFormat.insertSection2(mapTransdermal.get("kubun"),      "急毒経皮");
		sdsFormat.insertSection2(mapInhalationGas.get("kubun"),    "急毒気体");
		sdsFormat.insertSection2(mapInhalationSteam.get("kubun"),  "急毒蒸気");
		sdsFormat.insertSection2(mapInhalationDust.get("kubun"),   "急毒粉塵");

		//Section11
		//関数kubunToIntの戻り値が0の場合は区分1～5以外なのでstrOralをそのまま使う。
		//1~5の場合は、ATEmixの値を追加する。
		String strOral = mapOral.get("kubun");
		if(kubunToInt(strOral) > 0) {
			strOral =                       strOral +
					                       " LD50 " +
					          mapOral.get("ateMix") +
					           "mg/kg(ATEmix, 経口)";
		}

		String strTransdermal = mapTransdermal.get("kubun");
		if(kubunToInt(strTransdermal) > 0) {
			strTransdermal =         strTransdermal +
					                       " LD50 " +
					   mapTransdermal.get("ateMix") +
					           "mg/kg(ATEmix, 経皮)";
		}

		String strInhalationGas = mapInhalationGas.get("kubun");
		if(kubunToInt(strInhalationGas) > 0) {
			strInhalationGas =     strInhalationGas +
					                       " LD50 " +
				     mapInhalationGas.get("ateMix") +
					      "mg/kg(ATEmix, 吸入:気体)";
		}

		String strInhalationSteam = mapInhalationSteam.get("kubun");
		if(kubunToInt(strInhalationSteam) > 0) {
			strInhalationSteam = strInhalationSteam +
					                       " LD50 " +
		           mapInhalationSteam.get("ateMix") +
		                  "mg/kg(ATEmix, 吸入:蒸気)";
		}

		String strInhalationDust = mapInhalationDust.get("kubun");
		if(kubunToInt(strInhalationDust) > 0) {
			strInhalationDust =   strInhalationDust +
					                       " LD50 " +
	   	            mapInhalationDust.get("ateMix") +
				   "mg/kg(ATEmix, 吸入:粉塵,ミスト)";
		}

		sdsFormat.insertSection11(strOral,             "s11急毒経口");
		sdsFormat.insertSection11(strTransdermal,      "s11急毒経皮");
		sdsFormat.insertSection11(strInhalationGas,    "s11急毒気体");
		sdsFormat.insertSection11(strInhalationSteam,  "s11急毒蒸気");
		sdsFormat.insertSection11(strInhalationDust,   "s11急毒粉塵");


	}
	private int kubunToInt(String str) {
			int intKubun = 0;
			//文字に含まれる数字を半角にする。
			String smallStr = Normalizer.normalize(str, Normalizer.Form.NFKC);
			//数字以外の文字を空文字にする
			smallStr = smallStr.replaceAll("[^0-9]", "");

			//空文字しかなかったら即リターン
			if(smallStr.equals("")) {
				return intKubun;
			}

			intKubun = Integer.parseInt(smallStr);


			return intKubun;
		}

	private void insertSyoubouhou() {
		String syoubouhou = handOverGhs.getSyoubouhou();
		String tiiki = "消防法" + "  " + syoubouhou;

		sdsFormat.insertSection15(syoubouhou, "syoubouhou");
		sdsFormat.insertSection3(tiiki, "tiikiInfo");


	}
}
