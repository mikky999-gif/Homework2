//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /* Task1 Необходимо присвоить переменным разные значения.
        Для решения этой задачи используйте тип переменной var.
        В программе IDEA в новом созданном вами проекте присвойте:
        переменной dog значение 8.0;
        переменной cat значение 3.6;
        переменной paper значение 763789.
        Выведите значения каждой переменной в консоль.*/
        System.out.println("Задание 1");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);
        /* Task2 Увеличьте значение каждой перечисленной в прошлой задаче переменной на 4.
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 2");
        var dog1 = dog + 4;
        var cat1 = cat + 4;
        var paper1 = paper + 4;
        System.out.println(dog1);
        System.out.println(cat1);
        System.out.println(paper1);
        /* Task3 Теперь нужно уменьшить значение каждой переменной:
        dog уменьшить на 3.5;
        cat уменьшить на 1.6;
        paper уменьшить на 7639.
        Выведите в консоль новые значения переменных.
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 3");
        var dog2 = dog1 - 3.5;
        var cat2 = cat1 - 1.6;
        var paper2 = paper1 - 7639;
        System.out.println(dog2);
        System.out.println(cat2);
        System.out.println(paper2);
        /* Task4 Инициализируйте (присвойте значение) переменную friend значением 19.
        Увеличьте значение переменной на 2, после чего поделите значение на 7.
        После каждой операции выводите значение переменной в консоль.
        В итоге у вас должно быть выведено 3 значения одной переменной.
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 4");
        var friend = 19;
        System.out.println(friend);
        var friend1 = friend + 2;
        System.out.println(friend1);
        var friend2 = friend1 / 7;
        System.out.println(friend2);
        /* Task5 Инициализируйте переменную frog значением 3.5.
        Увеличьте переменную в 10 раз и поделите на 3.5.
        Добавьте к последнему значению переменной 4.*/
        System.out.println("Задание 5");
        var frog = 3.5;
        System.out.println(frog);
        var frog1 = frog * 10 / 3.5 + 4;
        System.out.println(frog1);
        /* Task6 В боксе перед каждым боем спортсменов взвешивают.
        Это делают для того, чтобы убедиться, что боксеры соответствуют своей весовой
        категории и бой будет честным.
        Масса одного боксера — 78.2 кг.
        Масса второго боксера — 82.7 кг.
        Подсчитайте и выведите в консоль общую массу двух бойцов.
        Подсчитайте и выведите в консоль разницу между массами бойцов.
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 6");
        var weightFirst = 78.2;
        var weightSecond = 82.7;
        var amount = weightFirst + weightSecond;
        System.out.println("Общая масса двух бойцов " + amount + " кг");
        var difference = weightFirst - weightSecond;
        System.out.println("Разница в весе двух бойцов " + difference + " кг");
        /* Task7 Найдите остаток от деления между двумя весами.
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 7");
        var remainderOfTheDivision = weightSecond % weightFirst;
        System.out.println(remainderOfTheDivision);
        /* Task8 Решите задачу с помощью арифметических функций.
        640 часов работы поделено между сотрудниками.
        Если каждый сотрудник посвящает работе 8 часов, то сколько всего работников в компании?
        Выведите результат задачи в консоль в формате:
        «Всего работников в компании — … человек ».
        Посчитайте, сколько часов работы должно быть поделено между сотрудниками,
        если в компании работает на 94 человека больше.
        Выведите результат задачи в консоль в формате:
        «Если в компании работает … человек, то всего … часов работы может быть поделено
        между сотрудниками».
        Для решения этой задачи используйте тип переменной var.*/
        System.out.println("Задание 8");
        var totalHours = 640;
        var individualHour = 8;
        var totalEmployees = totalHours / individualHour;
        System.out.println("Всего работников в компании " + totalEmployees + " человек.");
        var newEmployees = totalEmployees + 94;
        var newTotalHours = newEmployees * individualHour;
        System.out.println("Если в компании работает " + totalEmployees + " человек, то всего " + newTotalHours + " часов работы может быть поделено между сотрудниками.");
    }
}