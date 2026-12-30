package Main;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

class Main_Dialog extends JDialog // 어떠한 형태로 만들어질지와 어떤 값을 기준으로 만들지 등을 입력하는 다이얼로그.
{
	Main_pro M_pro;
	private JLabel[] label = new JLabel[5];
	private String[] label_name = {"모둠열","모둠인원", "총원","모둠명","이름"};
	
	private String[] group_column = {"1열","2열","3열","4열","5열"};
	private JComboBox<String> group_box; 
	
	private JTextField group_num;
	private JTextField Total_num;
	private JTextField group_name;
	private JTextField name;
	
	private JButton start;
	
	public String gc_num = ""; //콤보박스 값을 받는다.
	public int g_num =0, T_num=0; // 모둠 인원과 총인원을 저장한다.
	public String[] g_name, names; // 모둠에 들어갈 모둠명, 사람들에 이름을 저장한다.
	
	public Main_Dialog(JFrame frame, String title) // 모달을 구현한 Dialog
	{
		super(frame,title, true);
		setLayout(null);
		for(int i = 0; i < label.length; i++ )
		{
			label[i] = new JLabel(label_name[i]);
			label[i].setSize(50,30);
			label[i].setLocation(10,10+35*i);
			add(label[i]);
		}
		
		group_box = new JComboBox<String>(group_column);
		group_box.setSize(100,30);
		group_box.setLocation(70,10);
		add(group_box);
		
		group_num = new JTextField();
		group_num.setSize(100,30);
		group_num.setLocation(70,45);
		add(group_num);
		
		Total_num = new JTextField();
		Total_num.setSize(100,30);
		Total_num.setLocation(70,80);
		add(Total_num);
		
		group_name = new JTextField();
		group_name.setSize(150,30);
		group_name.setLocation(70,115);
		add(group_name);
		
		name = new JTextField();
		name.setSize(150,30);
		name.setLocation(70,150);
		add(name);
		
		start = new JButton("Start");
		start.setSize(75,30);
		start.setLocation(225,180);
		start.addActionListener(new start_action());
		add(start);
		setSize(330,260);
	}
	
	private class start_action implements ActionListener //Main_Dialog에서 버튼 클릭시 발생하는 이벤트 처리 구문.
	{
		public void actionPerformed(ActionEvent e)
		{
			if(group_num.getText().equals("") || Total_num.getText().equals("") ||  
					group_name.getText().equals("") || name.getText().equals("")) // 입력 사항에 입력이 없을 경우에 오류를 피하기 위한 경고문
				JOptionPane.showMessageDialog(null, "채우지 않은 칸이 존재합니다.","경고",JOptionPane.ERROR_MESSAGE);
			
			else 
			{
				gc_num = group_box.getSelectedItem().toString();
				g_num = Integer.parseInt(group_num.getText());
				T_num = Integer.parseInt(Total_num.getText());
				g_name = group_name.getText().split(",");
				names = name.getText().split(",");
			
		
				if((T_num/g_num)*g_name.length >= T_num && T_num/g_num == g_name.length ) //위와 비슷한 맥락에서 쓰인 부분
					setVisible(false);
				
				else
				{
					JOptionPane.showMessageDialog(null, "잘못된 수치를 입력하였습니다.","경고",JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}
}

class help_dialog extends JDialog //메뉴바에서 help를 누를경우 나오는 Dialog 프로그램에 대한 설명을 담은 txt파일을 읽어 드린다.
{
	private JTextArea explain = new JTextArea(22,50);
	public help_dialog(JFrame frame, String title)
	{
		super(frame,title);
		setLayout(new FlowLayout());
		
		try
		{
			FileInputStream file = new FileInputStream("help.txt");
			InputStreamReader reader=new InputStreamReader(file,"UTF-8");
			BufferedReader bufferedReader = new BufferedReader(reader);
			
			String line = "";
			while((line = bufferedReader.readLine()) != null)
				explain.append(line + "\n");
		}
		catch(IOException e)
		{
			System.out.println("입출력 오류");
		}
		add(new JScrollPane(explain));
		setSize(600,480);
	}
}