//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     var dog = 8.0;
        System.out.println(dog);
     var cat = 3.6;
        System.out.println(cat);
     var paper =763789;
        System.out.println(paper);
        dog = dog+4;
        System.out.println(dog);
        cat = cat+4;
        System.out.println(cat);
        paper = paper+4;
        System.out.println(paper);
        dog = dog-3.5;
        System.out.println(dog);
        cat = cat-1.6;
        System.out.println(cat);
        paper = paper-7639;
        System.out.println(paper);
        var friend=19;
        System.out.println(friend);
        friend=friend+2;
        System.out.println(friend);
        friend=friend/7;
        System.out.println(friend);
        var frog=3.5;
        System.out.println(frog);
        frog=frog*10;
        System.out.println(frog);
        frog=frog/3.5;
        System.out.println(frog);
        frog=frog+4;
        System.out.println(frog);
        var weightOne=78.2;
        var weightTwo=82.7;
        var weightTotal=weightOne+weightTwo;
        System.out.println(weightTotal);
        var weightDiff=weightTwo-weightOne;
        System.out.println(weightDiff);
        var weightMod=weightTwo%weightOne;
        System.out.println(weightMod);
        var hourTotal=640;
        var hourPerOne=8;
        var workers=hourTotal/hourPerOne;
        System.out.println("Всего работников в компании - "+workers+" человек ");
        workers=workers+94;
        var hourTotalNew= workers*8;
        System.out.println("Если в компании работает "+workers+" человек, то всего "+hourTotalNew+" часов работы может быть поделено между сотрудниками");
    }
}