package foodie;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;

public class profileownerD extends JFrame {
	private Container c;
	private Font f;
	private JLabel name, resname, title, address, phone;
	private JTextArea namef, addressf, phonef, resnamef;
	private JButton logout, edit, foodaddb, voucherb;
	private static String id = "a", namea, addressa, phonea, resnamea, vouchera, discounttka, minordertka;

	profileownerD() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(200, 30, 1200, 800);
		// setLocation+setSize
		this.setTitle("owner profile ");
		this.setResizable(false);
		initComponent();
	}

	public void initialize(String id) {
		this.id = id;
	}

	public void initComponent() {
		c = this.getContentPane();
		c.setLayout(null);
		c.setBackground(new Color(61, 200, 255));
		f = new Font("Arial", Font.BOLD, 20);

		title = new JLabel("Your Profile");
		title.setBounds(500, 25, 250, 35);
		title.setFont(new Font("Serif", Font.BOLD, 40));
		title.setForeground(Color.BLACK);
		c.add(title);

		name = new JLabel("Name         :");
		name.setBounds(280, 100, 150, 25);
		name.setFont(f);
		c.add(name);

		namef = new JTextArea();
		namef.setBounds(400, 100, 350, 35);
		namef.setFont(f);
		c.add(namef);

		address = new JLabel("Address    :");
		address.setBounds(280, 150, 150, 25);
		address.setFont(f);
		c.add(address);
		phone = new JLabel("Contact      :");
		phone.setBounds(280, 200, 250, 25);
		phone.setFont(f);
		c.add(phone);

		addressf = new JTextArea();
		addressf.setBounds(400, 150, 350, 35);
		addressf.setFont(f);
		c.add(addressf);
		phonef = new JTextArea();
		phonef.setBounds(400, 200, 350, 35);
		phonef.setFont(f);
		c.add(phonef);

		resname = new JLabel("Restaurant :");
		resname.setBounds(280, 250, 150, 25);
		resname.setFont(f);
		c.add(resname);
		resnamef = new JTextArea();
		resnamef.setBounds(400, 250, 350, 35);
		resnamef.setFont(f);
		c.add(resnamef);

		edit = new JButton("Edit");
		edit.setBounds(400, 300, 150, 45);
		edit.setForeground(Color.BLACK);
		edit.setBackground(Color.getHSBColor(205, 255, 105));

		edit.setFont(f);
		c.add(edit);

		logout = new JButton("Logout");
		logout.setBounds(600, 380, 150, 45);
		logout.setForeground(Color.BLACK);
		logout.setBackground(Color.getHSBColor(205, 255, 105));

		logout.setFont(f);
		c.add(logout);

		foodaddb = new JButton("Add Food");
		foodaddb.setBounds(600, 300, 150, 45);
		foodaddb.setForeground(Color.BLACK);
		foodaddb.setBackground(Color.getHSBColor(205, 255, 105));

		foodaddb.setFont(f);
		c.add(foodaddb);

		voucherb = new JButton("Vouchers");
		voucherb.setBounds(400, 380, 150, 45);
		voucherb.setForeground(Color.BLACK);
		voucherb.setBackground(Color.getHSBColor(205, 255, 105));

		voucherb.setFont(f);
		c.add(voucherb);

		id = Session.ownerId;
String[] p = Session.find("infoowner.txt", id + "all");
resnamea = null;
if (p != null && p.length >= 5) {
	namef.setText(p[1].replace('_', ' '));
	addressf.setText(p[2].replace('_', ' '));
	phonef.setText(p[3]);
	resnamea = p[4];
	resnamef.setText(resnamea.replace('_', ' '));
}
resnamef.setEditable(false);
edit.setText("Save");
edit.addActionListener(e -> { if (p == null || namef.getText().trim().isEmpty() || addressf.getText().trim().isEmpty() || phonef.getText().trim().isEmpty()) { Session.msg("Nothing to save"); return; } p[1] = Session.clean(namef.getText()); p[2] = Session.clean(addressf.getText()); p[3] = Session.clean(phonef.getText()); Session.put("infoowner.txt", p[0], java.util.Arrays.copyOfRange(p, 1, p.length)); Session.msg("Saved"); });
logout.addActionListener(e -> { dispose(); HomeD.start(); });
voucherb.addActionListener(e -> { String[] v = Session.find("voucher.txt", resnamea); Session.msg(v == null || v.length < 4 ? "No voucher yet" : "Code: " + v[1] + "\nDiscount: " + v[2] + " TK\nMinimum order: " + v[3] + " TK"); });

	foodaddb.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (resnamea == null) { Session.msg("No restaurant saved for this account"); return; }
				foodaddD ob = new foodaddD();
				ob.initialize(resnamea);
				ob.foodadd1();
				dispose();

//				
			}
		});

	}

	public static void main(String[] args) {
		profileowner1();
	}

	public static void profileowner1() {
		profileownerD frame = new profileownerD();
		frame.setVisible(true);
	}
}
