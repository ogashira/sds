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
	private float ignitionPoint;

	//private List<String[]> physiccalHazards;

	FlammableLiquid(float flashPoint, float boilingPoint,
			                                       float ignitionPoint) {
		//スーパークラスでphysiccalHazardsが作られる。
		super();
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = GetPath.getPath("flammableLiquid");
        encode = "shift-JIS";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        flammableLiquid = dlCsv.getCsvData();

        this.flashPoint = flashPoint;
        this.boilingPoint = boilingPoint;
        this.ignitionPoint = ignitionPoint;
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

		if(flashPoint <= -20 && boilingPoint <= 40) {
			return "危険物第４類  特殊引火物  危険等級Ⅰ";
		}
		if(flashPoint < 100 && ignitionPoint <= 100) {
			return "危険物第４類  特殊引火物  危険等級Ⅰ";
		}
		if(flashPoint < 21) {
			return "危険物第４類  第１石油類  危険等級Ⅱ";
		}
		if(flashPoint < 70) {
			return "危険物第４類  第２石油類  危険等級Ⅲ";
		}
		if(flashPoint < 200) {
			return "危険物第４類  第３石油類  危険等級Ⅲ";
		}
		if(flashPoint < 250) {
			return "危険物第４類  第４石油類  危険等級Ⅲ";
		}

		return "危険物第４類  動植物油類  危険等級Ⅲ";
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
