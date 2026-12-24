package org.example.buttons;

public class Button {
    protected boolean flagButton = false;
    private int switchCount = 0;
    String nameButton = "Чудо-Кнопка";

    private void logSwitch() {
        if (flagButton == true) {
            switchCount++;
        }
        System.out.println("На " + nameButton + " нажали " + switchCount + " раз.");
    }

    public void toggle() {
        flagButton = !flagButton;
        logSwitch();
    }
}

// Button и ButtonTest в пакете buttons