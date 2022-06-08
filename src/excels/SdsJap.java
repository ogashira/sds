package excels;
import structures.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;


import java.util.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.BorderStyle;




public class SdsJap {




    public void insertTableOfComponent(
                             List<StructTableForNotice> tableForNotice) {

        String ExcelPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/"
                                               + "sds関連/sdsFormat.xlsx";
        Workbook wb = null;
        Sheet sh = null;



        try  {
            FileInputStream in = new FileInputStream(ExcelPath);
            wb = WorkbookFactory.create(in);
            sh = wb.getSheet("jap");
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


            int rowCnt = 124 - 1;  //124行目
            for(StructTableForNotice line : tableForNotice){
                Row row = sh.getRow(rowCnt);           //行を作成
                Cell cellComponent = row.getCell(0);   //A列のｾﾙ作成
                Cell cell1 = row.getCell(1);
                Cell cell2 = row.getCell(2);
                Cell cell3 = row.getCell(3);
                Cell cell4 = row.getCell(4);
                Cell cell5 = row.getCell(5);
                Cell cell6 = row.getCell(6);
                Cell cellContentRate = row.getCell(7); //H列のｾﾙ作成
                Cell cell8 = row.getCell(8);
                Cell cellCasNo = row.getCell(9);       //J列のｾﾙ作成
                Cell cell10 = row.getCell(10);
                Cell cell11 = row.getCell(11);
                Cell cellAneihouNo = row.getCell(12);  //M列のｾﾙ作成
                Cell cell13 = row.getCell(13);
                Cell cell14 = row.getCell(14);
                Cell cellPrtrNo = row.getCell(15);     //P列のｾﾙ作成
                Cell cell16 = row.getCell(16);
                Cell cell17 = row.getCell(17);
                Cell cell18 = row.getCell(18);
                Cell cellKasinhouNo = row.getCell(19); //T列のｾﾙ作成
                Cell cell20 = row.getCell(20);
                Cell cell21 = row.getCell(21);
                //ｾﾙに値を代入
                cellComponent.setCellValue(line.component);
                cellContentRate.setCellValue(line.contentRate);
                cellCasNo.setCellValue(line.casNo);
                cellAneihouNo.setCellValue(line.aneihouNo);
                cellPrtrNo.setCellValue(line.prtrNo);
                cellKasinhouNo.setCellValue(line.kasinhouNo);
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
            int delRow = 124 + tableForNotice.size() - 1;
            int delLastRow = 144 - 1;
            for(int i = delRow; i <= delLastRow; i++){
                //Row row = sh.getRow(delRow);
                sh.shiftRows(delRow + 1, sh.getLastRowNum(), -1);
            }




            String outPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/"
                                        + "sds関連/output/sdsOut.xlsx";
            //出力用のｽﾄﾘｰﾑを用意
            FileOutputStream out = new FileOutputStream(outPath);
            wb.write(out);  //ﾌｧｲﾙへ出力


        } catch (Exception e) {
            e. printStackTrace();
        }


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
            }


        default:
            return null;

        }

    }

}

