import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FortuneTellGUI extends JFrame implements ActionListener {
    private JTextField nameField, dateField, monthField;
    private JComboBox<String> genderComboBox;
    private JButton getHoroscopeButton, aboutButton, futureButton, luckyNumberButton, loveCompatibilityButton, exitButton;
    private JTextArea resultTextArea; // Renamed from resultJTextArea

    private String horoscope;

    public FortuneTellGUI() {
        // Frame settings
        setTitle("Fortune Teller");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Center Panel for user input
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Padding around elements
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name Input
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(new JLabel("Enter your name:"), gbc);
        nameField = new JTextField(10);
        gbc.gridx = 1;
        centerPanel.add(nameField, gbc);

        // Date Input
        gbc.gridx = 0;
        gbc.gridy = 1;
        centerPanel.add(new JLabel("Enter your date of birth (dd):"), gbc);
        dateField = new JTextField(10);
        gbc.gridx = 1;
        centerPanel.add(dateField, gbc);

        // Month Input
        gbc.gridx = 0;
        gbc.gridy = 2;
        centerPanel.add(new JLabel("Enter your month of birth (mm):"), gbc);
        monthField = new JTextField(10);
        gbc.gridx = 1;
        centerPanel.add(monthField, gbc);

        // Gender Input
        gbc.gridx = 0;
        gbc.gridy = 3;
        centerPanel.add(new JLabel("Enter your gender (M/F):"), gbc);
        genderComboBox = new JComboBox<>(new String[]{"M", "F"});
        gbc.gridx = 1;
        centerPanel.add(genderComboBox, gbc);

        // Button for Horoscope Prediction
        getHoroscopeButton = new JButton("Get Horoscope");
        getHoroscopeButton.addActionListener(this);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        centerPanel.add(getHoroscopeButton, gbc);

        // Result Display
        resultTextArea = new JTextArea("Your horoscope will appear here.");
        add(resultTextArea, BorderLayout.NORTH); // Add resultTextArea to the frame

        // Panel for choices
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        aboutButton = new JButton("About Yourself");
        aboutButton.addActionListener(this);
        futureButton = new JButton("Your Future");
        futureButton.addActionListener(this);
        luckyNumberButton = new JButton("Lucky Number");
        luckyNumberButton.addActionListener(this);
        loveCompatibilityButton = new JButton("Love Compatibility");
        loveCompatibilityButton.addActionListener(this);
        exitButton = new JButton("Exit");
        exitButton.addActionListener(this);

        // Add buttons to the panel
        buttonPanel.add(aboutButton);
        buttonPanel.add(futureButton);
        buttonPanel.add(luckyNumberButton);
        buttonPanel.add(loveCompatibilityButton);
        buttonPanel.add(exitButton);

        // Add panels to the frame
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Center the frame
        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == getHoroscopeButton) {
            try {
                String name = nameField.getText();
                int date = Integer.parseInt(dateField.getText());
                int month = Integer.parseInt(monthField.getText());
                horoscope = getHoroscope(date, month);
                resultTextArea.setText("Welcome, " + name + "! Your horoscope is: " + horoscope);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid date and month.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == aboutButton) {
            resultTextArea.setText("About yourself: " + getAboutYourself(horoscope));
        } else if (e.getSource() == futureButton) {
            resultTextArea.setText("Your future: " + getAboutFuture(horoscope));
        } else if (e.getSource() == luckyNumberButton) {
 resultTextArea.setText("Lucky number: " + getLuckyNumber(horoscope));
        } else if (e.getSource() == loveCompatibilityButton) {
            resultTextArea.setText("Love life: " + getAboutLovelife(horoscope));
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

 private static String getHoroscope(int date, int month) {
    String horoscope = "";
    if ((month == 1 && date >= 20) || (month == 2 && date <= 18)) {
        horoscope = "Aquarius";
    } else if ((month == 2 && date >= 19) || (month == 3 && date <= 20)) {
        horoscope = "Pisces";
    } else if ((month == 3 && date >= 21) || (month == 4 && date <= 19)) {
        horoscope = "Aries";
    } else if ((month == 4 && date >= 20) || (month == 5 && date <= 20)) {
        horoscope = "Taurus";
    } else if ((month == 5 && date >= 21) || (month == 6 && date <= 20)) {
        horoscope = "Gemini";
    } else if ((month == 6 && date >= 21) || (month == 7 && date <= 22)) {
        horoscope = "Cancer";
    } else if ((month == 7 && date >= 23) || (month == 8 && date <= 22)) {
        horoscope = "Leo";
    } else if ((month == 8 && date >= 23) || (month == 9 && date <= 22)) {
        horoscope = "Virgo";
    } else if ((month == 9 && date >= 23) || (month == 10 && date <= 22)) {
        horoscope = "Libra";
    } else if ((month == 10 && date >= 23) || (month == 11 && date <= 21)) {
        horoscope = "Scorpio";
    } else if ((month == 11 && date >= 22) || (month == 12 && date <= 21)) {
        horoscope = "Sagittarius";
    } else if ((month == 12 && date >= 22) || (month == 1 && date <= 19)) {
        horoscope = "Capricorn";
    }
    return horoscope;
}
    

private static String getAboutYourself(String horoscope) {
    String aboutYourself = "";
    String[] details = new String[0];
    
    if (horoscope.equals("Aries")) {
        details = new String[] {
            "\nNo filter",
            "\nGets angry, then forgets why they were angry",
            "\nThinks everything is a game they can win",
            "\nWill do anything on a dare",
            "\nEasily bored",
            "\nAt their core, Aries do things their own way. They are unafraid of conflict, highly competitive, and honest. They throw themselves at the world eagerly and without fear."
        };
    } else if (horoscope.equals("Taurus")) {
        details = new String[] {
            "\nJust wants to cuddle",
            "\nHomebody",
            "\nAll or nothing, no in-between",
            "\nWears the same outfit everyday",
            "\nHates big changes",
            "\nTauruses are oriented around the physical world. They tend to be grounded and logical. They love routine and they’re committed to their own comfort. They like to be in control. They’re patient and steady, and their materialism is an extension of their pursuit of stability.",
            "\nThey can be stubborn, bull-headed, and set in their ways, but they are also great listeners and very dependable."
        };
    } else if (horoscope.equals("Gemini")) {
        details = new String[] {
            "\nIf someone’s bluffing, they’ll be the first to notice. They are great communicators because they tend to be very responsive and sensitive listeners.",
            "\nGeminis are versatile, comfortable being both introverts and extroverts.",
            "\nGeminis are afraid of being alone. This is why they tend to have large social circles and always have a companion."
        };
    } else if (horoscope.equals("Cancer")) {
        details = new String[] {
            "\nSensitive",
            "\nSeeks comfort",
            "\nForgives but never forgets",
            "\nOnly has one boundary, but it is very firm",
            "\nTakes on other people's problems",
            "\nCancers like to know what is expected. They tend to be less experimental than others."
        };
    } else if (horoscope.equals("Leo")) {
        details = new String[] {
            "\nLeos are bold, warm, and loving.",
            "\nLeos inject ambition into everything they do. They are ruled by the heart.",
            "\nWhen they are hurting, it shows. They will use their anger as a protective wall to shield their vulnerabilities."
        };
    } else if (horoscope.equals("Virgo")) {
        details = new String[] {
            "\nNeeds to feel useful",
            "\nHas a quick fix for everything",
            "\nJudgmental, but with good intentions",
            "\nExceptional spatial awareness",
            "\nA million ideas per second",
            "\nIt’s true that Virgos are very particular, but that doesn’t necessarily mean that they keep neat spaces."
        };
    } else if (horoscope.equals("Libra")) {
        details = new String[] {
            "\nHates being alone",
            "\nReally good aesthetics",
            "\nConflict avoidant",
            "\nSees every side",
            "\nProne to fantasy",
            "\nCan't make decisions"
        };
    } else if (horoscope.equals("Scorpio")) {
        details = new String[] {
            "\nOK with uncomfortable silence",
            "\nCan't be sure if they're serious or joking",
            "\nEyes that look into your soul",
            "\nScorpios socialize from behind a double-sided mirror, always scanning, reading you while you can only see your own reflection",
            "\nDespite their ability to be popular, there’s something very lonely about Scorpios."
        };
    } else if (horoscope.equals("Sagittarius")) {
        details = new String[] {
            "\nForms opinions off of pure emotion",
            "\nObsessed with self-improvement",
            "\nFriendliest person at the party",
            "\nSagittarians are explorers. They are both the fearless adventurers and the jaded critics."
        };
    } else if (horoscope.equals("Capricorn")) {
        details = new String[] {
            "\nThe responsible friend",
            "\nMotivated by duty",
            "\nTakes a while to warm up to people",
            "\nRepresses any emotion that gets in the way of success",
            "\nCapricorns are constantly competing with themselves."
        };
    } else if (horoscope.equals("Aquarius")) {
        details = new String[] {
            "\nNo feelings, just concepts",
            "\nActually believes in conspiracy theories",
            "\nMore in love with humanity as a whole than individuals",
            "\nAlways feels like an outcast",
            "\nFetishizes personal freedom"
        };
    } else if (horoscope.equals("Pisces")) {
        details = new String[] {
            "\nSomehow both 5 and 50 years old at once",
            "\nThinks everything is a sign",
            "\nCan't remember if they dreamt it or it actually happened",
            "\nExcessively romantic",
            "\nProne to fantasy",
            "\nNo boundaries"
        };
    }
    
    for (String s : details) {
        aboutYourself += s + "\n";
    }
    return aboutYourself;
}

private static String getAboutLovelife(String horoscope) {
    String aboutLovelife = "";
    String[] details = new String[0];
    
    if (horoscope.equals("Aries")) {
        details = new String[] {
            "\nAries in love are passionate and intense.",
            "\nThey prefer a partner who can keep up with their energetic nature.",
            "\nAries are known for their straightforwardness in relationships.",
            "\nThey fall in love quickly but may lose interest just as fast if things become mundane."
        };
    } else if (horoscope.equals("Taurus")) {
        details = new String[] {
            "\nTaurus loves deeply and is very loyal.",
            "\nThey seek stability and long-term commitment in relationships.",
            "\nTauruses appreciate physical affection and romance.",
            "\nThey may take time to open up, but once they do, they are incredibly devoted."
        };
    } else if (horoscope.equals("Gemini")) {
        details = new String[] {
            "\nGeminis are charming and flirtatious in love.",
            "\nThey are drawn to intellectual conversations and need mental stimulation from their partner.",
            "\nGeminis can be inconsistent and hard to pin down in a relationship.",
            "\nThey crave a partner who understands their need for freedom and variety."
        };
    } else if (horoscope.equals("Cancer")) {
        details = new String[] {
            "\nCancer is all about emotional connection in love.",
            "\nThey seek a deep bond and are highly nurturing toward their partner.",
            "\nCancers can be sensitive and need reassurance in their relationships.",
            "\nThey are most comfortable with a partner who shares their desire for a home and family."
        };
    } else if (horoscope.equals("Leo")) {
        details = new String[] {
            "\nLeos love being the center of attention, even in their relationships.",
            "\nThey are romantic and generous with their affection.",
            "\nLeos need a partner who appreciates their boldness and is not afraid to show love publicly.",
            "\nThey can be dramatic in love but are fiercely loyal once they commit."
        };
    } else if (horoscope.equals("Virgo")) {
        details = new String[] {
            "\nVirgos are cautious when it comes to love, often taking time to fully trust their partner.",
            "\nThey value communication and honesty in relationships.",
            "\nVirgos are supportive and will go out of their way to help their loved ones.",
            "\nThey may struggle with expressing their feelings but show love through acts of service."
        };
    } else if (horoscope.equals("Libra")) {
        details = new String[] {
            "\nLibras are natural romantics and enjoy creating a balanced relationship.",
            "\nThey seek harmony and will often avoid conflict in their love life.",
            "\nLibras are drawn to beauty and appreciate a partner who values aesthetics.",
            "\nThey can be indecisive about their feelings but are charming and affectionate partners."
        };
    } else if (horoscope.equals("Scorpio")) {
        details = new String[] {
            "\nScorpios are intense and passionate lovers.",
            "\nThey crave deep emotional connections and are very loyal.",
            "\nScorpios can be secretive and take time to fully trust their partner.",
            "\nThey are known for their magnetic attraction and can be very protective in love."
        };
    } else if (horoscope.equals("Sagittarius")) {
        details = new String[] {
            "\nSagittarians are adventurous and love the thrill of new experiences in relationships.",
            "\nThey seek a partner who can keep up with their wanderlust and spontaneity.",
            "\nSagittarians value honesty and freedom in their love life.",
            "\nThey may struggle with commitment but are always honest about their intentions."
        };
    } else if (horoscope.equals("Capricorn")) {
        details = new String[] {
            "\nCapricorns are serious and practical in their approach to love.",
            "\nThey seek stability and are willing to put in the work for a lasting relationship.",
            "\nCapricorns can be reserved but are deeply loyal once they open up.",
            "\nThey value a partner who shares their ambition and long-term vision."
        };
    } else if (horoscope.equals("Aquarius")) {
        details = new String[] {
            "\nAquarians are unconventional lovers, valuing freedom and independence.",
            "\nThey seek a partner who understands their need for personal space.",
            "\nAquarians are intellectual and appreciate deep conversations with their partner.",
            "\nThey may seem detached at times but are deeply caring once they connect with someone."
        };
    } else if (horoscope.equals("Pisces")) {
        details = new String[] {
            "\nPisces are dreamy and romantic in love.",
            "\nThey seek a soulful connection and are highly empathetic partners.",
            "\nPisces can be idealistic and may struggle with reality in relationships.",
            "\nThey are nurturing and will go to great lengths to make their partner feel loved."
        };
    }
    
    for (String s : details) {
        aboutLovelife += s + "\n";
    }
    return aboutLovelife;
}
private static String getAboutFuture(String horoscope) {
    String aboutFuture = "";
    String[] details = new String[0];
    
    if (horoscope.equals("Aries")) {
        details = new String[] {
            "\nAries are pioneers and are always looking toward new beginnings.",
            "\nThey tend to embrace change and are often excited about what lies ahead.",
            "\nAries may sometimes rush into things without planning but are generally optimistic.",
            "\nTheir future is filled with opportunities as long as they channel their energy effectively."
        };
    } else if (horoscope.equals("Taurus")) {
        details = new String[] {
            "\nTauruses are focused on building a stable and secure future.",
            "\nThey are patient and methodical, which often leads to lasting success.",
            "\nTauruses may resist sudden changes, preferring a steady approach to life.",
            "\nTheir future looks bright as they work towards their goals with persistence."
        };
    } else if (horoscope.equals("Gemini")) {
        details = new String[] {
            "\nGeminis are adaptable and thrive on change, making their future full of possibilities.",
            "\nThey are always learning and seeking new experiences.",
            "\nTheir future may involve multiple paths, and they often embrace uncertainty.",
            "\nGeminis should focus on commitment to see long-term success."
        };
    } else if (horoscope.equals("Cancer")) {
        details = new String[] {
            "\nCancers are driven by their emotions and intuition, guiding them toward a nurturing future.",
            "\nThey seek strong connections and build a future around family and home.",
            "\nCancers may need to overcome fears of change to fully embrace new opportunities.",
            "\nTheir future is bright if they trust their instincts and embrace vulnerability."
        };
    } else if (horoscope.equals("Leo")) {
        details = new String[] {
            "\nLeos are ambitious and optimistic about their future.",
            "\nThey are natural leaders who will likely find success in their pursuits.",
            "\nLeos need to balance their desire for recognition with teamwork.",
            "\nTheir future is filled with potential as they inspire others."
        };
    } else if (horoscope.equals("Virgo")) {
        details = new String[] {
            "\nVirgos plan meticulously for their future, ensuring they are prepared for challenges.",
            "\nThey are practical and grounded, making sound decisions based on analysis.",
            "\nVirgos should embrace flexibility to allow for unforeseen opportunities.",
            "\nTheir future is likely to be successful through careful planning."
        };
    } else if (horoscope.equals("Libra")) {
        details = new String[] {
            "\nLibras seek balance and harmony, making their future focus on collaboration and relationships.",
            "\nThey are diplomatic and often find success in partnerships.",
            "\nLibras should work on decision-making skills to avoid indecision in their future.",
            "\nTheir future is bright if they learn to trust their intuition."
        };
    } else if (horoscope.equals("Scorpio")) {
        details = new String[] {
            "\nScorpios are intense and driven, which can lead them to a powerful future.",
            "\nThey are strategic and often excel in overcoming challenges.",
            "\nScorpios may need to let go of grudges to fully embrace their potential.",
            "\nTheir future is rich with depth and transformation."
        };
    } else if (horoscope.equals("Sagittarius")) {
        details = new String[] {
            "\nSagittarians are optimistic adventurers, always looking to explore new horizons.",
            "\nThey embrace change and are often excited about the future.",
            "\nSagittarians should focus on grounding their dreams into reality.",
            "\nTheir future is full of exciting adventures and growth opportunities."
        };
    } else if (horoscope.equals("Capricorn")) {
        details = new String[] {
            "\nCapricorns are hardworking and determined, leading to a successful future.",
            "\nThey have clear goals and are willing to put in the effort to achieve them.",
            "\nCapricorns may need to balance their ambition with relaxation to avoid burnout.",
            "\nTheir future is promising as they steadily climb towards their aspirations."
        };
    } else if (horoscope.equals("Aquarius")) {
        details = new String[] {
            "\nAquarians are innovative thinkers, often envisioning a future of possibilities.",
            "\nThey are drawn to humanitarian efforts and seek to make a difference.",
            "\nAquarians should focus on collaboration to bring their ideas to fruition.",
            "\nTheir future is bright as they pave the way for new concepts and change."
        };
    } else if (horoscope.equals("Pisces")) {
        details = new String[] {
            "\nPisces are dreamers and often have a unique vision for their future.",
            "\nThey are intuitive and can sense opportunities that align with their dreams.",
            "\nPisces should take practical steps to manifest their aspirations.",
            "\nTheir future is full of creativity and emotional depth."
        };
    }
    
    for (String s : details) {
        aboutFuture += s + "\n";
    }
    return aboutFuture;
}
private static String getLuckyNumber(String horoscope) {
    String luckyNumber = "";
    
    switch (horoscope) {
        case "Aries":
            luckyNumber = "Lucky Number: 1";
            break;
        case "Taurus":
            luckyNumber = "Lucky Number: 6";
            break;
        case "Gemini":
            luckyNumber = "Lucky Number: 5";
            break;
        case "Cancer":
            luckyNumber = "Lucky Number: 2";
            break;
        case "Leo":
            luckyNumber = "Lucky Number: 8";
            break;
        case "Virgo":
            luckyNumber = "Lucky Number: 3";
            break;
        case "Libra":
            luckyNumber = "Lucky Number: 7";
            break;
        case "Scorpio":
            luckyNumber = "Lucky Number: 9";
            break;
        case "Sagittarius":
            luckyNumber = "Lucky Number: 4";
            break;
        case "Capricorn":
            luckyNumber = "Lucky Number: 10";
            break;
        case "Aquarius":
            luckyNumber = "Lucky Number: 11";
            break;
        case "Pisces":
            luckyNumber = "Lucky Number: 12";
            break;
        default:
            luckyNumber = "Unknown Horoscope";
            break;
    }
    
    return luckyNumber;
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        FortuneTellGUI gui = new FortuneTellGUI();
        gui.setVisible(true);
    });
}
}
