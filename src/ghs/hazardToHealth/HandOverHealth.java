package ghs.hazardToHealth;

import java.util.List;

import structures.StructSolDb;

public class HandOverHealth {

	public List<String[]> getListFilterdGmiccs(
			                                  List<StructSolDb> listStructSol) {

		GmiccsRegistered gmiccsRegistered = new GmiccsRegistered();
		List<String[]> listFilterdGmiccs = gmiccsRegistered. getFilterdGmiccs(
				                                                 listStructSol);

		return  listFilterdGmiccs;
	}

}
