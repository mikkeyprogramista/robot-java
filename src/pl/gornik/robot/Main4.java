import pl.gornik.robot.Utils;

import java.awt.*;
import java.awt.event.InputEvent;

void main() throws AWTException {
    var robot = new Robot();

    robot.delay(1000);
    Utils.runProgram("MSpaint", robot);

    robot.setAutoDelay(1000);
    var startX = 200;
    var startY = 600;
    var width = 200;
    var height = 300;

//    robot.mouseMove(startX, startY);
//    robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
//    robot.mouseMove(startX + width, startY);
//    robot.mouseMove(startX + width, startY + height);
//    robot.mouseMove(startX, startY + height);
//    robot.mouseMove(startX, startY);
//    robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

    robot.delay(5000);
    robot.mouseMove(startX, startY); // 1
    robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
    robot.mouseMove(startX + width, startY); // 1 -> 2
    robot.mouseMove(startX, startY - height); // 2 -> 3
    robot.mouseMove(startX + width, startY - height); // 3 -> 4
    robot.mouseMove(startX + (width / 2), (int) (startY - (1.5 * height))); // 4 -> 5
    robot.mouseMove(startX, startY - height); // 5 -> 6
    robot.mouseMove(startX, startY); // 6 -> 7
    robot.mouseMove(startX + width, startY - height); // 7 -> 8
    robot.mouseMove(startX + width, startY); // 8 -> 9
    robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
}
