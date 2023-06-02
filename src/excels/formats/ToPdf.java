package excels.formats;

import com.spire.xls.Workbook;

public class ToPdf {

	public static void createPdf() {

		Workbook wb = new Workbook();
		wb.loadFromFile("//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/27. 自動作成SDS_元ﾃﾞｰﾀ/sdsJava/和文/S6-SV3800-U.xlsx");
		wb.saveToFile("//192.168.1.247/共有/技術課ﾌｫﾙﾀﾞ/27. 自動作成SDS_PDF/sdsJava/和文/S6-SV3800-U.pdf");
	}

}
