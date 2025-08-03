


	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class AdminPanel extends JFrame {

	    public AdminPanel() {
	        setTitle("Admin Panel - Water Tank System");
	        setSize(500, 300);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

	        JButton refillBtn = new JButton("Start Refill");
	        JButton viewWaterBtn = new JButton("Check Water Level");
	        JButton logsBtn = new JButton("View Refill Logs");
	        JButton scheduleBtn = new JButton("Edit Load Shedding Schedule");
	        JButton logoutBtn = new JButton("Logout");

	        panel.add(refillBtn);
	        panel.add(viewWaterBtn);
	        panel.add(logsBtn);
	        panel.add(scheduleBtn);
	        panel.add(logoutBtn);

	        add(panel);

	        logoutBtn.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                dispose();
	                new LoginWindow(); // return to login
	            }
	        });

	        setVisible(true);
	    }
	}


