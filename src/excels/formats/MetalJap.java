package excels.formats;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Workbook;

import structures.StructInputForm;
import structures.StructTableForNotice;




public class MetalJap extends ABSJapFormat{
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
	//国/地域情報
	private final int[] TIIKI_INFO = {117, 6, 0};
	//単一化学物質・混合物の区別
	private final int[] IS_SINGLE = {121, 7, 0};
	//製品名２
	private final int[] HINMEI2 = {122, 3, 0};
	//管理濃度
	private final int[] KANRI_NOUDO = {251, 7, 0};
	//ACGIH
	private final int[] ACGIH = {253, 7, 0};
	//ACGIH 要素~より類推
	private final int[] ACGIH_YOUSO = {253, 9, 79};
	//日本産業衛生学会
	private final int[] NISSANEI = {254, 7, 0};
	//日本産業衛生学会 要素　～より類推
	private final int[] NISSANEI_YOUSO = {254, 9, 79};
	//物理的状態
	private final int[] CONDITION = {269, 9, 0};
	//色
	private final int[] COLOR = {270, 9, 0};
	//沸点または初留点
	private final int[] BOIL_POINT = {273, 9, 0};
	//爆発限界上限
	private final int[] UPPER_LIMIT = {276, 9, 0};
	//爆発限界下限
	private final int[] LOWER_LIMIT = {277, 9, 0};
	//引火点
	private final int[] FLASH_POINT = {278, 9, 0};
	//自然発火点
	private final int[] IGNITION_POINT = {279, 9, 0};
	//蒸気圧
	private final int[] VAPOR_PRESSURE = {286, 9, 0};
	//密度/相対密度
	private final int[] SG = {287, 9, 0};
	//国連番号
	private final int[] UN_NO = {356, 9, 0};
	//品名（国連輸送名）
	private final int[] UN_NAME = {357, 9, 0};
	//国連分類
	private final int[] UN_CLASS = {358, 9, 0};
	//容器等級
	private final int[] UN_YOUKI = {359, 9, 0};
	//がん原生物質の挿入行
	private final int[] GAN_GENSEI = {379, 10, 77};
	//特化則の挿入行
	private final int[] TOKKASOKU1 = {381, 10, 77};
	private final int[] TOKKASOKU2 = {383, 10, 77};
	private final int[] TOKKASOKU3 = {385, 10, 77};
	//有機則の挿入行
	private final int[] YUUKISOKU = {387, 10, 77};
	//名称等を表示すべき有害物の行
	private final int[] LABEL_DISPLAY = {389, 10, 77};
	//名称等を通知すべき有害物
	private final int[] SDS_NOTIFICATION = {391, 10, 77};
	//第一種指定化学物質prtrの行
	private final int[] PRTR1 = {394, 10, 77};
	//第二種指定化学物質prtrの行
	private final int[] PRTR2 = {396, 10, 77};
	//特定第一種特定化学物質prtrの行
	private final int[] PRTR_TOKU1 = {398, 10, 77};
	//化審法優先評価化学物質の行
	private final int[] KASINHOU_YUUSEN = {401, 10, 77};
	//消防法
	private final int[] SHOUBOUHOU = {403, 9, 0};



	//成分表の最初と最後の行、列の最大バイト数 MSｺﾞｼｯｸでﾌｫﾝﾄｻｲｽﾞ10の場合
	private Map<String, Integer> tableComponentSize;
	private InsertJapFormat insertJapFormat;





	public MetalJap(StructInputForm inputForm) {

		insertJapFormat = new InsertJapFormat(inputForm, "metalJap");

		tableComponentSize = new HashMap<>();
		tableComponentSize.put("tableForNoticeSttRow", 127);
		tableComponentSize.put("tableForNoticeEndRow", 147);
		tableComponentSize.put("maxComponentCol", 28);
		tableComponentSize.put("maxCasNoCol", 12);
		tableComponentSize.put("maxAneihouNoCol", 12);
		tableComponentSize.put("maxPrtrNoCol", 16);
		tableComponentSize.put("maxKasinhouNoCol", 12);

	}


	@Override
	public void insertHeader() {
		insertJapFormat.insertHeader();
	}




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
		case "tiikiInfo"      :insertCell = TIIKI_INFO      ;break;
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
		case "ganGensei"      :insertCell = GAN_GENSEI      ;break;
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

		insertJapFormat.insertInfo(str, item, insertCell);

    }



	@Override
	public void insertTableOfComponent(
                               List<StructTableForNotice> tableForNotice) {

		insertJapFormat.insertTableOfComponent(tableForNotice,
				                                       tableComponentSize);
    }

	@Override
    public void outputExcel() {
		insertJapFormat.outputExcel();
    }



	@Override
	public void insertSection3() {
	}

	@Override
	public void insertComponents() {
	}

	@Override
	public void insertSection8() {
	}

	@Override
	public void insertSection9() {
	}

	@Override
	public void insertSection11() {
	}

	@Override
	public void insertSection12() {
	}

	@Override
	public void insertSection13() {
	}

	@Override
	public void insertSection14() {
	}

	@Override
	public void insertSection15() {
	}







//これは使っていない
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
