import pl.gornik.robot.Utils;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

void main() throws AWTException {
    var robot = new Robot();
    var url = "www.humanbenchmark.com/tests/reactiontime";

    robot.delay(1000);
    Utils.runProgram("brave", robot);

    robot.delay(1000);
    Utils.printText(url, 20, robot);
    Utils.pressAndReleaseKey(KeyEvent.VK_ENTER, robot);

    robot.delay(1000);
    var x = 400;
    var y = 400;
    robot.mouseMove(x, y);
    robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
    robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

    var color = new Color(75, 219, 106);

    while (true) {
        var pixelColor = robot.getPixelColor(x, y);
        if (pixelColor.equals(color)) {
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        }
    }
}
