package components.calcComponents;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import structures.StructSolDb;

public class CreateStruct {




    public List<StructSolDb> getListStructSol(List<String[]> solventDbData,
                                               Map<String, Float> dupliBunkai) {
        List<StructSolDb> listStructSol = new ArrayList<>();

        for (String[] line : solventDbData) {
            StructSolDb structSol = new StructSolDb();
            structSol.hinban = line[0];
            structSol.ratio = dupliBunkai.get(line[0]);
            structSol.zokuNo = (line[1].equals(""))? 0 : Integer.parseInt(
                                                                       line[1]);
            //structSol.zokuNo = Integer.parseInt(line[1]);
            structSol.hinmei = line[2];
            structSol.sdsDisplayName = line[3];
            structSol.casNo = line[4];
            structSol.rouan = line[5];
            structSol.rouanMin = (line[6].equals(""))? 9999 : Float.parseFloat(
                                                                 line[6]) * 100;
            //                                                    100倍して%に
            structSol.prtr = line[7];
            structSol.prtrMin = (line[8].equals(""))? 9999 : Float.parseFloat(
                                                                line[8]) * 100;
            //                                                    100倍して%に
            structSol.flashPoint = (line[9].equals(""))? 9999 : Float.
                                                            parseFloat(line[9]);
            structSol.ignitionPoint = (line[10].equals(""))? 9999 : Float.
                                                           parseFloat(line[10]);
            structSol.expLowerLimit = (line[11].equals(""))? 9999 : Float.
                                                           parseFloat(line[11]);
            structSol.expUpperLimit = (line[12].equals(""))? -9999 : Float.
                                                           parseFloat(line[12]);
            structSol.boilPoint = (line[13].equals(""))? 9999 : Float.parseFloat(
                                                                      line[13]);
            structSol.vaporPressure = (line[14].equals(""))? -9999 : Float.
                                                           parseFloat(line[14]);
            structSol.steamSg = (line[15].equals(""))? -9999 : Float.parseFloat(
                                                                      line[15]);
            structSol.evaporationRate = (line[16].equals(""))? -9999 : Float.
                                                           parseFloat(line[16]);
            structSol.oshaPel = (line[17].equals(""))? 9999 : Float.parseFloat(
                                                                      line[17]);
            structSol.acgih = (line[18].equals(""))? 9999 : Float.parseFloat(
                                                                      line[18]);
            structSol.niSsanEi = (line[19].equals(""))? 9999 : Float.parseFloat(
                                                                      line[19]);
            structSol.ld50 = (line[20].equals(""))? 9999 : Float.parseFloat(
                                                                      line[20]);
            structSol.counter = (line[21].equals(""))? -1 : Integer.parseInt(
                                                                      line[21]);
            structSol.nittokouName = line[22];
            structSol.nittokouEng = line[23];
            structSol.sdsNameEng = line[24];
            structSol.rouanTuuti = line[25];
            structSol.jap = line[26];
            structSol.chn = line[27];
            structSol.displayMin = (line[37].equals(""))? 9999 : Float.
                                                    parseFloat(line[37]) * 100;
            //                                                    100倍して%に

            structSol.kasinhouNo = line[28];

            listStructSol.add(structSol);

            //20220512 test
            //System.out.println(structSol.hinban + " " + structSol.rouanMin);
        }
        return listStructSol;
    }




}
