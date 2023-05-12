package excels;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import excels.formats.IFSdsFormat;
import ghs.HandOverGhs;
import structures.StructInputForm;
import structures.StructPhysicalData;
import structures.StructSolDb;

class ExcelWorkGhs {

	private IFSdsFormat sdsFormat;
	private HandOverGhs handOverGhsPhysical;
	private HandOverGhs handOverGhsHealth;
	private StructInputForm inputForm;
	private List<StructSolDb> resultDb;
	private List<StructSolDb> listStructSol;
	private List<StructPhysicalData> listPhysicalData;

	ExcelWorkGhs(StructInputForm inputForm,
			List<StructSolDb> listStructSol,
			List<StructSolDb> resultDb,
			List<StructPhysicalData> listPhysicalData,
			IFSdsFormat sdsFormat) {

		this.inputForm = inputForm;
		this.listStructSol = listStructSol;
		this.resultDb = resultDb;
		this.listPhysicalData = listPhysicalData;
		this.sdsFormat = sdsFormat;

		float flashPoint = 9999;
		float boilingPoint = 9999;
		float ignitionPoint = 9999;

		for (StructPhysicalData line : this.listPhysicalData) {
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
		if (this.inputForm.singleMixture.equals("Single") &&
				inputForm.hinban.contains("-MT-")) {
			handOverGhsPhysical = new HandOverGhs(this.resultDb, "physical");
		} else {
			handOverGhsPhysical = new HandOverGhs(flashPoint, boilingPoint, ignitionPoint);
		}

		handOverGhsHealth = new HandOverGhs(listStructSol, "health");

	}

	void insertGhs() {
		//物理化学的危険性を挿入する
		this.insertPhysicalHazards();

		//急性毒性を挿入する
		this.insertAcuteToxicity();

		this.insertSkinIrritation();

		this.insertEyeIrritation();

		this.insertLiquidSensitization();

		this.insertGasSensitization();

		this.insertSkinSensitization();

		this.insertMutagenicity();
		this.insertCarcinogenic();
		this.insertReproductiveToxicity();
		this.insertMilk();

		//sec3地域情報、sec15消防法を挿入する
		this.insertSyoubouhou();
	}

	private void insertPhysicalHazards() {

		Map<String, String> physicalHazardsMap;
		physicalHazardsMap = handOverGhsPhysical.getPhysicalHazardsMap();

		for (Map.Entry<String, String> entry : physicalHazardsMap.entrySet()) {
			sdsFormat.insertSection2(entry.getValue(), entry.getKey());
		}
	}

	private void insertAcuteToxicity() {

		//Section2

		Map<String, String> mapOral = handOverGhsHealth.getMapOral();
		Map<String, String> mapTransdermal = handOverGhsHealth.getMapTransdermal();
		Map<String, String> mapInhalationGas = handOverGhsHealth.getMapInhalationGas();
		Map<String, String> mapInhalationSteam = handOverGhsHealth.getMapInhalationSteam();
		Map<String, String> mapInhalationDust = handOverGhsHealth.getMapInhalationDust();

		sdsFormat.insertSection2(mapOral.get("kubun"), "急毒経口");
		sdsFormat.insertSection2(mapTransdermal.get("kubun"), "急毒経皮");
		sdsFormat.insertSection2(mapInhalationGas.get("kubun"), "急毒気体");
		sdsFormat.insertSection2(mapInhalationSteam.get("kubun"), "急毒蒸気");
		sdsFormat.insertSection2(mapInhalationDust.get("kubun"), "急毒粉塵");

		//Section11
		//関数kubunToIntの戻り値が0の場合は区分1～5以外なのでstrOralをそのまま使う。
		//1~5の場合は、ATEmixの値を追加する。
		String strOral = mapOral.get("kubun");
		if (kubunToInt(strOral) > 0) {
			strOral = strOral +
					" LD50 " +
					mapOral.get("ateMix") +
					"mg/kg(ATEmix, 経口)";
		}

		String strTransdermal = mapTransdermal.get("kubun");
		if (kubunToInt(strTransdermal) > 0) {
			strTransdermal = strTransdermal +
					" LD50 " +
					mapTransdermal.get("ateMix") +
					"mg/kg(ATEmix, 経皮)";
		}

		String strInhalationGas = mapInhalationGas.get("kubun");
		if (kubunToInt(strInhalationGas) > 0) {
			strInhalationGas = strInhalationGas +
					" LD50 " +
					mapInhalationGas.get("ateMix") +
					"mg/kg(ATEmix, 吸入:気体)";
		}

		String strInhalationSteam = mapInhalationSteam.get("kubun");
		if (kubunToInt(strInhalationSteam) > 0) {
			strInhalationSteam = strInhalationSteam +
					" LD50 " +
					mapInhalationSteam.get("ateMix") +
					"mg/L(ATEmix, 吸入:蒸気)";
		}

		String strInhalationDust = mapInhalationDust.get("kubun");
		if (kubunToInt(strInhalationDust) > 0) {
			strInhalationDust = strInhalationDust +
					" LD50 " +
					mapInhalationDust.get("ateMix") +
					"mg/kg(ATEmix, 吸入:粉塵,ミスト)";
		}

		sdsFormat.insertSection11(strOral, "s11急毒経口");
		sdsFormat.insertSection11(strTransdermal, "s11急毒経皮");
		sdsFormat.insertSection11(strInhalationGas, "s11急毒気体");
		sdsFormat.insertSection11(strInhalationSteam, "s11急毒蒸気");
		sdsFormat.insertSection11(strInhalationDust, "s11急毒粉塵");

	}

	private int kubunToInt(String str) {
		int intKubun = 0;
		//文字に含まれる数字を半角にする。
		String smallStr = Normalizer.normalize(str, Normalizer.Form.NFKC);
		//数字以外の文字を空文字にする
		smallStr = smallStr.replaceAll("[^0-9]", "");

		//空文字しかなかったら即リターン
		if (smallStr.equals("")) {
			return intKubun;
		}

		intKubun = Integer.parseInt(smallStr);

		return intKubun;
	}

	private void insertSkinIrritation() {

		// section2
		Map<String, String> mapSkinIrritation = handOverGhsHealth.getMapSkinIrritation();
		sdsFormat.insertSection2(mapSkinIrritation.get("kubun"), "皮膚刺激");

		// section11

		//物質名を、で繋げて一つの文字にする。
		List<String> skinCas = handOverGhsHealth.getSkinCas();
		String hinmeis = null;
		String hinmei = null;
		for (String cas : skinCas) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String strSkinIrritation = mapSkinIrritation.get("kubun");
		if (kubunToInt(strSkinIrritation) > 0) {
			strSkinIrritation = strSkinIrritation + hinmeis;
		}

		sdsFormat.insertSection11(strSkinIrritation, "s11皮膚刺激");
	}

	private void insertEyeIrritation() {

		// section2
		Map<String, String> mapEyeIrritation = handOverGhsHealth.getMapEyeIrritation();
		sdsFormat.insertSection2(mapEyeIrritation.get("kubun"), "眼刺激性");

		// section11

		//物質名を、で繋げて一つの文字にする。
		List<String> eyeCas = handOverGhsHealth.getEyeCas();
		String hinmeis = null;
		String hinmei = null;
		for (String cas : eyeCas) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String strEyeIrritation = mapEyeIrritation.get("kubun");
		if (kubunToInt(strEyeIrritation) > 0) {
			strEyeIrritation = strEyeIrritation + hinmeis;
		}

		sdsFormat.insertSection11(strEyeIrritation, "s11眼刺激性");
	}


	private void insertLiquidSensitization() {

		// section2
		Map<String, String> mapLiquidSensitization = handOverGhsHealth.
				                                    getMapLiquidSensitization();
		String valueKubun = mapLiquidSensitization.get("kubun");
		sdsFormat.insertSection2(valueKubun, "呼吸器感作固液体");

		// section11
		Map<String,List<String>> mapLiquidSensitizationCas =
				              handOverGhsHealth .getMapLiquidSensitizationCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapLiquidSensitizationCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapLiquidSensitizationCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";


		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11呼吸器感作固液体");
	}


	private void insertGasSensitization() {
		// section2
		Map<String, String> mapGasSensitization = handOverGhsHealth.
				                                    getMapGasSensitization();
		String valueKubun = mapGasSensitization.get("kubun");
		sdsFormat.insertSection2(valueKubun, "呼吸器感作気体");

		// section11
		Map<String,List<String>> mapGasSensitizationCas =
				              handOverGhsHealth .getMapGasSensitizationCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapGasSensitizationCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapGasSensitizationCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";


		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11呼吸器感作気体");

	}


	private void insertSkinSensitization() {
		// section2
		Map<String, String> mapSkinSensitization = handOverGhsHealth.
				                                    getMapSkinSensitization();
		String valueKubun = mapSkinSensitization.get("kubun");
		sdsFormat.insertSection2(valueKubun, "皮膚感作性");

		// section11
		Map<String,List<String>> mapSkinSensitizationCas =
				              handOverGhsHealth .getMapSkinSensitizationCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapSkinSensitizationCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapSkinSensitizationCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11皮膚感作性");
	}


	private void insertMutagenicity() {
		// section2
		Map<String, String> mapMutagenicity = handOverGhsHealth.
				                                    getMapMutagenicity();
		String valueKubun = mapMutagenicity.get("kubun");
		sdsFormat.insertSection2(valueKubun, "変異原性");

		// section11
		Map<String,List<String>> mapMutagenicityCas =
				              handOverGhsHealth .getMapMutagenicityCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapMutagenicityCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapMutagenicityCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11変異原性");
	}

	private void insertCarcinogenic() {
		// section2
		Map<String, String> mapCarcinogenic = handOverGhsHealth.
				                                    getMapCarcinogenic();
		String valueKubun = mapCarcinogenic.get("kubun");
		sdsFormat.insertSection2(valueKubun, "発がん性");

		// section11
		Map<String,List<String>> mapCarcinogenicCas =
				              handOverGhsHealth .getMapCarcinogenicCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapCarcinogenicCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapCarcinogenicCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11発がん性");
	}

	private void insertReproductiveToxicity() {
		// section2
		Map<String, String> mapReproductiveToxicity = handOverGhsHealth.
				                                   getMapReproductiveToxicity();
		String valueKubun = mapReproductiveToxicity.get("kubun");
		sdsFormat.insertSection2(valueKubun, "生殖毒性");

		// section11
		Map<String,List<String>> mapReproductiveToxicityCas =
				             handOverGhsHealth .getMapReproductiveToxicityCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapReproductiveToxicityCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapReproductiveToxicityCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11生殖毒性");
	}

	private void insertMilk() {

		final String KUBUN = "授乳に対するまたは授乳を介した影響に関する追加区分";

		// section2
		Map<String, String> mapMilk = handOverGhsHealth. getMapMilk();
		String valueKubun = mapMilk.get("kubun");
		sdsFormat.insertSection2(valueKubun, "生殖毒性授乳");

		// section11
		Map<String,List<String>> mapMilkCas =
				                   handOverGhsHealth .getMapMilkCas();
		//myKeysにキーを入れる。キーは一つしかないはず。
		List<String> myKeys = new ArrayList<>();
		for(String myKey : mapMilkCas.keySet()) {
			myKeys.add(myKey);
		}

		List<String> casNos = mapMilkCas.get(myKeys.get(0));

		//リストcasNosをString hinmeisにする。
		String hinmeis = null;
		String hinmei = null;
		for (String cas : casNos) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";

		//区分が１以上だったら、区分の後に品名を付ける。
		//ではなく、ここの区分は「授乳に対するまたは授乳を介した影響に関する追加区分」
		//くそ長いやつ
		String valueKubunHinmei = valueKubun;
		if (valueKubun.equals(KUBUN)) {
			valueKubunHinmei = valueKubunHinmei + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11生殖毒性授乳");
	}


	private String casToHinmei(String strCas) {

		String hinmei = null;
		for (StructSolDb line : listStructSol) {
			if (line.casNo.equals(strCas)) {
				return line.hinmei;
			}
		}
		return hinmei;
	}

	private void insertSyoubouhou() {
		String syoubouhou = handOverGhsPhysical.getSyoubouhou();
		String tiiki = "消防法" + "  " + syoubouhou;

		sdsFormat.insertSection15(syoubouhou, "syoubouhou");
		sdsFormat.insertSection3(tiiki, "tiikiInfo");

	}
}
