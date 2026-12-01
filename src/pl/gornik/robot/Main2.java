import pl.gornik.robot.Utils;

import java.awt.*;
import java.awt.event.KeyEvent;

void main() throws AWTException {
    var robot = new Robot();

    robot.delay(1000);
    Utils.runProgram("brave", robot);

    robot.delay(1000);
    String text = "jaka pogoda dzisiaj w tarnobrzegu";
    Utils.printText(text, 100, robot);
    Utils.pressAndReleaseKey(KeyEvent.VK_ENTER, robot);

    robot.delay(2000);
    Utils.printScreen(robot);
}
