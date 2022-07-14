package interfaces;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import structures.StructTableForNotice;

public interface SdsFormat {


    default public int getRowMulti(int maxColByte, int colByte ) {
    	//行の高さが何倍なのかを返す
    	int syou = colByte / maxColByte;
    	int yo = colByte % maxColByte;

    	if(yo > 0) {
    		syou ++;
    	}

    	return syou;
    }


    public void insertHeader();

    public void insertInfo(String str, String item);

	public void insertTableOfComponent(List<StructTableForNotice> tableForNotice)
			                                     throws UnsupportedEncodingException;
	public void outputExcel() throws FileNotFoundException, IOException;
}