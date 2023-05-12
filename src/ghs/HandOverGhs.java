package ghs;

import java.util.List;
import java.util.Map;

import ghs.hazardToHealth.HandOverHealth;
import ghs.physicalHazards.HandOverPhysical;
import structures.StructSolDb;

public class HandOverGhs {

	private HandOverPhysical handOverPhysical;
	private HandOverHealth handOverHealth;
	private Map<String, String> physicalHazardsMap;
	private Map<String, String> mapPhysical;

	//コンストラクタオーバーロード　flashPoint, boilingPoint, ignitionPoint
	//が渡ってきたら、それらを渡して、HandOverPhysicalをインスタンス
	//HandOverPhysicalでは引火性液体がインスタンス化される
	public HandOverGhs(float flashPoint, float boilingPoint,
			float ignitionPoint) {

		handOverPhysical = new HandOverPhysical(
				flashPoint, boilingPoint, ignitionPoint);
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
		}

		if (ghsItem.equals("health")) {
			handOverHealth = new HandOverHealth(resultDb); //listStructSol
		}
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
}
