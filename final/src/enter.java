import character.charaсter;
import botton.botton;
import replica.replica;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;


public class enter extends JFrame implements KeyListener {

    static void main(String[] args) throws IOException {
        enter game = new enter();
    }
    charaсter phon = new charaсter("src/image/phon.jpg", 0, 0);
    botton button_start = new botton("src/image/start.png", 750, 500);
    botton button_set = new botton("src/image/set.png", 557, 850);
    botton button_exit = new botton("src/image/exit.png", 1060, 830);
    botton button_name = new botton("src/image/name.png", 1200, 0);
    charaсter cafe = new charaсter("src/image/cafe.jpg", 0, 0);
    charaсter larusaS = new charaсter("src/image/larusaS.png", 1100, 355);
    charaсter paratov = new charaсter("src/image/paratov.png", 150, 340);
    botton stop = new botton("src/image/stop.png", 1800, 30);
    charaсter people = new charaсter("src/image/people.jpg", 0, 0);
    botton next = new botton("src/image/next.png", 1550, 890);
    charaсter seti = new charaсter("src/image/seti.jpg", 0, 0);
    charaсter dot = new charaсter("src/image/dot.png", 690, 326);
    replica r1_1 = new replica("src/image/r1_1.png", 535, 510);
    charaсter ivan = new charaсter("src/image/ivan.png", 60, 300);
    botton nexts = new botton("src/image/nexts.png", 50, 900);
    replica r1_2 = new replica("src/image/r1_2.png", 590, 740);
    replica razvilka1 = new replica("src/image/razvilka1.png", 500, 860);
    replica razvilka2 = new replica("src/image/razvilka2.png", 950, 860);
    charaсter mama = new charaсter("src/image/mama.png", 150, 370);

    int i = 1;
    int n = 0;

    enter() throws IOException {
        setSize(1920, 1080);
        setVisible(true);
        addKeyListener(this);
        addMouseListener(ml);
        setTitle("Бессприданица");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paint(Graphics g) {
        super.paint(g);

        if (i == 1) {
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
        if (i == 3) {
            g.drawImage(seti._image, seti.x, seti.y, this);
            g.drawImage(dot._image, dot.x, dot.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
        }
        if(i>=4) {
            g.drawImage(cafe._image, cafe.x, cafe.y, this);
            g.drawImage(stop._image, stop.x, stop.y, this);
            g.drawImage(nexts._image, nexts.x, nexts.y, this);
            if (i == 4) {
                g.drawImage(r1_1._image, r1_1.x, r1_1.y, this);
            }
            if (i == 5) {
                g.drawImage(ivan._image, ivan.x, ivan.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
            if (i == 6) {
                g.drawImage(larusaS._image, larusaS.x, larusaS.y, this);
                g.drawImage(razvilka1._image, razvilka1.x, razvilka1.y, this);
                g.drawImage(razvilka2._image, razvilka2.x, razvilka2.y, this);

            }
            if (i == 7) {
                g.drawImage(ivan._image, ivan.x, ivan.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
            if (i == 8) {
                g.drawImage(paratov._image, paratov.x, paratov.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
            if (i == 11) {
                g.drawImage(paratov._image, paratov.x, paratov.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
            if (i == 10) {
                g.drawImage(ivan._image, ivan.x, ivan.y, this);
                g.drawImage(r1_1._image, r1_1.x, r1_1.y, this);
            }
            if (i == 9) {
                g.drawImage(mama._image, mama.x, mama.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
            if (i == 12) {
                g.drawImage(mama._image, mama.x, mama.y, this);
                g.drawImage(r1_2._image, r1_2.x, r1_2.y, this);
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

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
                if ((e.getX() >= 500) && (e.getX() <= (500 + 387)) && ((e.getY() >= 860) && (e.getY() <= (860 + 119)))) {
                    i = 7;
                    n++;
                    repaint();
                }

                //2
                if ((e.getX() >= 950) && (e.getX() <= (950 + 387)) && ((e.getY() >= 860) && (e.getY() <= (860 + 119)))) {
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

//            if(i>=12){
//                //back
//                if ((e.getX() >= 1800) && (e.getX() <= (1800 + 100)) && ((e.getY() >= 30) && (e.getY() <= (30 + 90)))) {
//                    i = 1;
//                }
//                repaint();
//
//                if ((e.getX() >= 50) && (e.getX() <= (50 + 300)) && ((e.getY() >= 900) && (e.getY() <= (900 + 320)))) {
//                    do {
//                        i++;
//                    } while (i > 100);
//                }
//                repaint();
//            }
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
