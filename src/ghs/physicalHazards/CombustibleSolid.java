package ghs.physicalHazards;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;
import structures.StructSolDb;
import tools.GetIndex;

class CombustibleSolid extends ABSPhysicalHazards{

	private List<String[]> combustibleSolid;
	private String file;
	private String encode;
	private int index;   //表の何行目か
	private List<StructSolDb> resultDb;


	CombustibleSolid(List<StructSolDb> resultDb) {
		//スーパークラスでphysicalHazardsが作られる。
		super();
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = GetPath.getPath("combustibleSolid");
        encode = "shift-JIS";
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        combustibleSolid = dlCsv.getCsvData();
        this.resultDb = resultDb;
        index = this.getIndex();


        //System.out.println(combustibleSolid.get(1)[5]);
	}


	private int getIndex(){
		//indexが0なら中止する
		index = GetIndex.getCombustibleSolidIndex(combustibleSolid, resultDb);
		try {
			if(index == 0) {
				throw new Exception("引火性固体のindex検索でエラーです");
			}
		}catch(Exception e){
			System.out.println("indexが0のため中止です。");
			System.exit(0);
		}
		return index;
	}


	@Override
	public String getPhysicalKubun(int index) {

		return combustibleSolid.get(index)[1];
	}

	@Override
	public String getPhysicalPictogram(int index) {

		return combustibleSolid.get(index)[2];
	}

	@Override
	public String getPhysicalSignalWord(int index) {

		return combustibleSolid.get(index)[3];
	}

	@Override
	public String getPhysicalHazardInfo(int index) {

		return combustibleSolid.get(index)[4];
	}

	@Override
	public String getSyoubouhou() {

		return combustibleSolid.get(index)[5];
	}

	@Override
	public Map<String, String> getPhysicalHazardsMap() {
		//物理化学的危険性の表physicalHazardsから、固体
		//(3列目)のデータのHashMapを作る
		Map<String, String> physicalHazardsMap = new HashMap<>();
		for(int i=1; i<physicalHazards.size(); i++) {
			physicalHazardsMap.put(physicalHazards.get(i)[0],
					                          physicalHazards.get(i)[2]);
			//line[0]は項目、line[2]は3列目だから、固体のデータ
			//１行目の項目は抜くのでi=1から

		}
		String physicalKubun = this.getPhysicalKubun(index);
		physicalHazardsMap.put("可燃性固体", physicalKubun);

		return physicalHazardsMap;
	}
}
