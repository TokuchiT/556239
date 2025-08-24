package Generics1.igra;
//<X> - любой класс
//<? extends X> класс X или любой его сабкласс
//<? super Y> - класс Y или любой его суперкласс

/*
В одной команде два человека.
В игре играет одна команда против другой команды
Есть три лиги:
Школьная
Студенческая
Взрослая
 */
class Primer {
}

public abstract class Participant {
    private String name;
    private int age;

    public Participant(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

}

