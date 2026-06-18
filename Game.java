import javax.swing.*;// Imports: JFrame, JButton, JLabel
import java.awt.event.*;// Imports: layouts, fonts, colors
import java.awt.*;// Imports: ActionListeners that capture the button clicks
import java.util.Random;// Helps generate the random int for the dice
import java.awt.event.MouseAdapter;// so I can click the textlabel dice
import java.awt.event.MouseEvent;// so I can click the textlabel dice

/*67*/

public class Game implements ActionListener {
    JFrame frame;
    JPanel contentPane;
    JLabel player1Label;
    ScoreBoard board;
    JTextField p1Dice1, p1Dice2, p1Dice3, p1Dice4, p1Dice5;
    JButton rollButton;
    JTextField p2Dice1, p2Dice2, p2Dice3, p2Dice4, p2Dice5;
    JLabel player2Label;
    
    

    public Game() {
        //Create and set up the frame
        frame = new JFrame("Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the plane
        contentPane = new JPanel();
        contentPane.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        
        //Add content pane to frame
        frame.setContentPane(contentPane);
        
        //player 1's label
        player1Label = new JLabel("Player 1:");
        contentPane.add(player1Label);
        
        //creating all 5 dice for player 1
        p1Dice1 = new JTextField(3);
        p1Dice1.setEditable(false);
        p1Dice1.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p1Dice1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p1Dice1.getBackground() == Color.WHITE) {
                    p1Dice1.setBackground(Color.BLUE);
                } else {
                    p1Dice1.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p1Dice1);
        
        p1Dice2 = new JTextField(3);
        p1Dice2.setEditable(false);
        p1Dice2.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p1Dice2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p1Dice2.getBackground() == Color.WHITE) {
                    p1Dice2.setBackground(Color.BLUE);
                } else {
                    p1Dice2.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p1Dice2);
        
        p1Dice3 = new JTextField(3);
        p1Dice3.setEditable(false);
        p1Dice3.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p1Dice3.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p1Dice3.getBackground() == Color.WHITE) {
                    p1Dice3.setBackground(Color.BLUE);
                } else {
                    p1Dice3.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p1Dice3);
        
        p1Dice4 = new JTextField(3);
        p1Dice4.setEditable(false);
        p1Dice4.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p1Dice4.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p1Dice4.getBackground() == Color.WHITE) {
                    p1Dice4.setBackground(Color.BLUE);
                } else {
                    p1Dice4.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p1Dice4);
        
        p1Dice5 = new JTextField(3);
        p1Dice5.setEditable(false);
        p1Dice5.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p1Dice5.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p1Dice5.getBackground() == Color.WHITE) {
                    p1Dice5.setBackground(Color.BLUE);
                } else {
                    p1Dice5.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p1Dice5);
        
        //creating the roll button
        rollButton = new JButton("Roll");
        rollButton.setPreferredSize(new Dimension(300, 30));
        rollButton.setActionCommand("Roll");
        rollButton.addActionListener(this);
        contentPane.add(rollButton);
        
        //player 2's label
        player2Label = new JLabel("Player 2:");
        contentPane.add(player2Label);
        
        //creating all 5 dice for player 1
        p2Dice1 = new JTextField(3);
        p2Dice1.setEditable(false);
        p2Dice1.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p2Dice1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p2Dice1.getBackground() == Color.WHITE) {
                    p2Dice1.setBackground(Color.BLUE);
                } else {
                    p2Dice1.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p2Dice1);
        
        p2Dice2 = new JTextField(3);
        p2Dice2.setEditable(false);
        p2Dice2.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p2Dice2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p2Dice2.getBackground() == Color.WHITE) {
                    p2Dice2.setBackground(Color.BLUE);
                } else {
                    p2Dice2.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p2Dice2);
        
        p2Dice3 = new JTextField(3);
        p2Dice3.setEditable(false);
        p2Dice3.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p2Dice3.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p2Dice3.getBackground() == Color.WHITE) {
                    p2Dice3.setBackground(Color.BLUE);
                } else {
                    p2Dice3.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p2Dice3);
        
        p2Dice4 = new JTextField(3);
        p2Dice4.setEditable(false);
        p2Dice4.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p2Dice4.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p2Dice4.getBackground() == Color.WHITE) {
                    p2Dice4.setBackground(Color.BLUE);
                } else {
                    p2Dice4.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p2Dice4);
        
        p2Dice5 = new JTextField(3);
        p2Dice5.setEditable(false);
        p2Dice5.setBackground(Color.WHITE);
        // tells computer to wait and "listen" for a mouse click and then changes it to blue if true
        p2Dice5.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (p2Dice5.getBackground() == Color.WHITE) {
                    p2Dice5.setBackground(Color.BLUE);
                } else {
                    p2Dice5.setBackground(Color.WHITE);
                }
            }
        });
        contentPane.add(p2Dice5);
        
        //Size and then display the frame
        frame.setSize(400, 150);
        frame.setVisible(true);
    }

    Boolean player1 = true;
    int count = 0;

    /*Handle button click action event pre: Action event is Hide or Show post: Clicked button has different text, and label displays message depending on when the button was clicked */
    public void actionPerformed(ActionEvent event) {
        String eventName = event.getActionCommand();
        Random rand = new Random();
        if(eventName.equals("Roll")){
            // Stop rolling if they already reached 3 rolls and haven't saved a score yet
            if (count >= 3) {
                return;
            }
            
            count++;
            if(player1){
                if (count == 1) {
                    p2Dice1.setText("");
                    p2Dice1.setBackground(Color.WHITE);
                    p2Dice2.setText("");
                    p2Dice2.setBackground(Color.WHITE);
                    p2Dice3.setText("");
                    p2Dice3.setBackground(Color.WHITE);
                    p2Dice4.setText("");
                    p2Dice4.setBackground(Color.WHITE);
                    p2Dice5.setText("");
                    p2Dice5.setBackground(Color.WHITE);
                }
                if (p1Dice1.getBackground() == Color.WHITE){
                    p1Dice1.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p1Dice2.getBackground() == Color.WHITE){
                    p1Dice2.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p1Dice3.getBackground() == Color.WHITE){
                    p1Dice3.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p1Dice4.getBackground() == Color.WHITE){
                    p1Dice4.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p1Dice5.getBackground() == Color.WHITE){
                    p1Dice5.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if(count == 3){
                    p1Dice1.setBackground(Color.WHITE);
                    p1Dice2.setBackground(Color.WHITE);
                    p1Dice3.setBackground(Color.WHITE);
                    p1Dice4.setBackground(Color.WHITE);
                    p1Dice5.setBackground(Color.WHITE);
                    // Turn-switching logic removed from here so you have time to click!
                }
            } else {
                if (count == 1) {
                    p1Dice1.setText("");
                    p1Dice1.setBackground(Color.WHITE);
                    p1Dice2.setText("");
                    p1Dice2.setBackground(Color.WHITE);
                    p1Dice3.setText("");
                    p1Dice3.setBackground(Color.WHITE);
                    p1Dice4.setText("");
                    p1Dice4.setBackground(Color.WHITE);
                    p1Dice5.setText("");
                    p1Dice5.setBackground(Color.WHITE);
                }
                if (p2Dice1.getBackground() == Color.WHITE) {
                    p2Dice1.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p2Dice2.getBackground() == Color.WHITE) {
                    p2Dice2.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p2Dice3.getBackground() == Color.WHITE) {
                    p2Dice3.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p2Dice4.getBackground() == Color.WHITE) {
                    p2Dice4.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if (p2Dice5.getBackground() == Color.WHITE) {
                    p2Dice5.setText(String.valueOf(rand.nextInt(6) + 1));
                }
                if(count == 3){
                    p2Dice1.setBackground(Color.WHITE);
                    p2Dice2.setBackground(Color.WHITE);
                    p2Dice3.setBackground(Color.WHITE);
                    p2Dice4.setBackground(Color.WHITE);
                    p2Dice5.setBackground(Color.WHITE);
                    // Turn-switching logic removed from here so you have time to click!
                }
            }
            
            //checks if dice are rolled, takes players 4 dices, calculates 1-6 totals and chance for categorys
            try {
                if (!p1Dice1.getText().equals("") || !p2Dice1.getText().equals("")) {
                    int holdNum1 = 0, holdNum2 = 0, holdNum3 = 0, holdNum4 = 0, holdNum5 = 0;
                    if (player1 == true) {
                        holdNum1 = Integer.parseInt(p1Dice1.getText());
                        holdNum2 = Integer.parseInt(p1Dice2.getText());
                        holdNum3 = Integer.parseInt(p1Dice3.getText());
                        holdNum4 = Integer.parseInt(p1Dice4.getText());
                        holdNum5 = Integer.parseInt(p1Dice5.getText());
                    } else {
                        holdNum1 = Integer.parseInt(p2Dice1.getText());
                        holdNum2 = Integer.parseInt(p2Dice2.getText());
                        holdNum3 = Integer.parseInt(p2Dice3.getText());
                        holdNum4 = Integer.parseInt(p2Dice4.getText());
                        holdNum5 = Integer.parseInt(p2Dice5.getText());
                    }
                    
                    int onesScore = 0, twosScore = 0, threesScore = 0, foursScore = 0, fivesScore = 0, sixesScore = 0;
                    
                    if (holdNum1 == 1) onesScore += 1; if (holdNum1 == 2) twosScore += 2; if (holdNum1 == 3) threesScore += 3;
                    if (holdNum1 == 4) foursScore += 4; if (holdNum1 == 5) fivesScore += 5; if (holdNum1 == 6) sixesScore += 6;
                    
                    if (holdNum2 == 1) onesScore += 1; if (holdNum2 == 2) twosScore += 2; if (holdNum2 == 3) threesScore += 3;
                    if (holdNum2 == 4) foursScore += 4; if (holdNum2 == 5) fivesScore += 5; if (holdNum2 == 6) sixesScore += 6;
                    
                    if (holdNum3 == 1) onesScore += 1; if (holdNum3 == 2) twosScore += 2; if (holdNum3 == 3) threesScore += 3;
                    if (holdNum3 == 4) foursScore += 4; if (holdNum3 == 5) fivesScore += 5; if (holdNum3 == 6) sixesScore += 6;
                    
                    if (holdNum4 == 1) onesScore += 1; if (holdNum4 == 2) twosScore += 2; if (holdNum4 == 3) threesScore += 3;
                    if (holdNum4 == 4) foursScore += 4; if (holdNum4 == 5) fivesScore += 5; if (holdNum4 == 6) sixesScore += 6;
                    
                    if (holdNum5 == 1) onesScore += 1; if (holdNum5 == 2) twosScore += 2; if (holdNum5 == 3) threesScore += 3;
                    if (holdNum5 == 4) foursScore += 4; if (holdNum5 == 5) fivesScore += 5; if (holdNum5 == 6) sixesScore += 6;
                    
                    int chanceScore = holdNum1 + holdNum2 + holdNum3 + holdNum4 + holdNum5;
                    
                    //calculates the scores for the rest of the categories
                    int threeKindScore = 0;
                    int fourKindScore = 0;
                    int fullHouseScore = 0;
                    int smStraightScore = 0;
                    int lgStraightScore = 0;
                    int yahtzeeScore = 0;
        
                    int c1 = 0; int c2 = 0; int c3 = 0; int c4 = 0; int c5 = 0; int c6 = 0;
                    if (holdNum1 == 1) c1++; if (holdNum1 == 2) c2++; if (holdNum1 == 3) c3++; if (holdNum1 == 4) c4++; if (holdNum1 == 5) c5++; if (holdNum1 == 6) c6++;
                    if (holdNum2 == 1) c1++; if (holdNum2 == 2) c2++; if (holdNum2 == 3) c3++; if (holdNum2 == 4) c4++; if (holdNum2 == 5) c5++; if (holdNum2 == 6) c6++;
                    if (holdNum3 == 1) c1++; if (holdNum3 == 2) c2++; if (holdNum3 == 3) c3++; if (holdNum3 == 4) c4++; if (holdNum3 == 5) c5++; if (holdNum3 == 6) c6++;
                    if (holdNum4 == 1) c1++; if (holdNum4 == 2) c2++; if (holdNum4 == 3) c3++; if (holdNum4 == 4) c4++; if (holdNum4 == 5) c5++; if (holdNum4 == 6) c6++;
                    if (holdNum5 == 1) c1++; if (holdNum5 == 2) c2++; if (holdNum5 == 3) c3++; if (holdNum5 == 4) c4++; if (holdNum5 == 5) c5++; if (holdNum5 == 6) c6++;
        
                    if (c1 >= 3 || c2 >= 3 || c3 >= 3 || c4 >= 3 || c5 >= 3 || c6 >= 3) {
                        threeKindScore = chanceScore;
                    }
                    if (c1 >= 4 || c2 >= 4 || c3 >= 4 || c4 >= 4 || c5 >= 4 || c6 >= 4) {
                        fourKindScore = chanceScore;
                    }
                    if ((c1 == 3||c2 == 3||c3 == 3||c4 == 3||c5 == 3||c6 == 3) && (c1 == 2||c2 == 2||c3 == 2||c4 == 2||c5 == 2||c6 == 2)) {
                        fullHouseScore = 25;
                    }
                    if ((c1 >= 1 && c2 >= 1 && c3 >= 1 && c4 >= 1) || (c2 >= 1 && c3 >= 1 && c4 >= 1 && c5 >= 1) || (c3 >= 1 && c4 >= 1 && c5 >= 1 && c6 >= 1)) {
                        smStraightScore = 30;
                    }
                    if ((c1>=1 && c2 >= 1 && c3 >= 1 && c4 >= 1 && c5 >=1 ) || (c2 >= 1 && c3 >= 1 && c4 >= 1 && c5 >= 1 && c6 >= 1)) {
                        lgStraightScore = 40;
                    }
                    if (c1 == 5 || c2 == 5 || c3 == 5 || c4 == 5 || c5 == 5 || c6 == 5) {
                        yahtzeeScore = 50;
                    }
                    
                    if (player1 == true) {
                        if (board.p1Ones.getBackground() != Color.LIGHT_GRAY) board.p1Ones.setText(String.valueOf(onesScore));
                        if (board.p1Twos.getBackground() != Color.LIGHT_GRAY) board.p1Twos.setText(String.valueOf(twosScore));
                        if (board.p1Threes.getBackground() != Color.LIGHT_GRAY) board.p1Threes.setText(String.valueOf(threesScore));
                        if (board.p1Fours.getBackground() != Color.LIGHT_GRAY) board.p1Fours.setText(String.valueOf(foursScore));
                        if (board.p1Fives.getBackground() != Color.LIGHT_GRAY) board.p1Fives.setText(String.valueOf(fivesScore));
                        if (board.p1Sixes.getBackground() != Color.LIGHT_GRAY) board.p1Sixes.setText(String.valueOf(sixesScore));
                        if (board.p1Chance.getBackground() != Color.LIGHT_GRAY) board.p1Chance.setText(String.valueOf(chanceScore));
                        if (board.p1ThreeKind.getBackground() != Color.LIGHT_GRAY) board.p1ThreeKind.setText(String.valueOf(threeKindScore));
                        if (board.p1FourKind.getBackground() != Color.LIGHT_GRAY) board.p1FourKind.setText(String.valueOf(fourKindScore));
                        if (board.p1FullHouse.getBackground() != Color.LIGHT_GRAY) board.p1FullHouse.setText(String.valueOf(fullHouseScore));
                        if (board.p1SmStraight.getBackground() != Color.LIGHT_GRAY) board.p1SmStraight.setText(String.valueOf(smStraightScore));
                        if (board.p1LgStraight.getBackground() != Color.LIGHT_GRAY) board.p1LgStraight.setText(String.valueOf(lgStraightScore));
                        if (board.p1Yahtzee.getBackground() != Color.LIGHT_GRAY) board.p1Yahtzee.setText(String.valueOf(yahtzeeScore));
                    } else {
                        if (board.p2Ones.getBackground() != Color.LIGHT_GRAY) board.p2Ones.setText(String.valueOf(onesScore));
                        if (board.p2Twos.getBackground() != Color.LIGHT_GRAY) board.p2Twos.setText(String.valueOf(twosScore));
                        if (board.p2Threes.getBackground() != Color.LIGHT_GRAY) board.p2Threes.setText(String.valueOf(threesScore));
                        if (board.p2Fours.getBackground() != Color.LIGHT_GRAY) board.p2Fours.setText(String.valueOf(foursScore));
                        if (board.p2Fives.getBackground() != Color.LIGHT_GRAY) board.p2Fives.setText(String.valueOf(fivesScore));
                        if (board.p2Sixes.getBackground() != Color.LIGHT_GRAY) board.p2Sixes.setText(String.valueOf(sixesScore));
                        if (board.p2Chance.getBackground() != Color.LIGHT_GRAY) board.p2Chance.setText(String.valueOf(chanceScore));
                        if (board.p2ThreeKind.getBackground() != Color.LIGHT_GRAY) board.p2ThreeKind.setText(String.valueOf(threeKindScore));
                        if (board.p2FourKind.getBackground() != Color.LIGHT_GRAY) board.p2FourKind.setText(String.valueOf(fourKindScore));
                        if (board.p2FullHouse.getBackground() != Color.LIGHT_GRAY) board.p2FullHouse.setText(String.valueOf(fullHouseScore));
                        if (board.p2SmStraight.getBackground() != Color.LIGHT_GRAY) board.p2SmStraight.setText(String.valueOf(smStraightScore));
                        if (board.p2LgStraight.getBackground() != Color.LIGHT_GRAY) board.p2LgStraight.setText(String.valueOf(lgStraightScore));
                        if (board.p2Yahtzee.getBackground() != Color.LIGHT_GRAY) board.p2Yahtzee.setText(String.valueOf(yahtzeeScore));
                    }
                }
            } catch (Exception ex) {
                //catches any exceptions and runs the code regardless
            }
        }
    }


    //create and show the GUI
    public static void runGUI() {
        JFrame.setDefaultLookAndFeelDecorated(true);
        Game game = new Game();
        game.board = new ScoreBoard();
        game.board.startup(game);
    }

    // Main entry point required to execute the Java application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                runGUI();
            }
        });
    }
}