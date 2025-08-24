package Generics1.igra;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//public class Team {
//    private String name;
//    private List<Participant> participants = new ArrayList<>();
//
//    public Team(String name) {
//        this.name = name;
//    }
//
//    public void addNewParticipant(Participant p) {
//        participants.add(p);
//        System.out.println("В команду " + name + " был добавлен участник " + p.getName());
//    }
//
//    public void playWith(Team team) {
//        String winnerName;
//        Random random = new Random();
//        int i = random.nextInt(2);
//        if(i == 0) {
//            winnerName = this.name;
//        }else {
//            winnerName = team.name;
//        }
//        System.out.println("Выиграла команда " +  winnerName);
//    }
//}

public class Team <X extends Participant>  {
    private String name;
    private List <X> aL = new ArrayList<>();
    private int kolvoIgrokov = 0;
    public Team(String name) {
        this.name = name;
    }

    public void addNewParticipant(X p) {
        if(kolvoIgrokov <= 2) {
            aL.add(p);
            kolvoIgrokov += 1;
        }else {
            System.out.println("Команда собрана");
        }
    }
    public void playWith(Team<X> team) {
        String winnerName;
        Random random = new Random();
        int i = random.nextInt(2);
        if(i == 0) {
            winnerName = this.name;
        }else {
            winnerName = team.name;
        }
        System.out.println("Выиграла команда " +  winnerName);


    }
}

class Test15{
    public static void main(String[] args) {
        NumberBox<Integer> i1 = new NumberBox<>(35);
        i1.absEqual(new NumberBox<Double>(48.23));
    }
}


class NumberBox<T extends Number> {
    T num;

    NumberBox(T n) {
        num = n;
    }

    boolean absEqual(NumberBox<? extends Number> obj) {
        if(Math.abs(num.doubleValue()) == Math.abs(obj.num.doubleValue())) return true;
        return false;
    }

    void printInt(NumberBox<? extends Integer> value) {
        System.out.println(value);
    }
}



