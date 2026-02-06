public class Main {
    public static void main(String[] args) {
        int a;
        byte b;
        short c;
        long d;
        float e;
        double f;
        a = 100;
        b = 10;
        c = 20000;
        d = 238000000L;
        e = 2.123456F;
        f = 3.12345678;
        System.out.println("Значение переменной типа int =" + a);

        System.out.println("Значение переменной типа byte=" + b);

        System.out.println("Значение переменной типа short=" + c);

        System.out.println("Значение переменной типа long=" + d);

        System.out.println("Значение переменной типа byte=" + e);

        System.out.println("Значение переменной типа double=" + f);
        System.out.println("            ");
        double secondEx1 = 27.12;
        System.out.println(secondEx1);
        long secondEx2 = 987678965549L;
        System.out.println(secondEx2);
        float secondEx3 = 2.786F;
        System.out.println(secondEx3);
        short secondEx4 = 569;
        System.out.println(secondEx4);
        short secondEx5 = -159;
        System.out.println(secondEx5);
        int secondEx6 = 27897;
        System.out.println(secondEx6);
        byte secondEx7 = 67;
        System.out.println(secondEx7);
        System.out.println("              ");
        int ludmilaPavlovna = 23;
        int annaSergeevna = 27;
        int ekaterinaAndreevna = 30;
        int totalShcoolboys = ludmilaPavlovna + annaSergeevna + ekaterinaAndreevna;
        int toalPapersheets = 480;
        int eachShoolboypaper = toalPapersheets / totalShcoolboys;
        System.out.println("Каждому ученику достанется   " + eachShoolboypaper + "  листов бумаги");
        System.out.println("            ");
        int quantityBottlespermim = 16 / 2;
        int guantityTwentymin = quantityBottlespermim * 20;
        System.out.println("Количество бутылок за 20 минут " + guantityTwentymin);
        short dayInmin = 24 * 60;
        int bottelesPerday = dayInmin * quantityBottlespermim;
        System.out.println("Количество бутылок за 1 день " + bottelesPerday);
        int quantityPerthreedays = bottelesPerday * 3;
        System.out.println("Количество бутылок за 3 дня " + quantityPerthreedays);
        int quitityBottlespermonte = quantityPerthreedays * 10;
        System.out.println("Количество бутылок за 1 месяц " + quitityBottlespermonte);
        System.out.println("                          ");
        int totalPaintforschool = 120;
        int forOneclasswhitecolor = 2;
        int forOneclassbrowncolor = 4;
        int tottalForclass = forOneclasswhitecolor + forOneclassbrowncolor;
        int quantityClasses = totalPaintforschool / tottalForclass;
        int whiteForallclasses = quantityClasses * forOneclasswhitecolor;
        int brownForallclasses = quantityClasses * forOneclassbrowncolor;
        System.out.println(" В школе ,где " + quantityClasses + " классов,нужно " + whiteForallclasses + " банок белой краски и " + brownForallclasses + " банок коричневой краски");
        System.out.println("                          ");
        double baNan = 5.0 * 80.0;
        double miLk = 105.0 * 2.0;
        double iceCream = 100.0 * 2.0;
        double egGs = 70.0 * 4.;
        double gRamms = baNan + miLk + iceCream + egGs;
        double kG = gRamms / 1000.0;

        System.out.println("Всего спортсмен сьел " + gRamms + " грамм и " + kG + " килограмм");
        System.out.println("                          ");
        double toTalweightloose = 7000.0;
        double toFiftyday = 250.0;
        double pyaTsotday = 500.0;
        double fiRstcase = toTalweightloose / toFiftyday;
        double seCondcase = toTalweightloose / pyaTsotday;
        double srEdneeznachenie = (fiRstcase + seCondcase)/2;
        System.out.println("Если по 250 гр в день то " + fiRstcase + " дней");
        System.out.println("Если по 500 гр в день то " + seCondcase + " дней");
        System.out.println("В среднем спортсмену для похудения требуется "+ srEdneeznachenie + " день");
        System.out.println("             ");
        double maShaincriease = ((67760.0 * 10.0) / 100.0) + 67760.0;
        double deNisincriease = ((83690.0 * 10.0) / 100.0) + 83690.0;
        double kriStinaincrease = ((76230.0 * 10.0) / 100.0) + 76230;
        double maShayear = 67760.0 * 12.0;
        double deNisyear = 83690.0 * 12.0;
        double kriStinayear = 76230.0 * 12.0;
        double maShadiff = (maShaincriease * 12.0) - maShayear;
        double deNisdiff = (deNisincriease * 12.0) - deNisyear;
        double kriStinadiff = (kriStinaincrease * 12.0) - kriStinayear;
        System.out.println("Маша теперь получает " + maShaincriease + "рублей .Годовой доход вырос на " + maShadiff);
        System.out.println("Денис теперь получает " + deNisincriease + "рублей .Годовой доход вырос на " + deNisdiff);
        System.out.println("Кристина теперь получает  " + kriStinaincrease + "рублей .Годовой доход вырос на " + kriStinadiff);

    }
}