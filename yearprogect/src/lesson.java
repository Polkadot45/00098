import botton.botton;
import character.charcter;
import replica.replica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lesson extends JFrame implements KeyListener {

    public static void main(String[] args) {
        lesson game = new lesson();
    }

    charcter phon = new charcter("src/my_image/fon.jpg", 0, 0);
    botton button_start = new botton("src/my_image/start.png", 750, 500);
    botton button_set = new botton("src/my_image/set.png", 557, 850);
    botton button_exit = new botton("src/my_image/exit.png", 1060, 830);
    botton button_name = new botton("src/my_image/name.png", 1200, 0);
    charcter cafe = new charcter("src/my_image/cafe.jpg", 0, 0);
    charcter larysa_sad = new charcter("src/my_image/larusa_sad.png",1100,400);
    charcter paratov = new charcter("src/my_image/paratov.png",150,400);
    botton stop = new botton("src/my_image/stop.png", 1800, 30);
    charcter people = new charcter("src/my_image/people.jpg", 0, 0);
    botton next = new botton("src/my_image/next.png", 1550, 890);
    charcter seti = new charcter("src/my_image/seti.jpg",0,0);
    charcter dot = new charcter("src/my_image/dot.png",690,326);
    replica r1_1 = new replica("src/my_image/r1_1.jpg", 535,510);
    charcter ivan = new charcter("src/my_image/ivan.png",80,360);
    botton nexts = new botton("src/my_image/nexts.png", 50, 900);
    replica r1_2 = new replica("src/my_image/r1_2.png",570,740);
    charcter gavrilo = new charcter("src/my_image/gavrilo.png",1100,300);
    charcter karandashev = new charcter("src/my_image/karandash.png",1100,300);
    charcter mama = new charcter("src/my_image/mama.png",1050,400);
    replica razvilka1 = new replica("src/my_image/razvilka1.png",535,810);
    replica razvilka2 = new replica("src/my_image/razvilka2.png",950,810);

//+80
    int i = 1;
    int n = 0;

    lesson() {

        setSize(1920,1080);
        setVisible(true);
        addKeyListener(this);
        addMouseListener(ml);
        setTitle("Бессприданица");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void paint(Graphics g) {
        if(i==1) {
            g.drawImage(phon._image, phon.x, phon.y, this);
            g.drawImage(button_start._image, button_start.x, button_start.y, this);
            g.drawImage(button_set._image, button_set.x, button_set.y, this);
            g.drawImage(button_exit._image, button_exit.x, button_exit.y, this);
            g.drawImage(button_name._image, button_name.x, button_name.y, this);
        }
        if (i == 2) {
            g.drawImage(people._image, people.x, people.y, this);
            g.drawImage(next._image, next.x, next.y, this);
        }
        if (i== 3) {
            g.drawImage(seti._image, seti.x, seti.y, this);
            g.drawImage(dot._image, dot.x, dot.y, this);
            g.drawImage(stop._image, stop.x,stop.y, this);
        }
        if (i==4) {
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(r1_1._image, r1_1.x, r1_1.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
        }
        if(i==5){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(ivan._image, ivan.x, ivan.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }
        if (i == 6) {
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(larysa_sad._image, larysa_sad.x, larysa_sad.y, this);
            g.drawImage(razvilka1._image, razvilka1.x, razvilka1.y, this);
            g.drawImage(razvilka2._image, razvilka2.x, razvilka2.y, this);

        }
        if(i==7){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(ivan._image, ivan.x, ivan.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }
        if(i==8){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(paratov._image, paratov.x, paratov.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }
        if(i==11){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(paratov._image, paratov.x, paratov.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }
        if(i==10){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(ivan._image, ivan.x, ivan.y, this);
            g.drawImage(r1_1._image, r1_1.x, r1_1.y, this);
        }
        if(i==9){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(mama._image, mama.x, mama.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }
        if(i==12){
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            g.drawImage(mama._image, mama.x, mama.y, this);
            g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
        }

    }

    @Override
    public void keyTyped(KeyEvent e){

    }

    @Override
    public void keyPressed(KeyEvent e){

    }

    @Override
    public void keyReleased(KeyEvent e){

    }


    MouseListener ml = new MouseListener() {

        @Override
        public void mouseClicked(MouseEvent e) {
            if (i < 4) {

                //settings
                if ((e.getX() >= 557) && (e.getX() <= (557 + 270)) && ((e.getY() >= 850) && (e.getY() <= (850 + 118)))) {
                    i = 3;
                }
                repaint();

                //back
                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
                    i = 1;
                }
                repaint();

                //exit
                if ((e.getX() >= 1111) && (e.getX() <= (1111 + 150)) && ((e.getY() >= 860) && (e.getY() <= (860 + 120)))) {
                    setVisible(false);
                }
                repaint();

                //people
                if ((e.getX() >= 830) && (e.getX() <= (830 + 300)) && ((e.getY() >= 500) && (e.getY() <= (500 + 320)))) {
                    i = 2;
                }
                repaint();

                if (i == 2) {
                    //story 1 ivlenie
                    if ((e.getX() >= 1550) && (e.getX() <= (1550 + 233)) && ((e.getY() >= 890) && (e.getY() <= (890 + 118)))) {
                        i = 4;
                    }
                    repaint();
                }
            }

            if (i >= 4 && i<6) {

                //back
                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
                    i = 1;
                }
                repaint();

                //1 part  4
                if ((e.getX() >= 50) && (e.getX() <= (50 + 300)) && ((e.getY() >= 900) && (e.getY() <= (900 + 320)))) {
                    do {
                        i++;
                    } while (i > 100);
                }
                repaint();
            }

            if (i == 6 ) {
                //back
                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
                    i = 1;
                }
                repaint();

                //1
                if ((e.getX() >= 535) && (e.getX() <= (535 + 340)) && ((e.getY() >= 810) && (e.getY() <= (810 + 220)))) {
                    i = 7;
                    n++;
                    repaint();
                }

                //2
                if ((e.getX() >= 950) && (e.getX() <= (950 + 340)) && ((e.getY() >= 810) && (e.getY() <= (810 + 220)))) {
                    i = 10;
                    repaint();
                }
            }


            if(i>=7 && i<=8){

                //back
                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
                    i = 1;
                }
                repaint();

                if ((e.getX() >= 50) && (e.getX() <= (50 + 300)) && ((e.getY() >= 900) && (e.getY() <= (900 + 320)))) {
                    do {
                        i++;
                    } while (i > 100);
                }
                repaint();

            }

            if(i>9) {

                //back
                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
                    i = 1;
                }
                repaint();

                if ((e.getX() >= 50) && (e.getX() <= (50 + 300)) && ((e.getY() >= 900) && (e.getY() <= (900 + 320)))) {
                    do {
                        i++;
                    } while (i > 100);
                }
                repaint();
            }
        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
    };
}

