package org.example.buttons;

public class ButtonTest {
    public static void main(String[] args) {
        Button btn = new Button();

        System.out.println("Название кнопки: " + btn.nameButton);
        System.out.println("Состояние: " + btn.flagButton);  // в другом пакете только будет работать у наследников
        btn.toggle();
        System.out.println("Состояние: " + btn.flagButton);
//        System.out.println(btn.switchCount); косяк, приватное поле

        btn.toggle();
//        btn.logSwitch() косяк, приватный метод
    }
}
// Button и ButtonTest в пакете buttons