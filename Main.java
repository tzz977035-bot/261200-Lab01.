import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        Turtle toh = new Turtle();
        toh.speed(10);

        // 1. ถมพื้นหลังสีดำก่อน
        toh.penColor("black");
        toh.width(40);
        toh.up();
        toh.setPosition(-500, 400);
        toh.down();

        for (int row = 0; row < 25; row++) {
            toh.forward(1000);
            toh.up();
            toh.setPosition(-500, 400 - (row + 1) * 35);
            toh.down();
        }

        toh.hide();

        // 2. สี่เหลี่ยมผืนผ้าแนวตั้งตรงกลาง ไล่เฉดจาก ส้มกลาง (ล่าง) -> ขาว (บน)
        double width = 160;
        double height = 240;
        int steps = 200;
        double dy = height / steps;

        double startX = -width / 2.0;
        double endX = width / 2.0;
        double startY = -height / 2.0;

        int r1 = 255, g1 = 165, b1 = 65;  // ส้มกลาง
        int r2 = 255, g2 = 255, b2 = 255; // ขาว

        toh.width(3);
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            int r = (int) Math.round(r1 + (r2 - r1) * t);
            int g = (int) Math.round(g1 + (g2 - g1) * t);
            int b = (int) Math.round(b1 + (b2 - b1) * t);

            toh.penColor(new Color(r, g, b));

            double y = startY + i * dy;
            toh.up();
            toh.setPosition(startX, y);
            toh.down();
            toh.setPosition(endX, y);
        }

        // 3. พระจันทร์เต็มดวงสีเหลือง โซนขวาบน
        double moonX = 240;
        double moonY = 170;
        double moonR = 45;
        toh.penColor(new Color(255, 215, 0));
        toh.width(3);

        for (double y = moonY - moonR; y <= moonY + moonR; y += 2.0) {
            double dyMoon = y - moonY;
            double dxMoon = Math.sqrt(Math.max(0.0, moonR * moonR - dyMoon * dyMoon));
            toh.up();
            toh.setPosition(moonX - dxMoon, y);
            toh.down();
            toh.setPosition(moonX + dxMoon, y);
        }

        // 4. ดาวสีขาวสี่แฉกบนพื้นหลัง
        double[][] fourPointStars = {
                {-340, 220, 14},
                {-260, 85,  11},
                {-190, 260, 16},
                {-310, -65, 13},
                {-230, -190, 12},
                {150,  95,  14},
                {220,  -85, 12},
                {310,  -175, 15}
        };

        // สี่เหลี่ยมเล็กมากสีส้มเข้มและส้มอ่อน {cx, cy, w, h, isDarkOrange}
        double[][] tinyOrangeRects = {
                {-395, 145, 7, 12, 1},
                {-365, 35,  6, 10, 0},
                {-295, 165, 7, 11, 0},
                {-225, 175, 6, 10, 1},
                {-145, 215, 8, 13, 0},
                {-125, 95,  6, 11, 1},
                {-135, -45, 7, 12, 0},
                {-150, -165, 6, 10, 1},
                {-280, -135, 7, 11, 0},
                {-375, -150, 6, 10, 1},
                {115,  220, 7, 12, 0},
                {145,  160, 6, 10, 1},
                {125,  25,  7, 11, 0},
                {165,  -25, 6, 10, 1},
                {135,  -135, 8, 13, 0},
                {195,  -150, 6, 10, 1},
                {265,  15,  7, 11, 0},
                {345,  65,  6, 10, 1},
                {355,  -110, 7, 12, 0},
                {255,  -225, 6, 10, 1}
        };

        Color darkOrange = new Color(255, 115, 10);   // ส้มเข้ม
        Color lightOrange = new Color(255, 200, 120); // ส้มอ่อน

        for (double[] rect : tinyOrangeRects) {
            Color c = (rect[4] == 1) ? darkOrange : lightOrange;
            drawFilledTinyRect(toh, rect[0], rect[1], rect[2], rect[3], c);
        }

        // วาดดาวสี่แฉกทับหลังสุดเพื่อให้คมชัดและไม่ถูกบัง
        toh.penColor(Color.WHITE);
        toh.width(2);
        for (double[] star : fourPointStars) {
            drawFourPointStar(toh, star[0], star[1], star[2]);
        }
    }

    static void drawFilledTinyRect(Turtle t, double cx, double cy, double w, double h, Color color) {
        t.penColor(color);
        t.width(3);
        double halfW = w / 2.0;
        double halfH = h / 2.0;
        for (double y = cy - halfH; y <= cy + halfH; y += 1.0) {
            t.up();
            t.setPosition(cx - halfW, y);
            t.down();
            t.setPosition(cx + halfW, y);
        }
    }

    static void drawFourPointStar(Turtle t, double cx, double cy, double size) {
        double mainArm = size;
        double subArm = size * 0.42;

        t.up();
        t.setPosition(cx, cy - mainArm);
        t.down();
        t.setPosition(cx, cy + mainArm);

        t.up();
        t.setPosition(cx - mainArm, cy);
        t.down();
        t.setPosition(cx + mainArm, cy);

        t.up();
        t.setPosition(cx - subArm, cy - subArm);
        t.down();
        t.setPosition(cx + subArm, cy + subArm);

        t.up();
        t.setPosition(cx + subArm, cy - subArm);
        t.down();
        t.setPosition(cx - subArm, cy + subArm);
    }
}
