package main;
import gui.InputForm;

public class SdsJava {

    public static void main(String[] args) {

    	/*
        String hinban = null;
        if (args.length == 0){
            System.out.println("引数がありません");
            System.exit(0);
        }else{
            hinban = args[0];
        }
        */

        InputForm frame = new InputForm();
        frame.setVisible(true);

        //Controller controller = new Controller(hinban);
        //controller.createComponent();

    }
}

