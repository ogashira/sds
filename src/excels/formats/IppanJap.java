package excels.formats;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;

import interfaces.SdsFormat;
import structures.StructInputForm;
import structures.StructTableForNotice;




public class IppanJap implements SdsFormat {

	//成分表の最初と最後の行
	private final int tableForNoticeStartRow = 119;
	private final int tableForNoticeEndRow = 139;
	//成分表列の最大ﾊﾞｲﾄ数MSｺﾞｼｯｸでﾌｫﾝﾄｻｲｽﾞ10の場合
	private final int maxComponent = 28;
	private final int maxCasNo = 12;
	private final int maxAneihouNo = 12;
	private final int maxPrtrNo = 16;
	private final int maxKasinhouNo = 12;

	private StructInputForm inputForm;
	private Workbook wb;
	private Sheet sh;
	private FileInputStream in;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();


	public IppanJap(StructInputForm inputForm) throws FileNotFoundException, IOException{

        String ExcelPath = null;
        if (OS_NAME.startsWith("linux")) {
            ExcelPath = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/sdsFormat/ippanJap.xlsx";
        } else if (OS_NAME.startsWith("windows")) {
            ExcelPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/sdsFormat/ippanJap.xlsx";
        } else if (OS_NAME.startsWith("mac")) {
            ExcelPath = "/Users/ogashira/documents/MyProgram/sds/masterData/ippanJap.xlsx";
        } else {
            ExcelPath = "./ippanJap.xlsx";
        }

        this.inputForm = inputForm;
		in = new FileInputStream(ExcelPath);
		wb = WorkbookFactory.create(in);
		sh = wb.getSheet("ippanJap");
	}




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


		int rowCnt = tableForNoticeStartRow - 1;  //119行目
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
			int componentMulti = getRowMulti(maxComponent,
						 line.component.getBytes("Shift_JIS").length);
			int casNoMulti = getRowMulti(maxCasNo,
							 line.casNo.getBytes("Shift_JIS").length);
			int aneihouNoMulti = getRowMulti(maxAneihouNo,
						 line.aneihouNo.getBytes("Shift_JIS").length);
			int prtrNoMulti = getRowMulti(maxPrtrNo,
						   line.prtrNo.getBytes("Shift_JIS").length);
			int kasinhouNoMulti = getRowMulti(maxKasinhouNo,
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
		int delRow = tableForNoticeStartRow + tableForNotice.size() - 1;
		int delLastRow = tableForNoticeEndRow -1;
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

    public void outputExcel() throws FileNotFoundException, IOException {
        String outPath = null;
        if (OS_NAME.startsWith("linux")) {
            outPath = "/mnt/public/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/output/sdsOut.xlsx";
        } else if (OS_NAME.startsWith("windows")) {
            outPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/sds関連/output/sdsOut.xlsx";
        } else if (OS_NAME.startsWith("mac")) {
            outPath = "/Users/ogashira/documents/MyProgram/sds/masterData/output/sdsOut.xlsx";
        } else {
            outPath = "./sdsOut.xlsx";
        }

		//出力用のｽﾄﾘｰﾑを用意
		FileOutputStream out = new FileOutputStream(outPath);
		wb.write(out);  //ﾌｧｲﾙへ出力

    }

/*
    public enum Cell {
        CELL_TYPE_STRING,
        CELL_TYPE_NUMERIC,
        CELL_TYPE_BOOLEAN,
        CELL_TYPE_FORMULA
    }
*/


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

