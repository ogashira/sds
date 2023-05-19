package ghs.hazardToHealth.exposure;

import java.util.List;
import java.util.Map;

import print.DataPrint;

public class HandOverExposure {

	private Single single;
	private Repeat repeat;


	public HandOverExposure(List<String[]> listFilterdGmiccs,
			                                               float nonListRatio) {

		single = new Single(listFilterdGmiccs, nonListRatio);
		repeat = new Repeat(listFilterdGmiccs, nonListRatio);

	}

	public Map<String,List<String[]>> getMapKubunOrganCasSingle(){
		return single.returnMapKubunOrganCas();
	}

	public Map<String, String> getMapSingle1(){
		return single.getMapSingle1();
	}

	public Map<String, String> getMapSingle2(){
		return single.getMapSingle2();
	}

	public Map<String, String> getMapSingle3(){
		return single.getMapSingle2();
	}

	public List<String> getListOrganSingle1(){
		return single.getListOrganSingle1();
	}

	public List<String> getListOrganSingle2(){
		return single.getListOrganSingle2();
	}

	public List<String> getListOrganSingle3(){
		return single.getListOrganSingle3();
	}

	public List<String> getListCasSingle1(){
		return single.getListCasSingle1();
	}
	public List<String> getListCasSingle2(){
		return single.getListCasSingle2();
	}
	public List<String> getListCasSingle3(){
		return single.getListCasSingle3();
	}




	public Map<String, String> getMapRepeat1(){
		Map<String, String> mapRepeat1 = repeat.getMapRepeat1();
		DataPrint print = new DataPrint();
		print.printMapStringString(mapRepeat1);
		return mapRepeat1;
		//return repeat.getMapRepeat1();
	}

	public Map<String, String> getMapRepeat2(){
		Map<String, String> mapRepeat2 = repeat.getMapRepeat2();
		DataPrint print = new DataPrint();
		print.printMapStringString(mapRepeat2);
		return mapRepeat2;
//		return repeat.getMapRepeat2();
	}

	public List<String> getListOrganRepeat1(){
		List<String> listOrganRepeat1 = repeat.getListOrganRepeat1();
		DataPrint print = new DataPrint();
		print.printList(listOrganRepeat1);
		return listOrganRepeat1;
//		return repeat.getListOrganRepeat1();
	}

	public List<String> getListOrganRepeat2(){
		List<String> listOrganRepeat2 = repeat.getListOrganRepeat2();
		DataPrint print = new DataPrint();
		print.printList(listOrganRepeat2);
		return listOrganRepeat2;
		//return repeat.getListOrganRepeat2();
	}

	public List<String> getListCasRepeat1(){
		List<String> listCasRepeat1 = repeat.getListCasRepeat1();
		DataPrint print = new DataPrint();
		print.printList(listCasRepeat1);
		return listCasRepeat1;
		//return repeat.getListCasRepeat1();
	}
	public List<String> getListCasRepeat2(){
		List<String> listCasRepeat2 = repeat.getListCasRepeat2();
		DataPrint print = new DataPrint();
		print.printList(listCasRepeat2);
		return listCasRepeat2;
		//return repeat.getListCasRepeat1();
	}


}
