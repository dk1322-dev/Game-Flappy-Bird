import javax.swing.JFrame;

public class     App {
    public static void main(String[] args) throws Exception {
      int boardwidth =360;
      int boarheigh =640;

      //Set the Frame
      JFrame frame =new JFrame("Flappy Bird");

     //         frame.setVisible(true);
      frame.setSize(boardwidth,boarheigh);
      frame.setLocationRelativeTo(null);
      frame.setResizable(false);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //background
        flappyBird fBird=new flappyBird();
        frame.add(fBird);
        frame.pack();
        fBird.requestFocus();
        frame.setVisible(true);
    }
}
