package ghs;

import java.util.List;
import java.util.Map;

import ghs.hazardToEnv.HandOverEnv;
import ghs.hazardToHealth.HandOverHealth;
import ghs.physicalHazards.HandOverPhysical;
import print.DataPrint;
import structures.StructSolDb;

public class HandOverGhs {

	private HandOverPhysical handOverPhysical;
	private HandOverHealth handOverHealth;
	private HandOverEnv handOverEnv;
	private Map<String, String> physicalHazardsMap;
	private Map<String, String> mapPhysical;

	//コンストラクタオーバーロード　flashPoint, boilingPoint, ignitionPoint
	//が渡ってきたら、それらを渡して、HandOverPhysicalをインスタンス
	//HandOverPhysicalでは引火性液体がインスタンス化される
	public HandOverGhs(float flashPoint, float boilingPoint,
			float ignitionPoint) {

		handOverPhysical = new HandOverPhysical(
				flashPoint, boilingPoint, ignitionPoint);

		//このコンストラクタでmapPhysicalを得る(引火性液体)
		mapPhysical = this.getMapPhysical();
	}

	//コンストラクタオーバーロード resultDb
	//が渡ってきたら、それらを渡して、HandOverPhysicalをインスタンス
	//HandOverPhysicalでは可燃性固体がインスタンス化される
	//handOverHealthがインスタンス化される時はlistStructSolが渡ってくる。
	//同じ型なのでそのまま使う。
	public HandOverGhs(List<StructSolDb> resultDb, String ghsItem) {
		//ghsItem(physical,health,env)によって、インスタンスを変える。

		if (ghsItem.equals("physical")) {
			handOverPhysical = new HandOverPhysical(resultDb); //resultDb
			//このコンストラクタでmapPhysicalを得る(可燃性固体)
			mapPhysical = this.getMapPhysical();
		}

		if (ghsItem.equals("health")) {
			handOverHealth = new HandOverHealth(resultDb); //listStructSol
		}

	}

	//オーバーロード
	public HandOverGhs(List<StructSolDb> listStructSol) {
		//HandOverHealthをインスタンス化してlistFilterdGmiccs,nonListRatioを
		//取得する
		HandOverHealth handOverHealth = new HandOverHealth(listStructSol);
		List<String[]> listFilterdGmiccs = handOverHealth.getListFilterdGmiccs();
		float nonListRatio = handOverHealth.getNonListRatio();
		handOverEnv = new HandOverEnv(listFilterdGmiccs, nonListRatio);

		DataPrint print = new DataPrint();
		print.printListString(listFilterdGmiccs);
	}


	//physixalHazards
	//key: 爆発物、可燃性ガス、エアゾール、酸化性ガス、.....など
	public Map<String, String> getPhysicalHazardsMap() {
		physicalHazardsMap = handOverPhysical.getPhysicalHazardsMap();
		return physicalHazardsMap;
	}

	public String getSyoubouhou() {
		return handOverPhysical.getSyoubouhou();
	}

	//key: ateMix, kubun, pictogram, signalWord, hazardInfo
	public Map<String, String> getMapPhysical() {
		mapPhysical = handOverPhysical.getMapPhysical();
		return mapPhysical;
	}

	//hazardToHealth.acuteToxicity
	public Map<String, String> getMapOral() {
		return handOverHealth.getMapOral();
	}

	public Map<String, String> getMapTransdermal() {
		return handOverHealth.getMapTransdermal();
	}

	public Map<String, String> getMapInhalationGas() {
		return handOverHealth.getMapInhalationGas();
	}

	public Map<String, String> getMapInhalationSteam() {
		return handOverHealth.getMapInhalationSteam();
	}

	public Map<String, String> getMapInhalationDust() {
		return handOverHealth.getMapInhalationDust();
	}

	public Map<String, String> getMapSkinIrritation() {
		return handOverHealth.getMapSkinIrritation();
	}

	public List<String> getSkinCas() {
		return handOverHealth.getSkinCas();
	}

	public Map<String, String> getMapEyeIrritation() {
		return handOverHealth.getMapEyeIrritation();
	}

	public List<String> getEyeCas() {
		return handOverHealth.getEyeCas();
	}


	public Map<String, List<String>> getMapLiquidSensitizationCas() {
		return handOverHealth.getMapLiquidSensitizationCas();
	}
	public Map<String, String> getMapLiquidSensitization() {
		return handOverHealth.getMapLiquidSensitization();
	}

	public Map<String, List<String>> getMapGasSensitizationCas() {
		return handOverHealth.getMapGasSensitizationCas();
	}
	public Map<String, String> getMapGasSensitization() {
		return handOverHealth.getMapGasSensitization();
	}
	public Map<String, List<String>> getMapSkinSensitizationCas() {
		return handOverHealth.getMapSkinSensitizationCas();
	}
	public Map<String, String> getMapSkinSensitization() {
		return handOverHealth.getMapSkinSensitization();
	}


	public Map<String, List<String>> getMapMutagenicityCas() {
		return handOverHealth.getMapMutagenicityCas();
	}
	public Map<String, String> getMapMutagenicity() {
		return handOverHealth.getMapMutagenicity();
	}
	public Map<String, List<String>> getMapCarcinogenicCas() {
		return handOverHealth.getMapCarcinogenicCas();
	}
	public Map<String, String> getMapCarcinogenic() {
		return handOverHealth.getMapCarcinogenic();
	}
	public Map<String, List<String>> getMapReproductiveToxicityCas() {
		return handOverHealth.getMapReproductiveToxicityCas();
	}
	public Map<String, String> getMapReproductiveToxicity() {
		return handOverHealth.getMapReproductiveToxicity();
	}
	public Map<String, List<String>> getMapMilkCas() {
		return handOverHealth.getMapMilkCas();
	}
	public Map<String, String> getMapMilk() {
		return handOverHealth.getMapMilk();
	}


	public Map<String, List<String[]>> getMapKubunOrganCasSingle() {
		return handOverHealth.getMapKubunOrganCasSingle();
	}
	public Map<String, String> getMapSingle1(){
		return handOverHealth.getMapSingle1();
	}
	public Map<String, String> getMapSingle2(){
		return handOverHealth.getMapSingle2();
	}
	public Map<String, String> getMapSingle3(){
		return handOverHealth.getMapSingle3();
	}

	public List<String> getListOrganSingle1(){
		return handOverHealth.getListOrganSingle1();
	}
	public List<String> getListOrganSingle2(){
		return handOverHealth.getListOrganSingle2();
	}
	public List<String> getListOrganSingle3(){
		return handOverHealth.getListOrganSingle3();
	}
	public List<String> getListCasSingle1(){
		return handOverHealth.getListCasSingle1();
	}
	public List<String> getListCasSingle2(){
		return handOverHealth.getListCasSingle2();
	}
	public List<String> getListCasSingle3(){
		return handOverHealth.getListCasSingle3();
	}



	public Map<String, String> getMapRepeat1(){
		return handOverHealth.getMapRepeat1();
	}
	public Map<String, String> getMapRepeat2(){
		return handOverHealth.getMapRepeat2();
	}

	public List<String> getListOrganRepeat1(){
		return handOverHealth.getListOrganRepeat1();
	}
	public List<String> getListOrganRepeat2(){
		return handOverHealth.getListOrganRepeat2();
	}
	public List<String> getListCasRepeat1(){
		return handOverHealth.getListCasRepeat1();
	}
	public List<String> getListCasRepeat2(){
		return handOverHealth.getListCasRepeat2();
	}


	public Map<String, String> getMapAspiration(){
		return handOverHealth.getMapAspiration();
	}


	public Map<String, String> getMapShort(){
		return handOverEnv.returnMapShort();
	}
	public List<String> getListShortCas(){
		return handOverEnv.getlistShortCas();
	}
	public Map<String, String> getMapLong(){
		return handOverEnv.returnMapLong();
	}
	public List<String> getListLongCas(){
		return handOverEnv.getListLongCas();
	}
	public Map<String, String> getMapOzone(){
		return handOverEnv.returnMapOzone();
	}
	public List<String> getListOzoneCas(){
		return handOverEnv.getListOzoneCas();
	}

	//pictogram>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	//ExcelWorkGhsから呼び出される
	public Map<String, List<String>> getMapFire(){
		//handOverGhsPhysicalのインスタンスを使って呼び出される
		return handOverPhysical.getMapFire();
	}
	public Map<String, List<String>> getMapDocro(){
		//handOverGhsHealthのインスタンスを使って呼び出される
		return handOverHealth.getMapDocro();
	}
	public Map<String, List<String>> getMapCorrosion(){
		//handOverGhsHealthのインスタンスを使って呼び出される
		return handOverHealth.getMapCorrosion();
	}
	public Map<String, List<String>> getMapHealth(){
		//handOverGhsHealthのインスタンスを使って呼び出される
		return handOverHealth.getMapHealth();
	}
	public Map<String, List<String>> getMapFish() {
		//handOverGhsEnvのインスタンスを使って呼び出される
		return handOverEnv.getMapFish();
	}
	//pictogram>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>

	//signalWord>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
	public List<String> getListSignalPhysical(){
		return handOverPhysical.getListSignalPhysical();
	}
	public List<String> getListSignalHealth(){
		return handOverHealth.getListSignalHealth();
	}
	public List<String> getListSignalEnv(){
		return handOverEnv.getListSignalEnv();
	}
	//signalWord>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>


}