package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class InputForm extends JFrame
             implements ActionListener {

	private JPanel ghsPanel;
	private JTextField textHinban;
	private JTextField textDisplay;
	private JTextField textSG;
	private JTextField textAppe;
	private CheckGhsDb2 cgd2;

	public InputForm(){

		cgd2 = new CheckGhsDb2();

		setTitle("SDS自動作成インプット");
		this.setLayout(null);
		setBounds(100, 100, 700, 700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		//インプットパネルの作成
		JPanel inputPanel = new JPanel();
		inputPanel.setLayout(null);

		JLabel labelTantou = new JLabel("担当者");
		labelTantou.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelTantou.setBounds(10, 10, 80, 30);
		JLabel labelHinban = new JLabel("品番");
		labelHinban.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelHinban.setBounds(10, 50, 80, 30);
		JLabel labelCaution = new JLabel("<-- 変更後は必ず[Enter]");
		labelCaution.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelCaution.setBounds(300, 50, 200, 30);
		JLabel labelDisplay = new JLabel("SDS表示名");
		labelDisplay.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelDisplay.setBounds(10, 90, 80, 30);
		JLabel labelSG = new JLabel("比重");
		labelSG.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelSG.setBounds(10, 130, 80, 30);
		JLabel labelAppe= new JLabel("塗料外観");
		labelAppe.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelAppe.setBounds(10, 170, 80, 30);

		String[] tantous = {
				"和泉　宏之", "鈴木　重義","髙橋　信一",
				"丸山　岳","荒添　圭朗","嘉規　創真",
				"吉田　純貴","徳武　宗仁","尾頭　章公"
		};

		JComboBox comboTantou = new JComboBox(tantous);
		comboTantou.setBounds(100, 10, 150, 30);
		textHinban = new JTextField();
		textHinban.setBounds(100, 50, 200, 30);
		textDisplay = new JTextField();
		textDisplay.setBounds(100, 90, 200, 30);
		textSG = new JTextField();
		textSG.setBounds(100, 130, 200, 30);
		textAppe = new JTextField();
		textAppe.setBounds(100, 170, 200, 30);

		inputPanel.add(labelTantou);
		inputPanel.add(labelHinban);
		inputPanel.add(labelCaution);
		inputPanel.add(labelDisplay);
		inputPanel.add(labelSG);
		inputPanel.add(labelAppe);
		inputPanel.add(comboTantou);
		inputPanel.add(textHinban);
		inputPanel.add(textDisplay);
		inputPanel.add(textSG);
		inputPanel.add(textAppe);

		//塗料タイプパネルの作成
		JPanel paintTypePanel = new JPanel();
		paintTypePanel.setLayout(null);
		LineBorder border = new LineBorder(Color.BLACK,1,true);
		paintTypePanel.setBorder(border);

		//ｸﾞﾙｰﾌﾟを作る
		ButtonGroup paintTypeGroup = new ButtonGroup();

		JRadioButton ippan = new JRadioButton("一般塗料");
		ippan.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		paintTypeGroup.add(ippan);
		ippan.setBounds(10,10,100,30);
		JRadioButton yusei = new JRadioButton("油性塗料");
		yusei.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		paintTypeGroup.add(yusei);
		yusei.setBounds(10,50,100,30);
		JRadioButton metal = new JRadioButton("ﾒﾀﾘｯｸ塗料");
		metal.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		paintTypeGroup.add(metal);
		metal.setBounds(10,90,100,30);
		JRadioButton bpo = new JRadioButton("BPO入り塗料");
		bpo.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		paintTypeGroup.add(bpo);
		bpo.setBounds(10,130,100,30);

		paintTypePanel.add(ippan);
		paintTypePanel.add(yusei);
		paintTypePanel.add(metal);
		paintTypePanel.add(bpo);


		//単体、混合物パネルの作成
		JPanel singleMixturePanel = new JPanel();
		singleMixturePanel.setLayout(null);
		//LineBorder border2 = new LineBorder(Color.BLACK,1,true);
		singleMixturePanel.setBorder(border);

		//ｸﾞﾙｰﾌﾟを作る
		ButtonGroup singleMixtureGroup = new ButtonGroup();

		JRadioButton mixture = new JRadioButton("<html><body>混合物<br />塗料、"
				                                 + "混合ｼﾝﾅｰなど</body></html>");
		mixture.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		singleMixtureGroup.add(mixture);
		mixture.setBounds(10,10,150,60);
		JRadioButton single = new JRadioButton("<html><body>単体成分<br />ｱﾙﾐﾍﾟｰｽﾄ、"
				                            + "顔料単体、ｼﾝﾅｰ単体など</body></html>");
		single.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		singleMixtureGroup.add(single);
		single.setBounds(10,80,150,60);

		singleMixturePanel.add(mixture);
		singleMixturePanel.add(single);


		//GHSパネルの作成
		ghsPanel = new JPanel();
		ghsPanel.setLayout(null);
		LineBorder border3 = new LineBorder(Color.BLACK,1,true);
		ghsPanel.setBorder(border3);

		JLabel labelGhsBunrui = new JLabel("国連分類");
		labelGhsBunrui.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsBunrui.setBounds(10, 10, 80, 30);
		JLabel labelGhsBunruiRei = new JLabel("例) ｸﾗｽ3, ｸﾗｽ4.1 など");
		labelGhsBunruiRei.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsBunruiRei.setBounds(240, 10, 150, 30);
		JLabel labelGhsNo = new JLabel("国連番号");
		labelGhsNo.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsNo.setBounds(10, 50, 80, 30);
		JLabel labelGhsNoRei = new JLabel("例) 1263, 1325 など");
		labelGhsNoRei.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsNoRei.setBounds(190, 50, 150, 30);
		JLabel labelGhsYouki = new JLabel("容器等級");
		labelGhsYouki.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsYouki.setBounds(10, 90, 80, 30);
		JLabel labelGhsYoukiRei = new JLabel("例) 2, 3 など");
		labelGhsYoukiRei.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsYoukiRei.setBounds(140, 90, 150, 30);
		JLabel labelGhsName = new JLabel("国連輸送名(品名)");
		labelGhsName.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsName.setBounds(10, 140, 300, 30);
		JLabel labelGhsNameRei = new JLabel("例) ペイント, その他の引火性液体, 非危険物 など");
		labelGhsNameRei.setFont(new Font("MS ゴシック",Font.PLAIN,12));
		labelGhsNameRei.setBounds(10, 200, 300, 30);

		JTextField textGhsBunrui = new JTextField();
		textGhsBunrui.setBounds(70, 10, 150, 30);
		JTextField textGhsNo = new JTextField();
		textGhsNo.setBounds(70, 50, 100, 30);
		JTextField textGhsYouki = new JTextField();
		textGhsYouki.setBounds(70, 90, 50, 30);
		JTextField textGhsName = new JTextField();
		textGhsName.setBounds(10, 170, 400, 30);

		ghsPanel.add(labelGhsBunrui);
		ghsPanel.add(textGhsBunrui);
		ghsPanel.add(labelGhsBunruiRei);
		ghsPanel.add(labelGhsNo);
		ghsPanel.add(textGhsNo);
		ghsPanel.add(labelGhsNoRei);
		ghsPanel.add(labelGhsYouki);
		ghsPanel.add(textGhsYouki);
		ghsPanel.add(labelGhsYoukiRei);
		ghsPanel.add(labelGhsName);
		ghsPanel.add(textGhsName);
		ghsPanel.add(labelGhsNameRei);


		//ﾊﾟﾈﾙを追加する
		inputPanel.setBounds(10, 10, 480, 200);
		paintTypePanel.setBounds(500, 40, 120, 170);
		singleMixturePanel.setBounds(10, 260, 180, 180);
		ghsPanel.setBounds(220,260,450,240);
		Container contentPane = getContentPane();
		contentPane.add(inputPanel);
		contentPane.add(paintTypePanel);
		contentPane.add(singleMixturePanel);
		contentPane.add(ghsPanel);


		//setActionCommandに名前を登録しておく
		mixture.addActionListener(this);
		mixture.setActionCommand("Mixture");
		single.addActionListener(this);
		single.setActionCommand("Single");

		textHinban.addActionListener(this);
		textHinban.setActionCommand("InputHinban");

	}

	public void actionPerformed(ActionEvent e) {
		//getActionCommandで名前を付けたActionCommandを得て
		//どのイベントなのかを調べて動く
		String cmd = e.getActionCommand();
		if(cmd.equals("Mixture")) {
			ghsPanel.setVisible(false);
		}else if(cmd.equals("Single"))  {
			ghsPanel.setVisible(true);
		}else if(cmd.equals("InputHinban")) {
			String hinban = textHinban.getText().toUpperCase();
			//ｲﾝｽﾀﾝｽcgd2はｺﾝｽﾄﾗｸﾀでnew済。ここでnewすると遅いから
			String[] existData = cgd2.getExistData(hinban);

			textDisplay.setText(existData[1]);
			textSG.setText(existData[2]);
			textAppe.setText(existData[3]);
		}
	}




}
