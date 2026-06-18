import javax.swing.*; 
import java.awt.event.*; 
import java.awt.*; 

public class ScoreBoard { 
    JFrame scoreFrame;
    JPanel scoreBoardPane;
    
    // Player 1 var for 2nd and 3rd columns
    JTextField p1Ones, p1Twos, p1Threes, p1Fours, p1Fives, p1Sixes, p1Sum, p1Bonus, p1ThreeKind, p1FourKind, p1FullHouse, p1SmStraight, p1LgStraight, p1Chance, p1Yahtzee, p1Total;
    
    // Player 2 var for 2nd and 3rd columns
    JTextField p2Ones, p2Twos, p2Threes, p2Fours, p2Fives, p2Sixes, p2Sum, p2Bonus, p2ThreeKind, p2FourKind, p2FullHouse, p2SmStraight, p2LgStraight, p2Chance, p2Yahtzee, p2Total;

    public ScoreBoard() { 
        //Create and set up the plane
        scoreFrame = new JFrame("Score Board");
        scoreFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        scoreBoardPane = new JPanel(); 
        scoreBoardPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        scoreBoardPane.setLayout(new GridLayout(17, 3, 5, 5));
        // Row 1
        scoreBoardPane.add(new JLabel(""));
        scoreBoardPane.add(new JLabel("Player 1"));
        scoreBoardPane.add(new JLabel("Player 2"));
        
        // Row 2
        scoreBoardPane.add(new JLabel("Ones"));
        p1Ones = new JTextField(3);
        scoreBoardPane.add(p1Ones);
        p2Ones = new JTextField(3);
        scoreBoardPane.add(p2Ones);

        // Row 3
        scoreBoardPane.add(new JLabel("Twos"));
        p1Twos = new JTextField(3);
        scoreBoardPane.add(p1Twos);
        p2Twos = new JTextField(3);
        scoreBoardPane.add(p2Twos);
        
        //Row 4
        scoreBoardPane.add(new JLabel("Threes"));
        p1Threes = new JTextField(3);
        scoreBoardPane.add(p1Threes);
        p2Threes = new JTextField(3);
        scoreBoardPane.add(p2Threes);
        
        //Row 5
        scoreBoardPane.add(new JLabel("Fours"));
        p1Fours = new JTextField(3);
        scoreBoardPane.add(p1Fours);
        p2Fours = new JTextField(3);
        scoreBoardPane.add(p2Fours);
        
        //Row 6
        scoreBoardPane.add(new JLabel("Fives"));
        p1Fives = new JTextField(3);
        scoreBoardPane.add(p1Fives);
        p2Fives = new JTextField(3);
        scoreBoardPane.add(p2Fives);
        
        //Row 7
        scoreBoardPane.add(new JLabel("Sixes"));
        p1Sixes = new JTextField(3);
        scoreBoardPane.add(p1Sixes);
        p2Sixes = new JTextField(3);
        scoreBoardPane.add(p2Sixes);
         
        //Row 8
        scoreBoardPane.add(new JLabel("Sum"));
        p1Sum = new JTextField(3);
        scoreBoardPane.add(p1Sum);
        p2Sum = new JTextField(3);
        scoreBoardPane.add(p2Sum);
          
        //Row 9
        scoreBoardPane.add(new JLabel("Bonus"));
        p1Bonus = new JTextField(3);
        scoreBoardPane.add(p1Bonus);
        p2Bonus = new JTextField(3);
        scoreBoardPane.add(p2Bonus);
           
        //Row 10
        scoreBoardPane.add(new JLabel("Three of a Kind"));
        p1ThreeKind = new JTextField(3);
        scoreBoardPane.add(p1ThreeKind);
        p2ThreeKind = new JTextField(3);
        scoreBoardPane.add(p2ThreeKind);
            
        //Row 11
        scoreBoardPane.add(new JLabel("Four of a Kind"));
        p1FourKind = new JTextField(3);
        scoreBoardPane.add(p1FourKind);
        p2FourKind = new JTextField(3);
        scoreBoardPane.add(p2FourKind);
        
        //Row 12
        scoreBoardPane.add(new JLabel("Full House"));
        p1FullHouse = new JTextField(3);
        scoreBoardPane.add(p1FullHouse);
        p2FullHouse = new JTextField(3);
        scoreBoardPane.add(p2FullHouse);
        
        //Row 13
        scoreBoardPane.add(new JLabel("Small Straight"));
        p1SmStraight = new JTextField(3);
        scoreBoardPane.add(p1SmStraight);
        p2SmStraight = new JTextField(3);
        scoreBoardPane.add(p2SmStraight);
        
        //Row 14
        scoreBoardPane.add(new JLabel("Large Straight"));
        p1LgStraight = new JTextField(3);
        scoreBoardPane.add(p1LgStraight);
        p2LgStraight = new JTextField(3);
        scoreBoardPane.add(p2LgStraight);
        
        //Row 15
        scoreBoardPane.add(new JLabel("Chance"));
        p1Chance = new JTextField(3);
        scoreBoardPane.add(p1Chance);
        p2Chance = new JTextField(3);
        scoreBoardPane.add(p2Chance);
        
        //Row 16
        scoreBoardPane.add(new JLabel("YAHTZEE"));
        p1Yahtzee = new JTextField(3);
        scoreBoardPane.add(p1Yahtzee);
        p2Yahtzee = new JTextField(3);
        scoreBoardPane.add(p2Yahtzee);
        
        //Row 17
        scoreBoardPane.add(new JLabel("TOTAL SCORE"));
        p1Total = new JTextField(3);
        scoreBoardPane.add(p1Total);
        p2Total = new JTextField(3);
        scoreBoardPane.add(p2Total);
        
        //making all the textfields non editable
        p1Ones.setEditable(false);
        p1Twos.setEditable(false);
        p1Threes.setEditable(false);
        p1Fours.setEditable(false);
        p1Fives.setEditable(false);
        p1Sixes.setEditable(false);
        p1Sum.setEditable(false);
        p1Bonus.setEditable(false);
        p1ThreeKind.setEditable(false);
        p1FourKind.setEditable(false);
        p1FullHouse.setEditable(false);
        p1SmStraight.setEditable(false);
        p1LgStraight.setEditable(false);
        p1Chance.setEditable(false);
        p1Yahtzee.setEditable(false);
        p1Total.setEditable(false);
        
        p2Ones.setEditable(false);
        p2Twos.setEditable(false);
        p2Threes.setEditable(false);
        p2Fours.setEditable(false);
        p2Fives.setEditable(false);
        p2Sixes.setEditable(false);
        p2Sum.setEditable(false);
        p2Bonus.setEditable(false);
        p2ThreeKind.setEditable(false);
        p2FourKind.setEditable(false);
        p2FullHouse.setEditable(false);
        p2SmStraight.setEditable(false);
        p2LgStraight.setEditable(false);
        p2Chance.setEditable(false);
        p2Yahtzee.setEditable(false);
        p2Total.setEditable(false);
        
        scoreFrame.setContentPane(scoreBoardPane);
        scoreFrame.setSize(400, 400);
        scoreFrame.setVisible(true);
        scoreFrame.setLocation(400, 0);
    } 

    //lets players touch a box and add it do their score, also changes the color of the added box, runs it through tallyscores method
    public void lockBox(JTextField box, Game game) {
        box.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (box.getBackground() != Color.LIGHT_GRAY && !box.getText().equals("")) {
                    box.setBackground(Color.LIGHT_GRAY);
                    game.count = 0;
                    if (game.player1 == true) {
                        game.player1 = false;
                    } else {
                        game.player1 = true;
                    }
                    tallyScores();
                }
            }
        });
    }

    //run the code and connect the game method with this method
    public void startup(Game game) {
        lockBox(p1Ones, game);
        lockBox(p2Ones, game);
        lockBox(p1Twos, game);
        lockBox(p2Twos, game);
        lockBox(p1Threes, game);
        lockBox(p2Threes, game);
        lockBox(p1Fours, game);
        lockBox(p2Fours, game);
        lockBox(p1Fives, game);
        lockBox(p2Fives, game);
        lockBox(p1Sixes, game);
        lockBox(p2Sixes, game);
        lockBox(p1ThreeKind, game);
        lockBox(p2ThreeKind, game);
        lockBox(p1FourKind, game);
        lockBox(p2FourKind, game);
        lockBox(p1FullHouse, game);
        lockBox(p2FullHouse, game);
        lockBox(p1SmStraight, game);
        lockBox(p2SmStraight, game);
        lockBox(p1LgStraight, game);
        lockBox(p2LgStraight, game);
        lockBox(p1Chance, game);
        lockBox(p2Chance, game);
        lockBox(p1Yahtzee, game);
        lockBox(p2Yahtzee, game);
    }

    //reads the boxes that are greyed out because they are "locked"
    public int getLockedPoints(JTextField box) {
            if (box.getBackground() == Color.LIGHT_GRAY) {
                String text = box.getText();
                return Integer.parseInt(text);
            } else {
                box.setText("");
                return 0;
            }
        }
        
    //calculates all the scores for every cateogry
    public void tallyScores() {
        int p1UpperSection = getLockedPoints(p1Ones) + getLockedPoints(p1Twos) + 
                             getLockedPoints(p1Threes) + getLockedPoints(p1Fours) + 
                             getLockedPoints(p1Fives) + getLockedPoints(p1Sixes);
        
        p1Sum.setText(String.valueOf(p1UpperSection));
        
        int p1BonusPoints = 0;
        if (p1UpperSection >= 63) {
            p1BonusPoints = 35;
        }
        p1Bonus.setText(String.valueOf(p1BonusPoints));
        
        int p1LowerSection = getLockedPoints(p1ThreeKind) + getLockedPoints(p1FourKind) + 
                             getLockedPoints(p1FullHouse) + getLockedPoints(p1SmStraight) + 
                             getLockedPoints(p1LgStraight) + getLockedPoints(p1Chance) + 
                             getLockedPoints(p1Yahtzee);
                             
        p1Total.setText(String.valueOf(p1UpperSection + p1BonusPoints + p1LowerSection));

        int p2UpperSection = getLockedPoints(p2Ones) + getLockedPoints(p2Twos) + 
                             getLockedPoints(p2Threes) + getLockedPoints(p2Fours) + 
                             getLockedPoints(p2Fives) + getLockedPoints(p2Sixes);
        
        p2Sum.setText(String.valueOf(p2UpperSection));
        
        int p2BonusPoints = 0;
        if (p2UpperSection >= 63) {
            p2BonusPoints = 35;
        }
        p2Bonus.setText(String.valueOf(p2BonusPoints));
        
        int p2LowerSection = getLockedPoints(p2ThreeKind) + getLockedPoints(p2FourKind) + 
                             getLockedPoints(p2FullHouse) + getLockedPoints(p2SmStraight) + 
                             getLockedPoints(p2LgStraight) + getLockedPoints(p2Chance) + 
                             getLockedPoints(p2Yahtzee);
                             
        p2Total.setText(String.valueOf(p2UpperSection + p2BonusPoints + p2LowerSection));
       
        checkForWinner();
    }

    //checks if all the boxes are greyed out for both players and then calculates the winner..then posts the window that shows who won the game
    public void checkForWinner() {
        if (p1Ones.getBackground() == Color.LIGHT_GRAY && p2Ones.getBackground() == Color.LIGHT_GRAY &&
            p1Twos.getBackground() == Color.LIGHT_GRAY && p2Twos.getBackground() == Color.LIGHT_GRAY &&
            p1Threes.getBackground() == Color.LIGHT_GRAY && p2Threes.getBackground() == Color.LIGHT_GRAY &&
            p1Fours.getBackground() == Color.LIGHT_GRAY && p2Fours.getBackground() == Color.LIGHT_GRAY &&
            p1Fives.getBackground() == Color.LIGHT_GRAY && p2Fives.getBackground() == Color.LIGHT_GRAY &&
            p1Sixes.getBackground() == Color.LIGHT_GRAY && p2Sixes.getBackground() == Color.LIGHT_GRAY &&
            p1ThreeKind.getBackground() == Color.LIGHT_GRAY && p2ThreeKind.getBackground() == Color.LIGHT_GRAY &&
            p1FourKind.getBackground() == Color.LIGHT_GRAY && p2FourKind.getBackground() == Color.LIGHT_GRAY &&
            p1FullHouse.getBackground() == Color.LIGHT_GRAY && p2FullHouse.getBackground() == Color.LIGHT_GRAY &&
            p1SmStraight.getBackground() == Color.LIGHT_GRAY && p2SmStraight.getBackground() == Color.LIGHT_GRAY &&
            p1LgStraight.getBackground() == Color.LIGHT_GRAY && p2LgStraight.getBackground() == Color.LIGHT_GRAY &&
            p1Chance.getBackground() == Color.LIGHT_GRAY && p2Chance.getBackground() == Color.LIGHT_GRAY &&
            p1Yahtzee.getBackground() == Color.LIGHT_GRAY && p2Yahtzee.getBackground() == Color.LIGHT_GRAY) {
            
            int p1Final = Integer.parseInt(p1Total.getText());
            int p2Final = Integer.parseInt(p2Total.getText());
            
            String msg = "";
            if (p1Final > p2Final) {
                msg = "Game Over! Player 1 Wins with " + p1Final + " points!";
            } else if (p2Final > p1Final) {
                msg = "Game Over! Player 2 Wins with " + p2Final + " points!";
            } else {
                msg = "Game Over! It's a Tie Game at " + p1Final + " points!";
            }
            
            JOptionPane.showMessageDialog(scoreFrame, msg);
        }
    }
}