import pl.gornik.robot.Utils;

import java.awt.*;

void main() throws AWTException {
    var robot = new Robot();

    robot.delay(1000);
    Utils.runProgram("notepad", robot);
    Utils.saveAndClose("robot", robot);
}
