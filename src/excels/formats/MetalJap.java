/*
package excels.formats;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import interfaces.SdsFormat;
import structures.StructInputForm;
import structures.StructTableForNotice;

public class MetalJap implements SdsFormat {




	private StructInputForm inputForm;
	private Workbook wb;
	private Sheet sh;
	private FileInputStream in;


	public MetalJap(StructInputForm inputForm) throws FileNotFoundException, IOException{

        String ExcelPath = "//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/200. effit_data/ﾏｽﾀ/"
                                               + "sds関連/metalJap.xlsx";
        this.inputForm = inputForm;
		in = new FileInputStream(ExcelPath);
		wb = WorkbookFactory.create(in);
		sh = wb.getSheet("jap");
	}

	@Override
	public void insertTableOfComponent(List<StructTableForNotice> tableForNotice)
			throws UnsupportedEncodingException {
		// TODO 自動生成されたメソッド・スタブ

	}

	@Override
	public void outputExcel() throws FileNotFoundException, IOException {
		// TODO 自動生成されたメソッド・スタブ

	}
    public void insertTokkasoku1(String tokkaskoku1) {

    }


    public void insertTokkasoku2(String tokkaskoku2) {

    }


    public void insertTokkasoku3(String tokkaskoku3) {

    }

    public void insertYuukisoku(String yuukisokuKubun) {
    }
}
*/
