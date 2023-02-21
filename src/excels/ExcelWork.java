package excels;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;
import excels.formats.BpoJap;
import excels.formats.IFSdsFormat;
import excels.formats.IppanJap;
import excels.formats.MetalJap;
import excels.formats.YuseiJap;
import ghs.physicalHazards.HandOver;
import structures.StructInputForm;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;
import structures.StructUnInfo;

public class ExcelWork {

	private StructInputForm inputForm;
	private List<StructSolDb> resultDb;
	private IFSdsFormat sdsFormat;

	public ExcelWork(StructInputForm inputForm, List<StructSolDb> resultDb) {
		this.inputForm = inputForm;
		this.resultDb = resultDb;
	}


	public void instanceExcel() {
        //excelのsdsFormatをｲﾝｽﾀﾝｽ化する
		sdsFormat = null;
        //try {
        	switch (inputForm.paintType) {
        	case "Ippan":
				sdsFormat = new IppanJap(inputForm);
				break;
        	case "Yusei":
				sdsFormat = new YuseiJap(inputForm);
				break;
        	case "Metal":
				sdsFormat = new MetalJap(inputForm);
				break;
        	case "Bpo":
				sdsFormat = new BpoJap(inputForm);
				break;
        	}
        //}catch(FileNotFoundException e) {
        //	System.out.println("Formatﾌｧｲﾙがみつかりません");
        //}catch(IOException e) {
        //	System.out.println("Formatﾌｧｲﾙにｱｸｾｽできません");
        //}
	}


	public void insertHeader() {
		sdsFormat.insertHeader();
	}

	public void insertDate() {
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat dtf = new SimpleDateFormat("yyyy年MM月dd日");
		String date = dtf.format(cal.getTime());
		sdsFormat.insertInfo(date, "date");
	}

	public void insertHinmei() {
		sdsFormat.insertInfo(inputForm.displayName, "hinmei");
	}

	public void insertTantou() {
		sdsFormat.insertInfo(inputForm.tantou, "tantou");
	}

	public void insertYouto() {

	}

	public void insertIsSingle() {
		String isSingle = "";
		if(inputForm.singleMixture.equals("Single")) {
			isSingle = "化学物質";
		}else {
			isSingle = "混合物";
		}
		sdsFormat.insertInfo(isSingle, "isSingle");
	}

	public void insertHinmei2() {
		sdsFormat.insertInfo(inputForm.displayName, "hinmei2");
	}

	public void insertKanriNoudo() {
		String kanriNoudo = "";
		float smaller = 9999;
		for(StructSolDb line : resultDb) {
			smaller = Math.min(smaller, line.acgih);
			smaller = Math.min(smaller, line.niSsanEi);
		}
		if(smaller==9999) {
			kanriNoudo = "ﾃﾞｰﾀなし";
		}else {
			kanriNoudo = smaller + "ppm";
		}
		sdsFormat.insertInfo(kanriNoudo, "kanriNoudo");
	}

	public void insertAcgih() {
		String acgih = "";
		String acgihYouso = "";
		float smaller = 9999;
		//最小値を求める
		for(StructSolDb line : resultDb) {
			smaller = Math.min(smaller, line.acgih);
		}
		//最小値の成分名を求める
		for(StructSolDb line : resultDb) {
			if(smaller == line.acgih) {
				if(acgihYouso.equals("")) {
					acgihYouso = line.sdsDisplayName;
				}else {
					acgihYouso = acgihYouso + ", " + line.sdsDisplayName;
				}
			}

		}

		if(smaller==9999) {
			acgih = "ﾃﾞｰﾀなし";
			acgihYouso = "";
		}else {
			acgih = smaller + "ppm";
			acgihYouso = "(" + acgihYouso + "により類推)";
		}
		sdsFormat.insertInfo(acgih, "acgih");
		sdsFormat.insertInfo(acgihYouso, "acgihYouso");
	}


	public void insertNiSsanEi() {
		String niSsanEi = "";
		String niSsanEiYouso = "";
		float smaller = 9999;
		//最小値を求める
		for(StructSolDb line : resultDb) {
			smaller = Math.min(smaller, line.niSsanEi);
		}
		//最小値の成分名を求める
		for(StructSolDb line : resultDb) {
			if(smaller == line.niSsanEi) {
				if(niSsanEiYouso.equals("")) {
					niSsanEiYouso = line.sdsDisplayName;
				}else {
					niSsanEiYouso = niSsanEiYouso + ", " + line.sdsDisplayName;
				}
			}

		}

		if(smaller==9999) {
			niSsanEi = "ﾃﾞｰﾀなし";
			niSsanEiYouso = "";
		}else {
			niSsanEi = smaller + "ppm";
			niSsanEiYouso = "(" + niSsanEiYouso + "により類推)";
		}
		sdsFormat.insertInfo(niSsanEi, "niSsanEi");
		sdsFormat.insertInfo(niSsanEiYouso, "niSsanEiYouso");

	}

	public void insertCondition() {
		/*
		 * 物理的状態と色を求めて、insertInfoに送る
		 * 塗料外観の文字列中に"液体"が含まれていれば、状態は液体で、色は
		 * 塗料外観から"液体"を抜いた文字列。
		 * 品番の文字列中に"-MT-"が含まれていれば、状態は"固体(ﾍﾟｰｽﾄ状)"で、
		 * 色は"銀色"
		 */
		String condition = "";
		String color = "";
		String paintAppe = inputForm.paintAppe;
		if(paintAppe.contains("液体")) {
			condition = "液体";
			color = paintAppe.replace("液体", "");
		}else if(inputForm.hinban.contains("-MT-")) {
			condition = "固体(ﾍﾟｰｽﾄ状)";
			color = "銀色";
		}

		sdsFormat.insertInfo(condition, "condition");
		sdsFormat.insertInfo(color, "color");
	}




	public void insertPhysicalData(List<StructPhysicalData> listPhysicalData) {
		String boilPoint = "";
		String expLowerLimit = "";
		String expUpperLimit = "";
		String flashPoint = "";
		String ignitionPoint = "";
		String vaporPressure = "";

		for(StructPhysicalData line : listPhysicalData) {
			if(line.item.equals("沸点")) {
				if(line.value == 9999) {
					boilPoint = "ﾃﾞｰﾀなし";
				}else {
					boilPoint = line.value + "℃";
				}
			}else if(line.item.equals("爆発限界上限値")) {
				if(line.value == -9999) {
					expUpperLimit = "ﾃﾞｰﾀなし";
				}else {
					expUpperLimit = line.value + "%";
				}
			}else if(line.item.equals("爆発限界下限値")) {
				if(line.value == 9999) {
					expLowerLimit = "ﾃﾞｰﾀなし";
				}else {
					expLowerLimit = line.value + "%";
				}
			}else if(line.item.equals("引火点")) {
				if(line.value == 9999) {
					flashPoint = "ﾃﾞｰﾀなし";
				}else {
					flashPoint = line.value + "℃";
				}
			}else if(line.item.equals("発火点")) {
				if(line.value == 9999) {
					ignitionPoint = "ﾃﾞｰﾀなし";
				}else {
					ignitionPoint = line.value + "℃";
				}
			}else if(line.item.equals("蒸気圧")) {
				if(line.value == 9999) {
					vaporPressure = "ﾃﾞｰﾀなし";
				}else {
					vaporPressure = line.value + "kPa(20℃)";
				}
			}
		}
		sdsFormat.insertInfo(boilPoint, "boilPoint");
		sdsFormat.insertInfo(expLowerLimit, "lowerLimit");
		sdsFormat.insertInfo(expUpperLimit, "upperLimit");
		sdsFormat.insertInfo(flashPoint, "flashPoint");
		sdsFormat.insertInfo(ignitionPoint, "ignitionPoint");
		sdsFormat.insertInfo(vaporPressure, "vaporPressure");
	}



	public void insertSG() {
		String SG = inputForm.SG;
		sdsFormat.insertInfo(SG, "SG");
	}


	public void insertUnInfo(StructUnInfo unInfo,
			                List<StructPhysicalData> listPhysicalData) {
		float flashPoint = 9999;
		if(inputForm.singleMixture == "Single") {
			unInfo.unNo = inputForm.ghsNo;
			unInfo.unName = inputForm.ghsName;
			unInfo.unClass = inputForm.ghsBunrui;
			unInfo.unYouki = inputForm.ghsYouki;
		}else {
			unInfo.unNo = "1263";
			unInfo.unName = "ﾍﾟｲﾝﾄ";
			unInfo.unClass = "ｸﾗｽ3";
			for(StructPhysicalData line : listPhysicalData) {
				if(line.item == "引火点") {
					flashPoint = line.value;
					break;
				}
			}
			if(flashPoint < 23) {
				unInfo.unYouki = "2";
			}else if (flashPoint >= 23 & flashPoint <= 60.5) {
				unInfo.unYouki = "3";
			}else {
				unInfo.unYouki = "非危険物";
			}
		}
		sdsFormat.insertInfo(unInfo.unNo, "unNo");
		sdsFormat.insertInfo(unInfo.unName, "unName");
		sdsFormat.insertInfo(unInfo.unClass, "unClass");
		sdsFormat.insertInfo(unInfo.unYouki, "unYouki");

	}

	public void insertGanGensei(List<StructSolDb> listStructSol) {
		/*
		 * がん原生物質.csvを取り込んで、そこに記載されているcasNoが
		 * listStructSolに存在したら、物質名をinsertInfo(str, item)に
		 * 渡す。閾値はsds通知義務と同じ。TMBZに関しては、123, 124, 135
		 * それぞれのcasNoと全てを合計したTMBZ(25551-13-7)も調べる。
		 */
		//がん原生データのダウンロード
		String filePath = GetPath.getPath("ganGensei");
		DownLoadCsv dlCsv = new DownLoadCsv(filePath, "SHIFT-JIS");
		List<String[]> listGanGensei = dlCsv.getCsvData();


		//TMBZとしての合計と、25551-13-7のrouanMinを求めておく
		float sumTMBZ = 0;
		float sumTMBZrouanMin = 0;
		for(StructSolDb line : listStructSol) {
			if(line.casNo == "526-73-8"   ||
				line.casNo == "95-63-6"    ||
				line.casNo == "108-67-8"   ||
				line.casNo == "25551-13-7"    ) {
				sumTMBZ += line.ratio;
				if(line.casNo == "25551-13-7") {
					sumTMBZrouanMin = line.rouanMin;
				}
			}
		}


		//listStructSolのcasが25551-13-7ではない場合は、そのcasNoががん原生に
		//あるか調べて、含有量がrouanMin以上だったら、String ganGenseiに追記する。
		String ganGensei = "該当なし";
		for(StructSolDb line : listStructSol) {
			if(!(line.casNo.equals("25551-13-7"))) {
				for(String[] ganLine : listGanGensei) {
					if(line.casNo.equals(ganLine[0]) && (line.ratio * 100) >= line.rouanMin) {
						if(ganGensei.equals("該当なし")) {
							ganGensei = line.sdsDisplayName;
						} else {
							ganGensei = ganGensei + ", " + line.sdsDisplayName;
						}
					}
				}
			}
		}
		//sumTMBZがsumTMBZrouanMinよりも大きかったら25551-13-7ががん原生に
		//あるか調べて、あったら、ﾄﾘﾒﾁﾙﾍﾞﾝｾﾞﾝを追記する。
		if(sumTMBZ >= sumTMBZrouanMin) {
			for(String[] ganLine : listGanGensei) {
				if (ganLine[0].equals("25551-13-7")) {
					if(ganGensei.equals("該当なし")) {
						ganGensei = "ﾄﾘﾒﾁﾙﾍﾞﾝｾﾞﾝ" ;
						break;
					} else {
						ganGensei = ganGensei + ", " + "ﾄﾘﾒﾁﾙﾍﾞﾝｾﾞﾝ";
						break;
					}
				}
			}
		}

		//strとitemをexcelFormatに渡す
		sdsFormat.insertInfo(ganGensei, "ganGensei");
	}



	public void insertTokkasoku() {
		//tableForNoticeから、特化則の第一類、第二類、第三類に挿入する文字を
		//作って、excelFormatに渡す。

		String tokkasoku1 = "該当なし";
		String tokkasoku2 = "該当なし";
		String tokkasoku3 = "該当なし";

		for (StructSolDb line : resultDb) {

			if(line.tokkasokuKubun.equals("第一類物質") &&
					       (line.ratio * 100)  > line.tokkasokuTargetRange) {
				if(tokkasoku1.equals("該当なし")) {
					tokkasoku1 = line.sdsDisplayName;
				}else {
					tokkasoku1 = tokkasoku1 + ", " + line.sdsDisplayName;
				}
			}else if(line.tokkasokuKubun.equals("第二類物質") &&
					       (line.ratio * 100)  > line.tokkasokuTargetRange) {
				if(tokkasoku2.equals("該当なし")) {
					tokkasoku2 = line.sdsDisplayName;
				}else {
					tokkasoku2 = tokkasoku2 + ", " + line.sdsDisplayName;
				}
			}else if(line.tokkasokuKubun.equals("第三類物質") &&
					       (line.ratio * 100)  > line.tokkasokuTargetRange) {
				if(tokkasoku3.equals("該当なし")) {
					tokkasoku3 = line.sdsDisplayName;
				}else {
					tokkasoku3 = tokkasoku3 + ", " + line.sdsDisplayName;
				}
			}
		}

		//それぞれの文字列をexcelFormatに渡す
		sdsFormat.insertInfo(tokkasoku1, "tokkasoku1");
		sdsFormat.insertInfo(tokkasoku2, "tokkasoku2");
		sdsFormat.insertInfo(tokkasoku3, "tokkasoku3");
	}


	public void insertYuukisoku() {

        //有機則第一種が５％以上含有している場合は第一種、第二種が５％以上
        //含有している場合は第二種、第三種が５％以上含有している場合は
        //第三種とする

		float total1 = 0;
		float total2 = 0;
		float total3 = 0;

		String yuukisokuKubun = "該当なし";

		for(StructSolDb line : resultDb) {
			if(line.yuukisokuKubun.equals("第一種有機溶剤等")) {
				total1 += line.ratio;
			}else if(line.yuukisokuKubun.equals("第二種有機溶剤等")) {
				total2 += line.ratio;
			}else if(line.yuukisokuKubun.equals("第三種有機溶剤等")) {
				total3 += line.ratio;
			}
		}

		if(total1 >= 0.05) {
			yuukisokuKubun = "第一種有機溶剤等";
		}else if(total2 >= 0.05) {
			yuukisokuKubun = "第二種有機溶剤等";
		}else if(total3 >= 0.05) {
			yuukisokuKubun = "第三種有機溶剤等";
		}

		sdsFormat.insertInfo(yuukisokuKubun, "yuukisoku");
	}


	public void insertLabelDisplay(List<StructTableForLabel> tableForLabel) {

        //名称を表示する物質 tableForLabelのStructTableForLabel.isDisplay
        //がtrueのものを挿入する。

		String labelDisplay = "該当なし";

		for(StructTableForLabel line : tableForLabel) {
			if(line.isDisplay) {
				if(labelDisplay.equals("該当なし")) {
					labelDisplay = line.component;
				}else {
					labelDisplay = labelDisplay + ", " + line.component;
				}
			}
		}
		sdsFormat.insertInfo(labelDisplay, "labelDisplay");
	}


	public void insertSdsNotification() {

		//ratioが、StructSolDb rouanMin以上の物質を挿入する

		String sdsNotification = "該当なし";

		for(StructSolDb line : resultDb) {
			if((line.ratio * 100) >= line.rouanMin) {
				if (sdsNotification.equals("該当なし")) {
					sdsNotification = line.sdsDisplayName;
				} else {
					sdsNotification = sdsNotification + ", " + line.sdsDisplayName;
				}
			}
		}
		sdsFormat.insertInfo(sdsNotification, "sdsNotification");

	}


	public void insertPrtr() {

		String prtr1 = "該当なし";
		String prtr2 = "該当なし";
		String prtrToku1 = "該当なし";
		for(StructSolDb line : resultDb) {
			if(line.prtrBunrui4.equals("第一種") &&
				                            (line.ratio * 100) > 1.0) {
				if(prtr1.equals("該当なし")) {
					prtr1 = line.sdsDisplayName;
				}else {
					prtr1 = prtr1 + ", " + line.sdsDisplayName;
				}
			}else if(line.prtrBunrui4.equals("第二種") &&
				                            (line.ratio * 100) > 1.0) {
				if(prtr2.equals("該当なし")) {
					prtr2 = line.sdsDisplayName;
				}else {
					prtr2 = prtr2 + ", " + line.sdsDisplayName;
				}
			}else if(line.prtrBunrui4.equals("特定第一種") &&
				                             (line.ratio * 100) > 1.0) {
				if(prtrToku1.equals("該当なし")) {
					prtrToku1 = line.sdsDisplayName;
				}else {
					prtrToku1 = prtrToku1 + ", " + line.sdsDisplayName;
				}
			}
		}
		sdsFormat.insertInfo(prtr1, "prtr1");
		sdsFormat.insertInfo(prtr2, "prtr2");
		sdsFormat.insertInfo(prtrToku1, "prtrToku1");
	}


	public void insertKasinhouYuusen() {

		String kasinhouYuusen = "該当なし";
		for(StructSolDb line : resultDb) {
			if(line.kasinhouType.equals("優先評価化学物質")) {
				if(kasinhouYuusen.equals("該当なし")) {
					kasinhouYuusen = line.sdsDisplayName;
				}else {
					kasinhouYuusen = kasinhouYuusen + ", " + line.sdsDisplayName;
				}
			}
		}
		sdsFormat.insertInfo(kasinhouYuusen, "kasinhouYuusen");
	}



	public void insertPhysicalHazards(List<StructPhysicalData> listPhysicalData) {
		float flashPoint = 9999;
		float boilingPoint = 9999;

		for(StructPhysicalData line : listPhysicalData) {
			if (line.item.equals("引火点")) {
				flashPoint = line.value;
				break;
			}
			if (line.item.equals("沸点")) {
				boilingPoint = line.value;
				break;
			}
		}

		//inputFormのsingleMixtureがSingleでhinbanに"-MT-"が含まれていたら、resultDbを
		//を渡して可燃性固体をインスタンス化する。それ以外は、flashPoint,boilingPoint
		//を渡して引火性液体をインスタンス化する。オーバーロードでインスタンスが分岐する。

		Map<String, String> physicalHazardsMap;
		if(inputForm.singleMixture.equals("Single") &&
				                            inputForm.hinban.contains("-MT-")) {
			physicalHazardsMap = HandOver.getPhysicalHazardsMap(resultDb);
		}else {
			physicalHazardsMap =
				 HandOver.getPhysicalHazardsMap(flashPoint, boilingPoint);
		}

		System.out.println("*******************************************************");
		System.out.println(physicalHazardsMap.get("引火性液体"));
		System.out.println(physicalHazardsMap.get("可燃性固体"));
		System.out.println("*******************************************************");
	}

	public void insertShoubouhou() {

	}




	public void insertComponent(List<StructTableForNotice> tableForNotice) {

        //最後に成分表を挿入して不要な行を削除する。、ファイルに出力
		sdsFormat.insertTableOfComponent(tableForNotice);

	}



	public void outputExcel() {
		sdsFormat.outputExcel();

	}




















}
