package ghs.hazardToHealth.skinIrritation;

import java.util.List;

import csves.DownLoadCsv;
import csves.GetPath;

class SkinIrritation {

	List<String[]> listSkinIrritation;


	SkinIrritation(){
		String filePath = GetPath.getPath("skinIrritation");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listSkinIrritation = dl.getCsvData();

	}


	List<String[]> getListSkinIrritation(){
		return listSkinIrritation;
	}

}
