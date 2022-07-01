package excels;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import excels.formats.BpoJap;
import excels.formats.IppanJap;
import excels.formats.MetalJap;
import excels.formats.YuseiJap;
import interfaces.SdsFormat;
import structures.StructInputForm;
import structures.StructTableForNotice;

public class ExcelWork {

	private StructInputForm inputForm;
	private SdsFormat sdsFormat;

	public ExcelWork(StructInputForm inputForm) {
		this.inputForm = inputForm;
	}


	public void instanceExcel() {
        //excelのsdsFormatをｲﾝｽﾀﾝｽ化する
		sdsFormat = null;
        try {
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
        }catch(FileNotFoundException e) {
        	System.out.println("Formatﾌｧｲﾙがみつかりません");
        }catch(IOException e) {
        	System.out.println("Formatﾌｧｲﾙにｱｸｾｽできません");
        }
	}


	public void insertComponent(List<StructTableForNotice> tableForNotice) {

        //成分表を挿入して不要な行を削除する

        try {
			sdsFormat.insertTableOfComponent(tableForNotice);
        }catch(UnsupportedEncodingException e) {
        	System.out.println("エンコードをｻﾎﾟｰﾄしてません");
        }

        try {
			sdsFormat.outputExcel();
        }catch(Exception e ) {
        	System.out.println("excel出力ファイルが見つかりません");
        }
	}

}