package foodie;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class infoOwnerD extends JFrame {
	private Container c;
	private String s, ph, res, loca, opT, cloT1, vocr, miniamnt, dis;

	private Font f;
	private JLabel dt, last, discount;
	private JLabel user;
	private JLabel phnumber;
	private JLabel resturent;
	private JLabel addres;
	private JLabel opinT;
	private JLabel cloT;
	private JLabel voc;
	private JLabel minamunt;
	public JTextField userf;
	private JLabel Savel, Cleanl, Backl, Nextl;
	public JTextField phnumbef;
	public JTextField resturnNf;
	public JTextField addressf;
	private JTextField lastf;
	public JTextField discountf;
	public JTextField opTf;
	private JTextField clseTf;
	private JTextField vocerf;
	public JTextField minamuntf;
	private JButton save, clear, back, next;
	private ImageIcon Save, Clean, Back, Next;

	public infoOwnerD() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 30, 1200, 800); // setLocation+setSize
		setTitle("Owner Deatils");
		setResizable(false);
		initComponent();
	}

	public void initComponent() {
		c = this.getContentPane();
		c.setLayout(null);
		c.setBackground(new Color(61, 200, 255));
		f = new Font("Arial", Font.BOLD, 20);

		dt = new JLabel("__Owner Information__");
		dt.setBounds(370, 20, 400, 25);
		dt.setFont(new Font("Serif", Font.BOLD, 35));
		dt.setForeground(Color.BLACK);
		c.add(dt);
		Save = new ImageIcon(getClass().getResource("oke.png"));
		Clean = new ImageIcon(getClass().getResource("muca.png"));
		Back = new ImageIcon(getClass().getResource("bk.png"));
		Next = new ImageIcon(getClass().getResource("dana.png"));

		user = new JLabel("First Name :");
		user.setBounds(210, 70, 150, 25);
		user.setFont(f);
		c.add(user);
		last = new JLabel("Last Name :");
		last.setBounds(555, 70, 150, 25);
		last.setFont(f);
		c.add(last);

		phnumber = new JLabel("Phn Number :");
		phnumber.setBounds(210, 130, 150, 25);
		phnumber.setFont(f);
		c.add(phnumber);

		resturent = new JLabel("Resturent name :");
		resturent.setBounds(210, 200, 150, 25);
		resturent.setFont(f);
		c.add(resturent);

		addres = new JLabel("Addres :");
		addres.setBounds(210, 265, 150, 25);
		addres.setFont(f);
		c.add(addres);

		opinT = new JLabel("Opening Time :");
		opinT.setBounds(210, 330, 150, 25);
		opinT.setFont(f);
		c.add(opinT);

		cloT = new JLabel("Closing Time :");
		cloT.setBounds(210, 395, 150, 25);
		cloT.setFont(f);
		c.add(cloT);

		voc = new JLabel("Voucher Code :");
		voc.setBounds(210, 460, 150, 25);
		voc.setFont(f);
		c.add(voc);

		minamunt = new JLabel("Min. amnt. vcr :");
		minamunt.setBounds(210, 580, 150, 25);
		minamunt.setFont(f);
		c.add(minamunt);
		discount = new JLabel("Discount :");
		discount.setBounds(210, 525, 150, 25);
		discount.setFont(f);
		c.add(discount);

		/// field start

		userf = new JTextField();
		userf.setBounds(400, 70, 150, 45);
		userf.setFont(f);
		c.add(userf);
		lastf = new JTextField();
		lastf.setBounds(690, 70, 150, 45);
		lastf.setFont(f);
		c.add(lastf);

		phnumbef = new JTextField();
		phnumbef.setBounds(400, 135, 440, 45);
		phnumbef.setFont(f);
		c.add(phnumbef);

		resturnNf = new JTextField();
		resturnNf.setBounds(440, 200, 400, 45);
		resturnNf.setFont(f);
		c.add(resturnNf);

		addressf = new JTextField();
		addressf.setBounds(440, 265, 400, 45);
		addressf.setFont(f);
		c.add(addressf);

		opTf = new JTextField();
		opTf.setBounds(440, 330, 400, 45);
		opTf.setFont(f);
		c.add(opTf);

		clseTf = new JTextField();
		clseTf.setBounds(440, 395, 400, 45);
		clseTf.setFont(f);
		c.add(clseTf);

		vocerf = new JTextField();
		vocerf.setBounds(440, 460, 400, 45);
		vocerf.setFont(f);
		c.add(vocerf);

		minamuntf = new JTextField();
		minamuntf.setBounds(440, 580, 400, 45);
		minamuntf.setFont(f);
		c.add(minamuntf);

		discountf = new JTextField();
		discountf.setBounds(440, 525, 400, 45);
		discountf.setFont(f);
		c.add(discountf);

		save = new JButton(Save);
		save.setBounds(690, 670, 70, 70);
		c.add(save);

		clear = new JButton(Clean);
		clear.setBounds(380, 670, 70, 70);

		c.add(clear);

		back = new JButton(Back);
		back.setBounds(140, 680, 70, 70);

		back.setBackground(Color.getHSBColor(205, 255, 105));
		c.add(back);

		next = new JButton(Next);
		next.setBounds(970, 680, 70, 70);

		c.add(next);

		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createD ob = new createD();
				dispose();
				ob.create1();
			}
		});
		next.addActionListener(e -> { if (res == null) { Session.msg("Save your details first"); return; } foodaddD ob = new foodaddD(); ob.initialize(res); foodaddD.foodadd1(); dispose(); });

	clear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				userf.setText("");
				phnumbef.setText("");
				resturnNf.setText("");
				addressf.setText("");
				opTf.setText("");
				clseTf.setText("");
				vocerf.setText("");
				minamuntf.setText("");
			}
		});

		save.addActionListener(e -> { 
for (JTextField t : new JTextField[] { userf, phnumbef, resturnNf, addressf, opTf, clseTf })
	if (t.getText().trim().isEmpty()) { Session.msg("Please fill in all details"); return; }
ph = phnumbef.getText().trim();
if (!ph.matches("\\d{11}")) { Session.msg("Phone number must be 11 digits"); return; }
vocr = Session.clean(vocerf.getText());
dis = discountf.getText().trim();
miniamnt = minamuntf.getText().trim();
if (!vocr.isEmpty() && !(dis.matches("\\d{1,6}") && miniamnt.matches("\\d{1,6}"))) { Session.msg("Discount and minimum amount must be numbers"); return; }
res = Session.clean(resturnNf.getText());
Session.put("infoowner.txt", Session.ownerId + "all", Session.clean(userf.getText() + " " + lastf.getText()), Session.clean(addressf.getText()), ph, res, Session.clean(opTf.getText()), Session.clean(clseTf.getText()));
if (!Session.lines("resname.txt").contains(res)) Session.add("resname.txt", res);
if (!vocr.isEmpty()) Session.put("voucher.txt", res, vocr, dis, miniamnt);
Session.msg("Your details are saved");
 });
}

	public static boolean cheak(String str) {
		File f = new File("infoowner.txt");
		int c = 0;
		try {
			FileReader fr = new FileReader(f);
			BufferedReader br = new BufferedReader(fr);
			StringBuffer sb = new StringBuffer();
			String line;
			while ((line = br.readLine()) != null) {
				if (line.equals(str)) {
					c = 1;
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("cheak error");
		}
		if (c == 1)
			return false;
		else
			return true;
	}

	public static void main(String[] args) {
		infoOwner1();
	}

	public static void infoOwner1() {
		infoOwnerD frame = new infoOwnerD();
		frame.setVisible(true);
	}
}
