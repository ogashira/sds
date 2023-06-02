import com.spire.xls.Workbook;

public class Test2 {

	public static void main(String[] args) {
		/*

		*/
		Workbook wb = new Workbook();
		wb.loadFromFile("test.xlsx");
		wb.saveToFile("ToPdf.pdf");

	}

}