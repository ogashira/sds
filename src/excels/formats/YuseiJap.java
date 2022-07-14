package excels.formats;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFFooter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;

import interfaces.SdsFormat;
import structures.StructInputForm;
import structures.StructTableForNotice;




public class YuseiJap implements SdsFormat {
	//列も行もexcelのとおり1ｽﾀｰﾄ。実際に使うときは-1
	//{行, 列, MAX文字数}

	//作成・改訂
	private final int[] DATE = {1, 22, 0};
	//製品名
	private final int[] HINMEI = {7, 9, 0};
	//作成者名
	private final int[] TANTOU = {11, 9, 0};
	//推奨用途
	private final int[] YOUTO = {15, 9, 0};
	//単一化学物質・混合物の区別
	private final int[] IS_SINGLE = {113, 7, 0};
	//製品名２
	private final int[] HINMEI2 = {114, 3, 0};
	//管理濃度
	private final int[] KANRI_NOUDO = {232, 7, 0};
	//ACGIH
	private final int[] ACGIH = {234, 7, 0};
	//ACGIH 要素~より類推
	private final int[] ACGIH_YOUSO = {234, 9, 79};
	//日本産業衛生学会
	private final int[] NISSANEI = {235, 7, 0};
	//日本産業衛生学会 要素　～より類推
	private final int[] NISSANEI_YOUSO = {235, 9, 79};
	//物理的状態
	private final int[] CONDITION = {250, 9, 0};
	//色
	private final int[] COLOR = {251, 9, 0};
	//沸点または初留点
	private final int[] BOIL_POINT = {254, 9, 0};
	//爆発限界上限
	private final int[] UPPER_LIMIT = {257, 9, 0};
	//爆発限界下限
	private final int[] LOWER_LIMIT = {258, 9, 0};
	//引火点
	private final int[] FLASH_POINT = {259, 9, 0};
	//自然発火点
	private final int[] IGNITION_POINT = {260, 9, 0};
	//蒸気圧
	private final int[] VAPOR_PRESSURE = {267, 9, 0};
	//密度/相対密度
	private final int[] SG = {268, 9, 0};
	//国連番号
	private final int[] UN_NO = {337, 9, 0};
	//品名（国連輸送名）
	private final int[] UN_NAME = {338, 9, 0};
	//国連分類
	private final int[] UN_CLASS = {339, 9, 0};
	//容器等級
	private final int[] UN_YOUKI = {340, 9, 0};
	//特化則の挿入行
	private final int[] TOKKASOKU1 = {360, 10, 77};
	private final int[] TOKKASOKU2 = {362, 10, 77};
	private final int[] TOKKASOKU3 = {364, 10, 77};
	//有機則の挿入行
	private final int[] YUUKISOKU = {366, 10, 77};
	//名称等を表示すべき有害物の行
	private final int[] LABEL_DISPLAY = {368, 10, 77};
	//名称等を通知すべき有害物
	private final int[] SDS_NOTIFICATION = {370, 10, 77};
	//第一種特定化学物質prtrの行
	private final int[] PRTR1 = {373, 10, 77};
	//第二種特定化学物質prtrの行
	private final int[] PRTR2 = {375, 10, 77};
	//特定第一種特定化学物質prtrの行
	private final int[] PRTR_TOKU1 = {377, 10, 77};
	//化審法優先評価化学物質の行
	private final int[] KASINHOU_YUUSEN = {380, 10, 77};
	//消防法
	private final int[] SHOUBOUHOU = {382, 9, 0};



	//成分表の最初と最後の行
	private final int TABLE_FOR_NOTICE_STT_ROW = 127;
	private final int TABLE_FOR_NOTICE_END_ROW = 147;

	//成分表列の最大ﾊﾞｲﾄ数MSｺﾞｼｯｸでﾌｫﾝﾄｻｲｽﾞ10の場合
	private final int MAX_COMPONENT = 28;
	private final int MAX_CAS_NO = 12;
	private final int MAX_ANEIHOU_NO = 12;
	private final int MAX_PRTR_NO = 16;
	private final int MAX_KASINHOU_NO = 12;

	private StructInputForm inputForm;
	private final Workbook wb;
	private final Sheet sh;
	private final FileInputStream in;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();


	public YuseiJap(StructInputForm inputForm) throws FileNotFoundException, IOException{

        String ExcelPath = null;
        if (OS_NAME.startsWith("linux")) {
            ExcelPath = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/sdsFormat/ippanJap.xlsx";
        } else if (OS_NAME.startsWith("windows")) {
            ExcelPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/sdsFormat/ippanJap.xlsx";
        } else if (OS_NAME.startsWith("mac")) {
            ExcelPath = "/Users/ogashira/documents/MyProgram/sds/masterData/sdsFormat/ippanJap.xlsx";
        } else {
            ExcelPath = "./ippanJap.xlsx";
        }

        this.inputForm = inputForm;
		in = new FileInputStream(ExcelPath);
		wb = WorkbookFactory.create(in);
		sh = wb.getSheet("ippanJap");
	}


	@Override
	public void insertHeader() {
		Header header = sh.getHeader();
		String page = HSSFFooter.page() + "/" + HSSFFooter.numPages();
		header.setRight(inputForm.displayName + " : " + page);

	}



/*
    public enum Cell {
        CELL_TYPE_STRING,
        CELL_TYPE_NUMERIC,
        CELL_TYPE_BOOLEAN,
        CELL_TYPE_FORMULA
    }
*/

	@Override
    public void insertInfo(String str, String item) {
		// str : 実際に挿入する文字列
		// item : "tokkasoku1", "hinmei" など
		int[] insertCell = null;
		switch(item) {
		case "date"           :insertCell = DATE            ;break;
		case "hinmei"         :insertCell = HINMEI          ;break;
		case "tantou"         :insertCell = TANTOU          ;break;
		case "youto"          :insertCell = YOUTO           ;break;
		case "isSingle"       :insertCell = IS_SINGLE       ;break;
		case "hinmei2"        :insertCell = HINMEI2         ;break;
		case "kanriNoudo"     :insertCell = KANRI_NOUDO     ;break;
		case "acgih"          :insertCell = ACGIH           ;break;
		case "acgihYouso"     :insertCell = ACGIH_YOUSO     ;break;
		case "niSsanEi"       :insertCell = NISSANEI        ;break;
		case "niSsanEiYouso"  :insertCell = NISSANEI_YOUSO  ;break;
		case "condition"      :insertCell = CONDITION       ;break;
		case "color"          :insertCell = COLOR           ;break;
		case "boilPoint"      :insertCell = BOIL_POINT      ;break;
		case "upperLimit"     :insertCell = UPPER_LIMIT     ;break;
		case "lowerLimit"     :insertCell = LOWER_LIMIT     ;break;
		case "flashPoint"     :insertCell = FLASH_POINT     ;break;
		case "ignitionPoint"  :insertCell = IGNITION_POINT  ;break;
		case "vaporPressure"  :insertCell = VAPOR_PRESSURE  ;break;
		case "SG"             :insertCell = SG              ;break;
		case "unNo"           :insertCell = UN_NO           ;break;
		case "unName"         :insertCell = UN_NAME         ;break;
		case "unClass"        :insertCell = UN_CLASS        ;break;
		case "unYouki"        :insertCell = UN_YOUKI        ;break;
		case "tokkasoku1"     :insertCell = TOKKASOKU1      ;break;
		case "tokkasoku2"     :insertCell = TOKKASOKU2      ;break;
		case "tokkasoku3"     :insertCell = TOKKASOKU3      ;break;
		case "yuukisoku"      :insertCell = YUUKISOKU       ;break;
		case "labelDisplay"   :insertCell = LABEL_DISPLAY   ;break;
		case "sdsNotification":insertCell = SDS_NOTIFICATION;break;
		case "prtr1"          :insertCell = PRTR1           ;break;
		case "prtr2"          :insertCell = PRTR2           ;break;
		case "prtrToku1"      :insertCell = PRTR_TOKU1      ;break;
		case "kasinhouYuusen" :insertCell = KASINHOU_YUUSEN ;break;
		case "syoubouhou"     :insertCell = SHOUBOUHOU      ;break;
		}


		Row row = sh.getRow(insertCell[0] - 1);           //行を作成
		Cell cell = row.getCell(insertCell[1] -1);        //列のｾﾙ作成
		cell.setCellValue(str);

		if(insertCell[2] != 0) {
			try {
				int rowMulti = getRowMulti(insertCell[2],
							 str.getBytes("Shift_JIS").length);

				//行高さをﾃﾞﾌｫﾙﾄのmaxMulti倍にする
				row.setHeightInPoints(rowMulti * sh.getDefaultRowHeightInPoints());

			}catch(UnsupportedEncodingException e) {
				System.out.println("適用法令をexcelに入力中にｴﾗｰ出ました");
			}
		}
    }



	@Override
	public void insertTableOfComponent(
                               List<StructTableForNotice> tableForNotice)
                            		   throws UnsupportedEncodingException {



		//int rowMaxA = sh.getLastRowNum();
		//int columnMax1 = sh.getLastColumnNum();

		/*
		//罫線ｽﾀｲﾙの設定
		CellStyle styleLeft = wb.createCellStyle();
		styleLeft.setBorderLeft(BorderStyle.THIN);
		styleLeft.setBorderBottom(BorderStyle.THIN);

		CellStyle styleBottom = wb.createCellStyle();
		styleBottom.setBorderBottom(BorderStyle.THIN);

		CellStyle styleRight = wb.createCellStyle();
		styleRight.setBorderRight(BorderStyle.THIN);
		styleRight.setBorderBottom(BorderStyle.THIN);
		*/


		int rowCnt = TABLE_FOR_NOTICE_STT_ROW - 1;  //127行目
		for(StructTableForNotice line : tableForNotice){
			Row row = sh.getRow(rowCnt);           //行を作成
			Cell cellComponent = row.getCell(0);   //A列のｾﾙ作成
			Cell cellContentRate = row.getCell(7); //H列のｾﾙ作成
			Cell cellCasNo = row.getCell(9);       //J列のｾﾙ作成
			Cell cellAneihouNo = row.getCell(12);  //M列のｾﾙ作成
			Cell cellPrtrNo = row.getCell(15);     //P列のｾﾙ作成
			Cell cellKasinhouNo = row.getCell(19); //T列のｾﾙ作成
			//ｾﾙに値を代入
			cellComponent.setCellValue(line.component);
			cellContentRate.setCellValue(line.contentRate);
			cellCasNo.setCellValue(line.casNo);
			cellAneihouNo.setCellValue(line.aneihouNo);
			cellPrtrNo.setCellValue(line.prtrNo);
			cellKasinhouNo.setCellValue(line.kasinhouNo);

			//行の高さを調整する
			//行と最大ﾊﾞｲﾄ数とﾊﾞｲﾄ数をgetRowMultiに渡して、
			//行の高さを何倍にするかを求めて、行高さを調整する。
			//getRowMultiはinterfaces.SdsFormat.javaにdefaultﾒｿｯﾄﾞとして
			//定義されている。
			int componentMulti = getRowMulti(MAX_COMPONENT,
						 line.component.getBytes("Shift_JIS").length);
			int casNoMulti = getRowMulti(MAX_CAS_NO,
							 line.casNo.getBytes("Shift_JIS").length);
			int aneihouNoMulti = getRowMulti(MAX_ANEIHOU_NO,
						 line.aneihouNo.getBytes("Shift_JIS").length);
			int prtrNoMulti = getRowMulti(MAX_PRTR_NO,
						   line.prtrNo.getBytes("Shift_JIS").length);
			int kasinhouNoMulti = getRowMulti(MAX_KASINHOU_NO,
					   line.kasinhouNo.getBytes("Shift_JIS").length);

			//列のmultiの最大値を求める
			int multies[] = {componentMulti, casNoMulti,
					   aneihouNoMulti, prtrNoMulti, kasinhouNoMulti};
			int maxMulti = multies[0];
			for(int i = 1; i < multies.length; i++ ) {
				maxMulti = Math.max(maxMulti, multies[i]);
			}

			//行高さをﾃﾞﾌｫﾙﾄのmaxMulti倍にする
			row.setHeightInPoints(maxMulti * sh.getDefaultRowHeightInPoints());


			//ｾﾙに罫線を適用する
			/*
			cellComponent.setCellStyle(styleLeft);
			cell1.setCellStyle(styleBottom);
			cell2.setCellStyle(styleBottom);
			cell3.setCellStyle(styleBottom);
			cell4.setCellStyle(styleBottom);
			cell5.setCellStyle(styleBottom);
			cell6.setCellStyle(styleBottom);
			cellContentRate.setCellStyle(styleLeft);
			cell8.setCellStyle(styleBottom);
			cellCasNo.setCellStyle(styleLeft);
			cell10.setCellStyle(styleBottom);
			cell11.setCellStyle(styleBottom);
			cellAneihouNo.setCellStyle(styleLeft);
			cell13.setCellStyle(styleBottom);
			cell14.setCellStyle(styleBottom);
			cellPrtrNo.setCellStyle(styleLeft);
			cell16.setCellStyle(styleBottom);
			cell17.setCellStyle(styleBottom);
			cell18.setCellStyle(styleBottom);
			cellKasinhouNo.setCellStyle(styleLeft);
			cell20.setCellStyle(styleBottom);
			cell21.setCellStyle(styleRight);
			*/

			rowCnt++;
		}

		//余分な行を削除する
		/*
		 * 行の削除のﾒｿｯﾄﾞが無い。代わりに、shiftRowsを使って、行をｼﾌﾄさせて
		 * 削除したように見せる。
		 * ただし、shiftRowsは行中のｾﾙがmergeされているとうまく動いてくれない。
		 * ので、mergeを解除してからshiftRowsを行った。
		 * getNumMergedRegionsでsheet中のmergeされているセルの総数を求める
		 * forで回してgetMergedRegion(int)でﾏｰｼﾞｾﾙを1個1個見ていって、
		 * 該当するｾﾙにA119, H119, J119.....が含まれていたらmergeを解除する。
		 * はっきり言って使いづらい。めんどくせえ！ でもできた!☺
		 */
		int delRow = TABLE_FOR_NOTICE_STT_ROW + tableForNotice.size() - 1;
		int delLastRow = TABLE_FOR_NOTICE_END_ROW -1;
		for(int i = delLastRow; i >= delRow; i--){
			//Row row = sh.getRow(delRow);
			int size = sh.getNumMergedRegions() -1;

			for(int j = size; j>=0; j--) {
				CellRangeAddress range = sh.getMergedRegion(j);
				if(range.isInRange(i, CellReference.convertColStringToIndex("A"))
						|| range.isInRange(i,CellReference.convertColStringToIndex("H"))
						|| range.isInRange(i,CellReference.convertColStringToIndex("J"))
						|| range.isInRange(i,CellReference.convertColStringToIndex("M"))
						|| range.isInRange(i,CellReference.convertColStringToIndex("P"))
						|| range.isInRange(i,CellReference.convertColStringToIndex("T"))) {
					sh.removeMergedRegion(j);
				}
			}
			sh.shiftRows(i + 1, sh.getLastRowNum(), -1);
		}

    }

	@Override
    public void outputExcel() throws FileNotFoundException, IOException {
        String outPath = null;
        String hinban = inputForm.hinban;

        if (OS_NAME.startsWith("linux")) {
            outPath = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/output/"
            		                                              + hinban + ".xlsx";
        } else if (OS_NAME.startsWith("windows")) {
            outPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/"
            		                                  + "output/" + hinban + ".xlsx";
        } else if (OS_NAME.startsWith("mac")) {
            outPath = "/Users/ogashira/documents/MyProgram/sds/masterData/output/"
            		                                              + hinban + ".xlsx";
        } else {
            outPath = "./" + hinban + ".xlsx";
        }

		//出力用のｽﾄﾘｰﾑを用意
		FileOutputStream out = new FileOutputStream(outPath);
		wb.write(out);  //ﾌｧｲﾙへ出力

    }





















    public String getStringValue(Cell cell) {

        if (cell == null) {
            return null;
        }

        switch (cell.getCellType()) {

        case STRING:
            return cell.getStringCellValue();

        case NUMERIC:
            return Double.toString(cell.getNumericCellValue());

        case BOOLEAN:
            return Boolean.toString(cell.getBooleanCellValue());

        case FORMULA:
            //計算結果を取得する
            Workbook book = cell.getSheet().getWorkbook();
            CreationHelper helper = book.getCreationHelper();
            FormulaEvaluator evaluator = helper.createFormulaEvaluator();
            CellValue value = evaluator.evaluate(cell);
            switch (value.getCellType()) {
                case STRING:
                    return cell.getStringCellValue();
                case NUMERIC:
                    return Double.toString(cell.getNumericCellValue());
                case BOOLEAN:
                    return Boolean.toString(cell.getBooleanCellValue());
                default:
            }


        default:
            return null;

        }

    }







}
