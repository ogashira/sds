package excels.formats;

abstract class ABSJapFormat implements IFSdsFormat {

	//Section1
	//作成・改訂
	final int[] DATE = {1, 22, 0};
	//製品名
	final int[] HINMEI = {7, 9, 0};
	//作成者名
	final int[] TANTOU = {11, 9, 0};
	//推奨用途
	final int[] YOUTO = {15, 9, 0};

	//Section2
	//爆発物
	final int[] 爆発物 = {21, 13, 0};
	//可燃性ガス
	final int[] 可燃性ガス = {22, 13, 0};
	//エアゾール
	final int[] エアゾール = {23, 13, 0};
	//酸化性ガス
	final int[] 酸化性ガス = {24, 13, 0};
	//高圧ガス
	final int[] 高圧ガス = {25, 13, 0};
	//引火性液体
	final int[] 引火性液体 = {26, 13, 0};
	//可燃性固体
	final int[] 可燃性固体 = {27, 13, 0};
	//自己反応性化学品
	final int[] 自己反応性化学品 = {28, 13, 0};
	//自然発火性液体
	final int[] 自然発火性液体 = {29, 13, 0};
	//自然発火性固体
	final int[] 自然発火性固体 = {30, 13, 0};
	//自己発熱性化学品
	final int[] 自己発熱性化学品 = {31, 13, 0};
	//水反応可燃性化学品
	final int[] 水反応可燃性化学品 = {32, 13, 0};
	//酸化性液体
	final int[] 酸化性液体 = {33, 13, 0};
	//酸化性固体
	final int[] 酸化性固体 = {34, 13, 0};
	//有機過酸化物
	final int[] 有機過酸化物 = {35, 13, 0};
	//金属腐食性化学品
	final int[] 金属腐食性化学品 = {36, 13, 0};
	//純性化爆発物
	final int[] 純性化爆発物 = {37, 13, 0};

	//絵表示
	final int[] PICTOGRAM = {63, 6, 0};

	//注意喚起語
	final int[] SIGNAL_WORD = {67, 6, 0};
	//危険有害性情報
	final int[] HAZARDS_INFO = {68, 6, 0};

	protected InsertJapFormat insertJapFormat;

    /*
	public ABSJapFormat(){
		insertJapFormat = new InsertJapFormat();
        System.out.println("super construter");

	}
    */


	@Override
	public void insertHeader() {
		insertJapFormat.insertHeader();
	}


	@Override
	public void insertSection1(String str, String item) {

		// str : 実際に挿入する文字列
		// item : "tokkasoku1", "hinmei" など
		//tiikiInfo, syoubouhouはここでは挿入しない。GHS関連データ
		//挿入の時に行う。
		int[] insertCell = null;
		switch(item) {
		case "date"           :insertCell = DATE            ;break;
		case "hinmei"         :insertCell = HINMEI          ;break;
		case "tantou"         :insertCell = TANTOU          ;break;
		case "youto"          :insertCell = YOUTO           ;break;
		}
		insertJapFormat.insertInfo(str, item, insertCell);
	}

	@Override
	public void insertSection2(String str, String item) {
		int[] insertCell = null;
		switch(item) {
		case "爆発物"             :insertCell = 爆発物             ;break;
		case "可燃性ガス"         :insertCell = 可燃性ガス         ;break;
		case "エアゾール"         :insertCell = エアゾール         ;break;
		case "酸化性ガス"         :insertCell = 酸化性ガス         ;break;
		case "高圧ガス"           :insertCell = 高圧ガス           ;break;
		case "引火性液体"         :insertCell = 引火性液体         ;break;
		case "可燃性固体"         :insertCell = 可燃性固体         ;break;
		case "自己反応性化学品"   :insertCell = 自己反応性化学品   ;break;
		case "自然発火性液体"     :insertCell = 自然発火性液体     ;break;
		case "自然発火性固体"     :insertCell = 自然発火性固体     ;break;
		case "自己発熱性化学品"   :insertCell = 自己発熱性化学品   ;break;
		case "水反応可燃性化学品" :insertCell = 水反応可燃性化学品 ;break;
		case "酸化性液体"         :insertCell = 酸化性液体         ;break;
		case "酸化性固体"         :insertCell = 酸化性固体         ;break;
		case "有機過酸化物"       :insertCell = 有機過酸化物       ;break;
		case "金属腐食性化学品"   :insertCell = 金属腐食性化学品   ;break;
		case "純性化爆発物"       :insertCell = 純性化爆発物       ;break;
		}
		insertJapFormat.insertInfo(str, item, insertCell);
	}

	@Override
	public void insertPictogram() {

	}

	@Override
	public void insertHazardsInfo() {

	}


    /*
	abstract public void insertSection3();

	abstract public void insertTableOfComponent(List<StructTableForNotice> tableForNotice);

	abstract public void insertSection8();

	abstract public void insertSection9();

	abstract public void insertSection11();

	abstract public void insertSection12();

	abstract public void insertSection14();

	abstract public void insertSection15();
    */
}
