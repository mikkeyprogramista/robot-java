package pl.gornik.robot;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Utils {
    public static void printText(String text, int delayMs, Robot robot) {
        for (int i = 0; i < text.length(); i++) {
            var character = text.charAt(i);
            var keyCode = KeyEvent.getExtendedKeyCodeForChar(character);
            var isUpperCase = Character.isUpperCase(character);

            if (isUpperCase) robot.keyPress(KeyEvent.VK_SHIFT);

            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);

            if (isUpperCase) robot.keyRelease(KeyEvent.VK_SHIFT);

            robot.delay(delayMs);
        }
    }

    public static void runProgram(String name, Robot robot) {
        robot.delay(1000);
        robot.keyPress(KeyEvent.VK_WINDOWS);
        pressAndReleaseKey(KeyEvent.VK_R, robot);
        robot.keyRelease(KeyEvent.VK_WINDOWS);
        robot.delay(500);
        printText(name, 50, robot);
        pressAndReleaseKey(KeyEvent.VK_ENTER, robot);
    }

    public static void saveAndClose(String title, Robot robot) {
        robot.delay(1000);
        robot.keyPress(KeyEvent.VK_CONTROL);
        pressAndReleaseKey(KeyEvent.VK_S, robot);
        robot.keyRelease(KeyEvent.VK_CONTROL);

        robot.delay(1000);
        printText(title, 50, robot);
        pressAndReleaseKey(KeyEvent.VK_ENTER, robot);

        robot.delay(500);
        robot.keyPress(KeyEvent.VK_ALT);
        pressAndReleaseKey(KeyEvent.VK_F4, robot);
        robot.keyRelease(KeyEvent.VK_ALT);
    }

    public static void ai(Robot robot) {
        robot.delay(0);
        robot.keyPress(KeyEvent.VK_SHIFT);
        pressAndReleaseKey(KeyEvent.VK_F10, robot);
        robot.keyRelease(KeyEvent.VK_SHIFT);
    }

    public static void pressAndReleaseKey(int keyCode, Robot robot) {
        robot.keyPress(keyCode);
        robot.keyRelease(keyCode);
    }

    public static void printScreen(Robot robot) {
        var dimension = Toolkit.getDefaultToolkit().getScreenSize();
        var rectangle = new Rectangle(dimension);
        var screen = robot.createScreenCapture(rectangle);

        try {
            ImageIO.write(screen, "png", new File("screen.png"));
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

