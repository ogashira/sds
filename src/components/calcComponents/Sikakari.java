package components.calcComponents;

import java.util.List;

import csves.DownLoadCsv;

public class Sikakari {

    private List<String[]> sikakariData;
    private String file;
    private String encode;
    private String hinban;
    private String sikakariHb;
    private final String OS_NAME = System.getProperty("os.name").toLowerCase();
    private final String PROPERTY_PATH_LINUX = "/mnt/c/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_WIN = "C:/sdsJava/sds/masterData/"
                                                            + "sds.properties"; 
    private final String PROPERTY_PATH_MAC = "/Users/ogashira/Documents/"
                                   + "MyProgram/sds/masterData/sds.properties"; 
    private final String PROPERTY_PATH_SONOTA = "./sds.properties"; 



    public Sikakari(String hinban){
        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
        Properties pr = new Properties();
        String prPath = null;
        String property = null;
        if (OS_NAME.startsWith("linux")) {
        	prPath = PROPERTY_PATH_LINUX;
            property = "sikakariLinux";
        } else if (OS_NAME.startsWith("windows")) {
        	prPath = PROPERTY_PATH_WIN;
            property = "sikakariWin";
        } else if (OS_NAME.startsWith("mac")) {
        	prPath = PROPERTY_PATH_MAC;
            property = "sikakariMac";
        } else {
        	prPath = PROPERTY_PATH_SONOTA;
            property = "sikakariSonota";
        }


    	try {
    		InputStream is = new FileInputStream(prPath);
    		InputStreamReader isr = new InputStreamReader(is, "UTF-8");
    		pr.load(isr);
            is.close();
    	}catch(IOException e) {
    		System.out.println("仕掛品表読み込みでエラーです");
    		e.printStackTrace();
    	}

        //ﾌﾟﾛﾊﾟﾃｨﾌｧｲﾙからflashpoint.csvのﾊﾟｽを取得する
    	file = pr.getProperty(property);
        encode = "shift-JIS";
        this.hinban = hinban;
        DownLoadCsv dlCsv = new DownLoadCsv(file, encode);
        sikakariData = dlCsv.getCsvData();
    }

    public List<String[]> getSikakariData() {
        return sikakariData;
    }

    public String getSikakariHb() {
        Boolean isMatch = false;
        for (String[] line : sikakariData) {
            if (line[0].equals(this.hinban)){
                sikakariHb = line[1];
                isMatch = true;
                break;
            }
        }
        if (isMatch == false) {
            sikakariHb = "noData";
        }
        return sikakariHb;
    }

}
