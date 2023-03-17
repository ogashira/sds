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
	public HandOverGhs(List<StructSolDb> resultDb) {

		handOverPhysical = new HandOverPhysical(resultDb); //resultDb
		handOverHealth = new HandOverHealth(resultDb); //listStructSol
	}






	//physixalHazards
	public Map<String, String> getPhysicalHazardsMap() {
		physicalHazardsMap = handOverPhysical.getPhysicalHazardsMap();
		return physicalHazardsMap;
	}


	public String getSyoubouhou() {
		return handOverPhysical.getSyoubouhou();
	}


	public Map<String, String> getMapPhysical(){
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

}


