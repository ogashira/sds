package excels.formats;

import java.util.List;

import structures.StructTableForNotice;

public interface IFSdsFormat {


	//作成・改訂
	final int[] DATE = {1, 22, 0};
	//製品名
	final int[] HINMEI = {7, 9, 0};
	//作成者名
	final int[] TANTOU = {11, 9, 0};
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

    void insertHeader();

    void insertInfo(String str, String item);

	void insertTableOfComponent(List<StructTableForNotice> tableForNotice) ;
	void outputExcel();


	void insertSection3();

	void insertComponents();

	void insertSection8();

	void insertSection9();

	void insertSection11();

	void insertSection12();

	void insertSection13();

	void insertSection14();

	void insertSection15();
}