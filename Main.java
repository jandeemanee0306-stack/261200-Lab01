public class Main {
    public static void main(String[] args) {
        Turtle Nova = new Turtle();

        Nova.up();
        Nova.backward(80);
        Nova.left(90);
        Nova.forward(25);
        Nova.right(90);

        // วาดฐานกระทงทรงเรือ
        Nova.penColor("orange");
        Nova.down();
        Nova.forward(160);
        Nova.right(135);
        Nova.forward(32);
        Nova.right(45);
        Nova.forward(114);
        Nova.right(45);
        Nova.forward(32);
        Nova.right(135);

        // วาดใบตองแหลมด้านบน
        for (int l = 0; l < 4; l++) {
            if (l % 2 == 0) {
                Nova.penColor("green");
            } else {
                Nova.penColor("orange");
            }

            Nova.left(60);
            Nova.forward(40);
            Nova.right(120);
            Nova.forward(40);
            Nova.left(60);
        }
        Nova.backward(135);
        Nova.forward(45);

        // วาดธูปสองข้างและเทียนตรงกลาง
        for (int s = 0; s < 3; s++) {
            int height;

            if (s == 1) {
                Nova.penColor("yellow");
                height = 28;
            } else {
                Nova.penColor("red");
                height = 38;
            }

            Nova.down();
            Nova.left(90);
            Nova.forward(height);

            if (s == 1) {
                Nova.dot("orange", 7);
            } else {
                Nova.dot("red", 5);
            }

            // กลับมาที่ขอบกระทง
            Nova.up();
            Nova.backward(height);
            Nova.right(90);

            if (s < 2) {
                Nova.forward(15);
            }
        }

        // วาดคลื่นน้ำ
        Nova.up();
        Nova.backward(135);
        Nova.right(90);
        Nova.forward(15);
        Nova.left(90);

        Nova.penColor("blue");
        Nova.down();

        for (int z = 0; z < 5; z++) {
            Nova.forward(15);
            Nova.right(30);
            Nova.forward(8);
            Nova.left(30);
            Nova.forward(15);
            Nova.left(30);
            Nova.forward(8);
            Nova.right(30);

        }

        Nova.up();

        //พลุ 1
        Nova.up();
        Nova.forward(40);
        Nova.left(90);
        Nova.forward(70);
        Nova.right(90);

        Nova.dot("orange", 8);
        for (int y = 0; y < 8; y++) {
            if (y % 2 == 0) {
                Nova.penColor("red");
            } else {
                Nova.penColor("orange");
            }

            Nova.down();
            Nova.forward(18);
            Nova.up();
            Nova.backward(18);
            Nova.right(45);
        }

        //พลุ 2
        Nova.backward(65);
        Nova.left(90);
        Nova.forward(40);
        Nova.right(90);

        Nova.dot("yellow", 6);
        for (int x = 0; x < 8; x++) {
            if (x % 2 == 0) {
                Nova.penColor("orange");
            } else {
                Nova.penColor("red");
            }

            Nova.down();
            Nova.forward(12);
            Nova.up();
            Nova.backward(12);
            Nova.right(45);
        }

        Nova.right(90);
        Nova.backward(50);


    }
}