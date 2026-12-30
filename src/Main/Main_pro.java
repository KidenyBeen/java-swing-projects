package Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Main_pro extends JFrame {
	public Main_Panel MP = new Main_Panel(); //메인 결과 화면을 출력해주는 패널 .
	private JMenuBar mb = new JMenuBar();    //도움말 Dialog를 띄우기 위한 것.
	private Main_Dialog MD;
	private help_dialog hd;					 //주 기능 동작 입력을 할 수 있는 Dialog를 인스턴스화 시킨 것.
	
	private String gc_num = "";              // 메인 Dialog에서 입력한 값을 받아오는 변수들.
	private int g_num =0, T_num=0;			 //
	private String[] g_name, names;			 //
	
	public Main_pro() 
	{
		
		MD = new Main_Dialog(this,"Main_Dialog");
		hd = new help_dialog(this,"도움말");
		setTitle("랜덤 배치 프로그램");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MP.setPreferredSize(new Dimension(650, 2000));  //JPanel에  크기 값을 고정. 
		JScrollPane JS = new JScrollPane(MP);
		JS.setLocation(10,10);
		JS.setSize(770,600);
		JS.setVerticalScrollBarPolicy(JS.VERTICAL_SCROLLBAR_ALWAYS);
		
		JS.setHorizontalScrollBar(null);
		Container c = getContentPane();

		c.setLayout(null);
		c.add(JS);

		createMenu();
		setSize(800,680);
		setVisible(true);
	}
	
	private void createMenu() //메뉴 만들기
	{
		String[] itemTitle = {"open", "save","make","exit","option","help"};
		JMenuItem[] menuItem = new JMenuItem[6];
		
		JMenu File = new JMenu("File");
		JMenu Edit = new JMenu("Edit");
		JMenu Help = new JMenu("Help");
		MenuActionListener listener = new MenuActionListener();
		
		for(int i =0; i < menuItem.length; i++)
		{
			menuItem[i] = new JMenuItem(itemTitle[i]);
			menuItem[i].addActionListener(listener);  //메뉴에 이벤트 리스너를 부여
			if(i >= 0 && i <= 3 )
				File.add(menuItem[i]);
			else if(i == 4)
				Edit.add(menuItem[i]);
			else 
				Help.add(menuItem[i]);
		}
		
		mb.add(File);
		mb.add(Edit);
		mb.add(Help);
		
		setJMenuBar(mb);
			
	}
	
	class MenuActionListener implements ActionListener // 메뉴 이벤트
	{
//		"open", "save","make","exit","option","help"
		public void actionPerformed(ActionEvent e)
		{
			String cmd = e.getActionCommand();
			switch(cmd) // 현재 구현한 이벤트는 make, help 두개입니다. 시간이 부족하여 나머지 들은 구현하지 못했습니다.
			{
				case "open":
					System.out.println("open가 눌렸습니다.");
					break;
				case "save":
					System.out.println("save가 눌렸습니다.");
					break;
				case "make":                                       //랜덤 배치를 설정하는 다이얼로그 창을 띄우는 이벤트.
					System.out.println("make가 눌렸습니다.");
					MD.setVisible(true);
					gc_num = MD.gc_num;
					g_num = MD.g_num;
					T_num = MD.T_num;
					g_name = MD.g_name;
					names = MD.names;
					MP.reset();
					break;
				case "exit":
					System.out.println("exit가 눌렸습니다.");
					break;
				case "option":
					System.out.println("option가 눌렸습니다.");
					break;
				case "help":                                     //프로그램에 동작원리 사용설명서가 열리도록 하는 이벤트
					System.out.println("help가 눌렸습니다.");
					hd.setVisible(true);
					break;
			}
		}
	}
	
	class Main_Panel extends JPanel  // 스크롤 달린 메인 패널
	{
		private int count = 0; //
		Vector<Table_panel> Tp = new Vector<Table_panel>(); //모둠에 수는 입력수에따라 유동적으로 변하기에 Vector을 이용.

		Table_panel[] Tp_R ;
		int x =0, y =0;  //열, 갯수, 간격 등을 조절하기 위하여 필요한 변수. x = 가로/y = 높이
		
		public Main_Panel()
		{
			setLayout(new FlowLayout());
			
			setBackground(Color.lightGray);
		}
		
		public String[] Random_array(String[] ary) // 참여자 목록 string 배열을 랜덤하게 섞어준다
		{
			int randomnum_1, randomnum_2;
			for(int i = 0; i < 10; i++) // 10번 정도 섞어준다.
			{
				randomnum_1 = (int)(Math.random()*ary.length);
				String temp1 = ary[randomnum_1];
				randomnum_2 = (int)(Math.random()*ary.length);
				String temp2 = ary[randomnum_2];
				
				ary[randomnum_1] = temp2;
				ary[randomnum_2] = temp1;
				
			}
			for(int i =0; i < ary.length;i++)
				System.out.println(ary[i]);
			return ary;
		}
		
		
		public String[] array_cut(String[] ary) // 모둠 별로 랜덤하게 섞인 사람들을 나누는 함수
		{

			int ary_start = 0;
			String[] temp = new String[g_num];
			if(count + g_num <= ary.length)      /////////// 랜덤 정렬된 참여자 String 배열을 입력 받아 Table_panel 정렬해서 넣기 위한 부분.
			{
				for(int i = count; i < count +g_num; i++)
				{
					temp[ary_start] = ary[i];
					ary_start ++;
				}
				count += ary_start;
			
			}
			else 									//////////
			{
				for(int i = count; i < count + (count+g_num-ary.length);i++)
				{
					temp[ary_start] = ary[i];
					ary_start ++;
				}
			}
			
			return temp;
			
		}
		
		public void reset() //화면을 초기화 시켜주고 다시 새로운 결과를 화면에 보여주는 메소드.
		{
			Tp.removeAllElements();
			removeAll(); 
			revalidate();
			switch(gc_num)
			{
				case "1열":
					x = 300;
					y = 200;
					setLayout(new FlowLayout(FlowLayout.CENTER, 175,50));
					break;
				case "2열":
					x = 200;
					y = 200;
					setLayout(new FlowLayout(FlowLayout.CENTER, 175,50));
					break;
				case "3열":
					x = 150;
					y = 150;
					setLayout(new FlowLayout(FlowLayout.CENTER, 70,50));
					break;
				case "4열":   												// 4열,5열은 크기 관계상 더 이상 구현하지 않았다.
					x = 200;
					y = 200;
					setLayout(new FlowLayout(FlowLayout.CENTER, 175,50));
					break;
				case "5열":
					x = 200;
					y = 200;
					setLayout(new FlowLayout(FlowLayout.CENTER, 175,50));
					break;
			}
			String[] Random = Random_array(names); 

			for(int i =0; i < g_name.length;i++)
			{
				Tp.add(new Table_panel(x, y, g_name[i],array_cut(Random) ));  // Table_panel을 메인 화면 패널에 배치하기 위해 만든
			}																	// Vector<Table_panel>이다
			System.out.println("Tp: "+Tp.size());
	
			Tp_R = new Table_panel[g_name.length];
			for(int i =0; i < Tp_R.length; i++)
			{
				Tp_R[i] = Tp.get(i);
				add(Tp_R[i]);
			}
			count = 0;
		}
	}
	
	class Table_panel extends JPanel		
	{
		private JLabel title; // 모둠명
		private JLabel[] per; // 모둠에 지정된 사람들 이름을 출력하기 위한 JLabel
		private Table_center Tc;
		private int x, y; //패널 사이즈를 조정하기 위함.
		public Table_panel(int x, int y,String title,String[] per) // x,y 크기/ title 모둠명/ per 사람을 모둠 그룹으로 묶은 배열.
		{
			this.title = new JLabel(title);
			this.per = new JLabel[per.length];
			for(int i =0; i < per.length; i++)
				this.per[i] = new JLabel(per[i]);
			this.x =x;
			this.y = y;
			setPreferredSize(new Dimension(x,y));
			Tc = new Table_center();
			add(new Table_top(),BorderLayout.NORTH);
			add(Tc,BorderLayout.CENTER);
			
		}
		
		private class Table_top extends JPanel		//모둠에 title이자 모둠명을 보여주는 패널
		{
			public Table_top()
			{
				add(title);
				setBackground(Color.gray);
			}
		}
		private class Table_center extends JPanel // 랜덤하게 선언된 사람들을 정렬해서 출력하는 패널
		{
			
			public Table_center()
			{
				setLayout(new FlowLayout(FlowLayout.LEFT, 40,30));
				setPreferredSize(new Dimension(x,y));
				for(int i = 0; i < per.length; i++)
				{
					add(per[i]);
				}
				setBackground(Color.white);
			}
		}
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Main_pro();
	}

}
