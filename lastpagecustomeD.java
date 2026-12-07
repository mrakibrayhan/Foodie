package foodie;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class lastpagecustomeD extends JFrame {
	private Container c;
	private JLabel name, address, ph, board;
	private JTextField namef, addressf, phf;
	private JButton save, next, back;
	private Font f;

	lastpagecustomeD() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 30, 1200, 800);
		setTitle("Online Payment");

		setResizable(false);
		initComponent();
	}

	public void initComponent() {
		c = this.getContentPane();
		c.setLayout(null);

		c.setBackground(new Color(61, 200, 255));

		f = new Font("Arial", Font.BOLD, 20);
		board = new JLabel("Order Information");
		board.setBounds(400, 25, 350, 25);
		board.setFont(new Font("Serif", Font.BOLD, 35));
		board.setForeground(Color.BLACK);
		c.add(board);

		name = new JLabel("Name     :");
		name.setBounds(280, 100, 150, 25);
		name.setFont(new Font("Serif", Font.BOLD, 18));
		name.setForeground(Color.BLACK);
		c.add(name);

		namef = new JTextField();
		namef.setBounds(400, 100, 350, 35);
		namef.setFont(f);
		c.add(namef);

		address = new JLabel("Address :");
		address.setBounds(280, 150, 250, 25);
		address.setFont(new Font("Serif", Font.BOLD, 18));
		address.setForeground(Color.BLACK);
		c.add(address);

		addressf = new JTextField();
		addressf.setBounds(400, 150, 350, 35);
		addressf.setFont(f);
		c.add(addressf);

		ph = new JLabel("Contact     :");
		ph.setBounds(280, 200, 250, 25);
		ph.setFont(new Font("Serif", Font.BOLD, 18));
		ph.setForeground(Color.BLACK);
		c.add(ph);
		phf = new JTextField();
		phf.setBounds(400, 200, 350, 35);
		phf.setFont(f);
		c.add(phf);

		save = new JButton("Save");
		save.setBounds(600, 300, 150, 45);
		save.setForeground(Color.BLACK);
		save.setFont(new Font("Serif", Font.BOLD, 20));
		save.setBackground(Color.getHSBColor(205, 255, 105));
		c.add(save);
		next = new JButton("Next");
		next.setBounds(500, 380, 150, 45);
		next.setForeground(Color.BLACK);
		next.setBackground(Color.getHSBColor(205, 255, 105));
		next.setFont(new Font("Serif", Font.BOLD, 20));
		c.add(next);

		back = new JButton("Back");
		back.setBounds(400, 300, 150, 45);
		back.setForeground(Color.BLACK);
		back.setFont(new Font("Serif", Font.BOLD, 20));
		back.setBackground(Color.getHSBColor(205, 255, 105));
		c.add(back);
	save.addActionListener(e -> { if (namef.getText().trim().isEmpty() || addressf.getText().trim().isEmpty() || phf.getText().trim().isEmpty()) { Session.msg("Fill in all fields"); return; } String info = "Name: " + namef.getText() + "\nAddress: " + addressf.getText() + "\nContact: " + phf.getText() + "\nTotal: " + cartD.totaltk + " TK\nPayment: " + cartD.s + "\nItems:\n" + Session.orderDetails.replace("Items:\n", ""); Session.add("orders.txt", info + "\n"); Session.orderDetails = info; save.setEnabled(false); Session.msg("Order saved"); });
next.addActionListener(e -> { if (save.isEnabled()) { Session.msg("Please save your order first"); return; } dispose(); End.end1(); });
back.addActionListener(e -> { dispose(); cartD.cart1(); });
}

	public static void main(String[] args) {
		lastpagecustomer1();
	}

	public static void lastpagecustomer1() {
		lastpagecustomeD frame = new lastpagecustomeD();
		frame.setVisible(true);
	}
}
