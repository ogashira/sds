package ghs.physicalHazards;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;
import tools.GetIndex;

class FlammableLiquid extends ABSPhysicalHazards{

	private List<String[]> flammableLiquid;
	private String file;
	private String encode;
	private int index;      //表の何行目かのindex
	private float flashPoint;
	private float boilingPoint;

	//private List<String[]> physiccalHazards;

	FlammableLiquid(float flashPoint, float boilingPoint) {
		//スーパークラスでphysiccalHazardsが作られる。
		super();
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = GetPath.getPath("flammableLiquid");
        encode = "shift-JIS";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        flammableLiquid = dlCsv.getCsvData();

        this.flashPoint = flashPoint;
        this.boilingPoint = boilingPoint;
		index = this.getIndex();

	}


	private int getIndex() {

		index = GetIndex.getFlammableLiquidIndex(flashPoint, boilingPoint);

		return index;
	}




	@Override
	public String getPhysicalKubun(int index) {

		return flammableLiquid.get(index)[0];
	}

	@Override
	public String getPhysicalPictogram(int index) {

		return flammableLiquid.get(index)[1];
	}

	@Override
	public String getPhysicalSignalWord(int index) {

		return flammableLiquid.get(index)[2];
	}

	@Override
	public String getPhysicalHazardInfo(int index) {

		return flammableLiquid.get(index)[3];
	}

	@Override
	public String getSyoubouhou() {
		// TODO 自動生成されたメソッド・スタブ
		return null;
	}

	@Override
	public Map<String, String> getPhysicalHazardsMap() {
		//物理化学的危険性の表physicalHazardsから、液体
		//(２列目)のデータのHashMapを作る
		Map<String, String> physicalHazardsMap = new HashMap<>();
		for(int i=1; i<physicalHazards.size(); i++) {
			physicalHazardsMap.put(physicalHazards.get(i)[0],
					                          physicalHazards.get(i)[1]);
			//line[0]は項目、line[1]は２列目だから、液体のデータ
			//１行目の項目は抜くのでi=1から

		}
		String physicalKubun = this.getPhysicalKubun(index);
		physicalHazardsMap.put("引火性液体", physicalKubun);



		return physicalHazardsMap;
	}

}
