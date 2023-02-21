package excels.formats;

abstract class ABSSdsFormat implements IFSdsFormat {
	//列も行もexcelのとおり1ｽﾀｰﾄ。実際に使うときは-1
	//{行, 列, MAX文字数}


	//作成・改訂
	protected final int[] DATE = {1, 22, 0};
	//製品名
	protected final int[] HINMEI = {7, 9, 0};
	//作成者名
	protected final int[] TANTOU = {11, 9, 0};
	/*
	//爆発物
	protected final int[] TANTOU = {11, 9, 0};
	//可燃性ガス
	protected final int[] TANTOU = {11, 9, 0};
	//エアゾール
	protected final int[] TANTOU = {11, 9, 0};
	//酸化性ガス
	protected final int[] TANTOU = {11, 9, 0};
	//高圧ガス
	protected final int[] TANTOU = {11, 9, 0};
	//引火性液体
	protected final int[] TANTOU = {11, 9, 0};
	//可燃性固体
	protected final int[] TANTOU = {11, 9, 0};
	//自己反応性化学品
	protected final int[] TANTOU = {11, 9, 0};
	//自然発火性液体
	protected final int[] TANTOU = {11, 9, 0};
	//自然発火性固体
	protected final int[] TANTOU = {11, 9, 0};
	//自己発熱性化学品
	protected final int[] TANTOU = {11, 9, 0};
	//水反応可燃性化学品
	protected final int[] TANTOU = {11, 9, 0};
	//酸化性液体
	protected final int[] TANTOU = {11, 9, 0};
	//酸化性固体
	protected final int[] TANTOU = {11, 9, 0};
	//有機過酸化物名
	protected final int[] TANTOU = {11, 9, 0};
	//金属腐食性化学品
	protected final int[] TANTOU = {11, 9, 0};
	//純性化爆発物
	protected final int[] TANTOU = {11, 9, 0};
	*/
}
