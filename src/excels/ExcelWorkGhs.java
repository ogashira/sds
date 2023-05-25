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
	private HandOverGhs handOverGhsEnv;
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

		handOverGhsHealth = new HandOverGhs(listStructSol, "health"); //overLoad
		handOverGhsEnv = new HandOverGhs(listStructSol); //overLoad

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
		this.insertSingle();
		this.insertRepeat();
		this.insertAspiration();
		this.insertShort();
		this.insertLong();
		this.insertOzone();

		this.insertPict();
		this.insertSignal();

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
		if (this.kubunToInt(strOral) > 0) {
			strOral = strOral +
					" LD50 " +
					mapOral.get("ateMix") +
					"mg/kg(ATEmix, 経口)";
		}

		String strTransdermal = mapTransdermal.get("kubun");
		if (this.kubunToInt(strTransdermal) > 0) {
			strTransdermal = strTransdermal +
					" LD50 " +
					mapTransdermal.get("ateMix") +
					"mg/kg(ATEmix, 経皮)";
		}

		String strInhalationGas = mapInhalationGas.get("kubun");
		if (this.kubunToInt(strInhalationGas) > 0) {
			strInhalationGas = strInhalationGas +
					" LD50 " +
					mapInhalationGas.get("ateMix") +
					"mg/kg(ATEmix, 吸入:気体)";
		}

		String strInhalationSteam = mapInhalationSteam.get("kubun");
		if (this.kubunToInt(strInhalationSteam) > 0) {
			strInhalationSteam = strInhalationSteam +
					" LD50 " +
					mapInhalationSteam.get("ateMix") +
					"mg/L(ATEmix, 吸入:蒸気)";
		}

		String strInhalationDust = mapInhalationDust.get("kubun");
		if (this.kubunToInt(strInhalationDust) > 0) {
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
		String hinmeis = this.getHinmeis(skinCas);

		//区分が１以上だったら、区分の後に品名を付ける。
		String strSkinIrritation = mapSkinIrritation.get("kubun");
		if (this.kubunToInt(strSkinIrritation) > 0) {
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
		String hinmeis = this.getHinmeis(eyeCas);

		//区分が１以上だったら、区分の後に品名を付ける。
		String strEyeIrritation = mapEyeIrritation.get("kubun");
		if (this.kubunToInt(strEyeIrritation) > 0) {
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei +"  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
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
		String hinmeis = this.getHinmeis(casNos);

		//区分が１以上だったら、区分の後に品名を付ける。
		//ではなく、ここの区分は「授乳に対するまたは授乳を介した影響に関する追加区分」
		//くそ長いやつ
		String valueKubunHinmei = valueKubun;
		if (valueKubun.equals(KUBUN)) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
		}

		sdsFormat.insertSection11(valueKubunHinmei, "s11生殖毒性授乳");
	}

	private void insertSingle() {
		List<String> listOrganSingle1 = handOverGhsHealth.getListOrganSingle1();
		List<String> listOrganSingle2 = handOverGhsHealth.getListOrganSingle2();
		List<String> listOrganSingle3 = handOverGhsHealth.getListOrganSingle3();
		List<String> listCasSingle1 = handOverGhsHealth.getListCasSingle1();
		List<String> listCasSingle2 = handOverGhsHealth.getListCasSingle2();
		List<String> listCasSingle3 = handOverGhsHealth.getListCasSingle3();
		Map<String, String> mapSingle1 = handOverGhsHealth.getMapSingle1();
		Map<String, String> mapSingle2 = handOverGhsHealth.getMapSingle2();
		Map<String, String> mapSingle3 = handOverGhsHealth.getMapSingle3();

		// section2 区分1>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		String valueKubun;
		if(listOrganSingle1.size()>0) {
			valueKubun = mapSingle1.get("hazardInfo") + "(";
			for(int i=0; i<listOrganSingle1.size() -1; i++) {
				valueKubun = valueKubun + listOrganSingle1.get(i) + "、";
			}
			valueKubun = valueKubun
						  + listOrganSingle1.get(listOrganSingle1.size()-1) + ")";
		} else {
			valueKubun = mapSingle1.get("hazardInfo");
		}

		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle1.get("kubun")) > 0){
			valueKubun = "区分1" + "  " + valueKubun;
		}else {
			valueKubun = "区分1" + "  " + mapSingle1.get("kubun");
		}

		sdsFormat.insertSection2(valueKubun, "単回ばく露1");

		//section11 区分1
		valueKubun = this.getHinmeis(listCasSingle1);

		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle1.get("kubun")) > 0){
			valueKubun = "区分1" + "  " + valueKubun;
		}else {
			valueKubun = "区分1" + "  " + mapSingle1.get("kubun");
		}
		sdsFormat.insertSection11(valueKubun, "s11単回ばく露1");

		// section2 区分2>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		if(listOrganSingle2.size()>0) {
			valueKubun = mapSingle2.get("hazardInfo") + "(";
			for(int i=0; i<listOrganSingle2.size() -1; i++) {
				valueKubun = valueKubun + listOrganSingle2.get(i) + "、";
			}
			valueKubun = valueKubun
						  + listOrganSingle2.get(listOrganSingle2.size()-1) + ")";
		} else {
			valueKubun = mapSingle2.get("hazardInfo");
		}
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle2.get("kubun")) > 0){
			valueKubun = "区分2" + "  " + valueKubun;
		}else {
			valueKubun = "区分2" + "  " + mapSingle2.get("kubun");
		}
		sdsFormat.insertSection2(valueKubun, "単回ばく露2");

		//section11 区分2
		valueKubun = this.getHinmeis(listCasSingle2);
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle2.get("kubun")) > 0){
			valueKubun = "区分2" + "  " + valueKubun;
		}else {
			valueKubun = "区分2" + "  " + mapSingle2.get("kubun");
		}
		sdsFormat.insertSection11(valueKubun, "s11単回ばく露2");


		// section2 区分3>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		valueKubun = mapSingle3.get("hazardInfo") + "(";
		for(int i=0; i<listOrganSingle3.size() -1; i++) {
			valueKubun = valueKubun + listOrganSingle3.get(i) + "、";
		}
		valueKubun = valueKubun
				      + listOrganSingle3.get(listOrganSingle3.size()-1) + ")";
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle3.get("kubun")) > 0){
			valueKubun = "区分3" + "  " + valueKubun;
		}else {
			valueKubun = "区分3" + "  " + mapSingle3.get("kubun");
		}
		sdsFormat.insertSection2(valueKubun, "単回ばく露3");

		//section11 区分3
		valueKubun = this.getHinmeis(listCasSingle3);
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapSingle3.get("kubun")) > 0){
			valueKubun = "区分3" + "  " + valueKubun;
		}else {
			valueKubun = "区分3" + "  " + mapSingle3.get("kubun");
		}

		sdsFormat.insertSection11(valueKubun, "s11単回ばく露3");
	}


	private void insertRepeat() {

		List<String> listOrganRepeat1 = handOverGhsHealth.getListOrganRepeat1();
		List<String> listOrganRepeat2 = handOverGhsHealth.getListOrganRepeat2();
		List<String> listCasRepeat1 = handOverGhsHealth.getListCasRepeat1();
		List<String> listCasRepeat2 = handOverGhsHealth.getListCasRepeat2();
		Map<String, String> mapRepeat1 = handOverGhsHealth.getMapRepeat1();
		Map<String, String> mapRepeat2 = handOverGhsHealth.getMapRepeat2();

		// section2 区分1>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		String valueKubun;
		if(listOrganRepeat1.size()>0) {
			valueKubun = mapRepeat1.get("hazardInfo") + "(";
			for(int i=0; i<listOrganRepeat1.size() -1; i++) {
				valueKubun = valueKubun + listOrganRepeat1.get(i) + "、";
			}
			valueKubun = valueKubun
						  + listOrganRepeat1.get(listOrganRepeat1.size()-1) + ")";
		} else {
			valueKubun = mapRepeat1.get("hazardInfo");
		}

		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapRepeat1.get("kubun")) > 0){
			valueKubun = "区分1" + "  " + valueKubun;
		}else {
			valueKubun = "区分1" + "  " + mapRepeat1.get("kubun");
		}

		sdsFormat.insertSection2(valueKubun, "反復ばく露1");

		//section11 区分1
		valueKubun = this.getHinmeis(listCasRepeat1);

		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapRepeat1.get("kubun")) > 0){
			valueKubun = "区分1" + "  " + valueKubun;
		}else {
			valueKubun = "区分1" + "  " + mapRepeat1.get("kubun");
		}
		sdsFormat.insertSection11(valueKubun, "s11反復ばく露1");


		// section2 区分2>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		if(listOrganRepeat2.size()>0) {
			valueKubun = mapRepeat2.get("hazardInfo") + "(";
			for(int i=0; i<listOrganRepeat2.size() -1; i++) {
				valueKubun = valueKubun + listOrganRepeat2.get(i) + "、";
			}
			valueKubun = valueKubun
						  + listOrganRepeat2.get(listOrganRepeat2.size()-1) + ")";
		} else {
			valueKubun = mapRepeat2.get("hazardInfo");
		}
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapRepeat2.get("kubun")) > 0){
			valueKubun = "区分2" + "  " + valueKubun;
		}else {
			valueKubun = "区分2" + "  " + mapRepeat2.get("kubun");
		}
		sdsFormat.insertSection2(valueKubun, "反復ばく露2");

		//section11 区分2
		valueKubun = this.getHinmeis(listCasRepeat2);
		//区分1~3なら、臓器を追加する。それ以外は、分類できないまたは区分に該当しないを追記
		if(this.kubunToInt(mapRepeat2.get("kubun")) > 0){
			valueKubun = "区分2" + "  " + valueKubun;
		}else {
			valueKubun = "区分2" + "  " + mapRepeat2.get("kubun");
		}
		sdsFormat.insertSection11(valueKubun, "s11反復ばく露2");
	}

	private void insertAspiration() {
		Map<String, String> mapAspiration = handOverGhsHealth.getMapAspiration();
		// section2
		String valueKubun = mapAspiration.get("kubun");

		sdsFormat.insertSection2(valueKubun, "誤えん有害性");

		// section11
		sdsFormat.insertSection11(valueKubun, "s11誤えん有害性");
	}

	private void insertShort() {
		Map<String, String> mapShort = handOverGhsEnv.getMapShort();
		// section2
		String valueKubun = mapShort.get("kubun");
		sdsFormat.insertSection2(valueKubun, "水生環境急性");
		System.out.println(valueKubun);

		//section12
		List<String> listShortCas = handOverGhsEnv.getListShortCas();
		String hinmeis = "";
		if (listShortCas != null) {
			hinmeis = this.getHinmeis(listShortCas);
		}

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
		}

		sdsFormat.insertSection12(valueKubunHinmei, "s12水生環境急性");
	}

	private void insertLong() {
		Map<String, String> mapLong = handOverGhsEnv.getMapLong();
		// section2
		String valueKubun = mapLong.get("kubun");
		sdsFormat.insertSection2(valueKubun, "水生環境慢性");

		//section12
		List<String> listLongCas = handOverGhsEnv.getListLongCas();
		String hinmeis = "";
		if (listLongCas != null) {
			hinmeis = this.getHinmeis(listLongCas);
		}

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
		}

		sdsFormat.insertSection12(valueKubunHinmei, "s12水生環境慢性");
	}

	private void insertOzone() {
		Map<String, String> mapOzone = handOverGhsEnv.getMapOzone();
		//section2
		String valueKubun = mapOzone.get("kubun");
		sdsFormat.insertSection2(valueKubun, "オゾン層有害性");

		//section12
		List<String> listOzoneCas = handOverGhsEnv.getListOzoneCas();
		String hinmeis = "";
		if (listOzoneCas != null) {
			hinmeis = this.getHinmeis(listOzoneCas);
		}

		//区分が１以上だったら、区分の後に品名を付ける。
		String valueKubunHinmei = valueKubun;
		if (this.kubunToInt(valueKubun) > 0) {
			valueKubunHinmei = valueKubunHinmei + "  " + hinmeis;
		}

		sdsFormat.insertSection12(valueKubunHinmei, "s12オゾン層有害性");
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

	private String getHinmeis(List<String> listCas) {
		String hinmeis = null;
		String hinmei = null;
		for (String cas : listCas) {
			hinmei = this.casToHinmei(cas);
			if (hinmeis == null) {
				hinmeis = " (" + hinmei;
			} else {
				hinmeis = hinmeis + "、" + hinmei;
			}
		}
		hinmeis = hinmeis + ")";
		return hinmeis;
	}

	private void insertPict() {

		//同じ、handOverGhsのメソッドを呼び出すが、それぞれインスタンスが違う
		Map<String,List<String>> mapFire = handOverGhsPhysical.getMapFire();
		Map<String,List<String>> mapDocro = handOverGhsHealth.getMapDocro();
		Map<String,List<String>> mapCorrosion = handOverGhsHealth.getMapCorrosion();
		Map<String,List<String>> mapHealth = handOverGhsHealth.getMapHealth();
		Map<String,List<String>> mapFish = handOverGhsEnv.getMapFish();

		List<List<String>> lists = new ArrayList<>();
		lists.add(mapFire.get("fire"));
		lists.add(mapDocro.get("docro"));
		lists.add(mapCorrosion.get("corrosion"));
		lists.add(mapHealth.get("health"));
		lists.add(mapFish.get("fish"));


		List<String> listPict = new ArrayList<>();
		//ﾄﾞｸﾛがあれば、全ての分野のexclamationは不要
		//キーdocroのバリューListに"docro"があるか？
		if(mapDocro.get("docro").contains("docro")) {
			for(List<String> list : lists) {
				for(String pict : list) {
					if(  !pict.equals("-")           &&
					     !pict.equals("exclamation") &&
					     !listPict.contains(pict)
                       ) {
						listPict.add(pict);
					}
				}
			}
		}else{
			for(List<String> list : lists) {
				for(String pict : list) {
					if(!pict.equals("-") && !listPict.contains(pict)) {
						listPict.add(pict);
					}
				}
			}
		}

		for(String pict : listPict) {
			System.out.println(pict);
		}

		sdsFormat.insertPictogram(listPict);
	}

	private void insertSignal() {
		String signalWord = "";
		List<String> listSignalPhysical = handOverGhsPhysical.getListSignalPhysical();
		List<String> listSignalHealth = handOverGhsHealth.getListSignalHealth();
		List<String> listSignalEnv = handOverGhsEnv.getListSignalEnv();
		List<String> signals = new ArrayList<>();

		for(String signal:listSignalPhysical) {
			signals.add(signal);
		}
		for(String signal:listSignalHealth) {
			signals.add(signal);
		}
		for(String signal:listSignalEnv) {
			signals.add(signal);
		}

		if(signals.contains("危険")) {
			signalWord = "危険";
		}else {
			if(signals.contains("警告")) {
				signalWord = "警告";
			}
		}

		sdsFormat.insertSection2(signalWord, "SIGNAL_WORD");

	}
}
