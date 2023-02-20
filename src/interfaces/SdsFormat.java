package interfaces;

import java.util.List;

import structures.StructTableForNotice;

public interface SdsFormat {



    public void insertHeader();

    public void insertInfo(String str, String item);

	public void insertTableOfComponent(List<StructTableForNotice> tableForNotice) ;
	public void outputExcel();
}