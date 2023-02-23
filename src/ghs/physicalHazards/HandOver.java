package ghs.physicalHazards;

import java.util.List;
import java.util.Map;

import structures.StructSolDb;

public class HandOver {
	/*
	 * 物理化学的危険性データの受け渡しを行う。
	 * physicalHazardsパッケージでは唯一のpublicｸﾗｽ
	 */
	private String physicalKubun;
	private String physicalPictogram;
	private String physicalSignalWord;
	private String physicalHazardInfo;
	private String syoubouhou;


	//オーバーロード flashPoint, boilingPointが渡ってきたら引火性液体をインスタンス化する
	public Map<String, String> getPhysicalHazardsMap(float flashPoint,
			                                             float boilingPoint){

		IFPhysicalHazards hazardsObj = Factory.create(flashPoint, boilingPoint);

		return hazardsObj.getPhysicalHazardsMap();
	}


	//オーバーロード resultDbがわたってきたら可燃性固体をインスタンス化する
	public Map<String, String> getPhysicalHazardsMap(
			                                      List<StructSolDb> resultDb) {

		IFPhysicalHazards hazardsObj = Factory.create(resultDb);

		return hazardsObj.getPhysicalHazardsMap();
	}


	public String getPhysicalKubun() {
		return physicalKubun;
	}




	public String getPhysicalPictogram() {
		return physicalPictogram;
	}




	public String getPhysicalSignalWord() {
		return physicalSignalWord;
	}




	public String getPhysicalHazardInfo() {
		return physicalHazardInfo;
	}




	public String getSyoubouhou() {
		return syoubouhou;
	}




}
