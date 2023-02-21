package ghs.physicalHazards;

import java.util.List;
import java.util.Map;

import structures.StructSolDb;

public class HandOver {
	/*
	 * 物理化学的危険性データの受け渡しを行う。
	 * physicalHazardsパッケージでは唯一のpublicｸﾗｽ
	 */
	private static String physicoKubun;
	private static String physicoPictogram;
	private static String physicoSignalWord;
	private static String physicoHazardInfo;
	private static String syoubouhou;




	//オーバーロード flashPoint, boilingPointが渡ってきたら引火性液体をインスタンス化する
	public static Map<String, String> getPhysicalHazardsMap(
			                            float flashPoint, float boilingPoint) {
		IFPhysicalHazards physicalHazards = new FlammableLiquid(
				                                       flashPoint, boilingPoint);

		return physicalHazards.getPhysicalHazardsMap();
	}

	//オーバーロード resultDbがわたってきたら可燃性固体をインスタンス化する
	public static Map<String, String> getPhysicalHazardsMap(List<StructSolDb> resultDb) {
		IFPhysicalHazards physicalHazards = new CombustibleSolid(resultDb);

		return physicalHazards.getPhysicalHazardsMap();
	}


	public static String getPhysicoKubun() {
		return physicoKubun;
	}




	public static String getPhysicoPictogram() {
		return physicoPictogram;
	}




	public static String getPhysicoSignalWord() {
		return physicoSignalWord;
	}




	public static String getPhysicoHazardInfo() {
		return physicoHazardInfo;
	}




	public static String getSyoubouhou() {
		return syoubouhou;
	}




}
