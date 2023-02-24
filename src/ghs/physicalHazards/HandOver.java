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
	private IFPhysicalHazards hazardsObj;
	//FlammableLiquidまたはCombustibleSolidのインスタンス


	//コンストラクタオーバーロード flashPoint, boilingPointが
	//渡ってきたら引火性液体をインスタンス化する
	public HandOver(float flashPoint, float boilingPoint) {

		hazardsObj = Factory.create(flashPoint, boilingPoint);
	}

	//コンストラクタオーバーロード resultDbがわたってきたら
	//可燃性固体をインスタンス化する
	public HandOver(List<StructSolDb> resultDb) {

		hazardsObj = Factory.create(resultDb);
	}


	public Map<String, String> getPhysicalHazardsMap(){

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

		return hazardsObj.getSyoubouhou();
	}




}
