//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /* 1 задание */
        System.out.println("1 задание");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog + " " + cat + " " + paper);
        /* 2 задание */
        System.out.println("2 задание");
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog + " " + cat + " " + paper);
        /* 3 задание */
        System.out.println("3 задание");
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog + " " + cat + " " + paper);
        /* 4 задание */
        System.out.println("4 задание");
        var friend = 19;
        System.out.println(friend);
        friend += 2;
        System.out.println(friend);
        friend -= 7;
        System.out.println(friend);
        /* 5 задание */
        System.out.println("5 задание");
        var frog = 3.5;
        System.out.println(frog);
        frog *= 10;
        System.out.println(frog);
        frog /= 3.5;
        System.out.println(frog);
        frog += 4;
        System.out.println(frog);
        /* 6 задание */
        System.out.println("6 задание");
        var weightBoxer1 = 78.2;
        var weightBoxer2 = 82.7;
        var totalWeight = weightBoxer1 + weightBoxer2;
        System.out.println(totalWeight);
        var diffWeight = weightBoxer2 - weightBoxer1;
        System.out.println(diffWeight);
        /* 7 задание */
        System.out.println("7 задание");
        var remainDiv = weightBoxer2 % weightBoxer1;
        System.out.println(remainDiv);
        /* 8 задание */
        System.out.println("8 задание");
        var hours = 640;
        var hoursPers = 8;
        var countEmploy = hours / hoursPers;
        System.out.println("Всего работников в компании — " + countEmploy + " человек");
        var hoursNew = (countEmploy + 94) * hoursPers;
        System.out.println("Если в компании работает " + (countEmploy + 94) + " человек, то всего " + hoursNew + " часов работы может быть поделено между сотрудниками");
        System.out.println("Количество часов на одного работника:  " + (hours / (countEmploy + 94)));
    }
}