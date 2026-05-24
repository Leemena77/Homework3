//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);

        }System.out.println("Задача 1 ");
        int a = 2800;
        byte b = 101;
        short c = -32456;
        long d = 989000L;
        float f = 3.75f;
        double v = 68.6845;
        System.out.println("Значение переменной а с типом int равно " + a);
        System.out.println("Значение переменной b с типом byte равно " + b);
        System.out.println("Значение переменной c с типом short равно " + c);
        System.out.println("Значение переменной d с типом long равно " + d);
        System.out.println("Значение переменной f с типом float равно " + f);
        System.out.println("Значение переменной v с типом double равно " + v);

        System.out.println("Задача 2 ");
        float l = 27.12f;
        long m = 987678965549L;
        double g = 2.786;
        int s = 569;
        short x = -169;
        long h = 27897L;
        byte q = 67;
        System.out.println("Значение переменной l с типом float равно " + l);
        System.out.println("Значение переменной m с типом long равно " + m);
        System.out.println("Значение переменной g с типом double равно " + g);
        System.out.println("Значение переменной s с типом int равно " + s);
        System.out.println("Значение переменной x с типом short равно " + x);
        System.out.println("Значение переменной h с типом long равно " + h);
        System.out.println("Значение переменной q с типом byte равно " + q);

        System.out.println("Задача 3");
        short totalNumberOfSheets = 480;
        byte numberОfLyudmilaPavlovnaStudents = 23;
        byte numberОfAnnaSergeevnaStudents = 27;
        byte numberОfEkaterinaAndreevnaStudents = 30;
        int totalStudents = numberОfLyudmilaPavlovnaStudents + numberОfAnnaSergeevnaStudents + numberОfEkaterinaAndreevnaStudents;
        int numberOfSheetsForEachStudent = totalNumberOfSheets / totalStudents;
        System.out.println("На каждого ученика расчитано " + numberOfSheetsForEachStudent + " листов бумаги");

        System.out.println("Задача 4");
        byte capacityOfBottleMakingMachineIn2Minutes = 16;
        byte m1 = 20;
        short m2 = 1440;
        short m3 = 1440 * 3;
        int m4 = 1440 * 30;
        byte  capacityOfBottleMakingMachineIn1Minutes = 16/2;
        int capacityOfBottleMakingMachineIn20Minutes = capacityOfBottleMakingMachineIn1Minutes * m1;
        int capacityOfBottleMakingMachineIn1440Minutes = capacityOfBottleMakingMachineIn1Minutes * m2;
        int capacityOfBottleMakingMachineIn4320Minutes = capacityOfBottleMakingMachineIn1Minutes * m3;
        int capacityOfBottleMakingMachineIn43200Minutes = capacityOfBottleMakingMachineIn1Minutes * m4;
        System.out.println("За 1 минуту  машина произвела  " +  capacityOfBottleMakingMachineIn1Minutes + "  штук бутылок");
        System.out.println("За 20 минут машина произвела  " +   capacityOfBottleMakingMachineIn20Minutes +   " штук бутылок" );
        System.out.println("За сутки (1440 минут) машина произвела  " +  capacityOfBottleMakingMachineIn1440Minutes + " штук бутылок");
        System.out.println("За 3 дня (4320 минут)  машина произвела  " +   capacityOfBottleMakingMachineIn4320Minutes  +
                " штук бутылок" );
        System.out.println("За 30 дней (43200 минут) машина произвела  " +   capacityOfBottleMakingMachineIn43200Minutes  +
                " штук бутылок" );

        System.out.println("Задача 5");
        byte  totalNumberOfPaintCansForClasses = 120;
        byte  quantityOfWhitePaintPerClass=2;
        byte  quantityOfBrownPaintPerClass=4;
        int  totalNumberOfPaintCansPerOneClass =  quantityOfWhitePaintPerClass + quantityOfBrownPaintPerClass;
        int  numberOfClasses = totalNumberOfPaintCansForClasses  /  totalNumberOfPaintCansPerOneClass;
        int  totalAmountOfWhitePaintForAllClasses=   numberOfClasses  *   quantityOfWhitePaintPerClass;
        int totalAmountOfBrownPaintForAllClasses =   numberOfClasses *  quantityOfBrownPaintPerClass;
        System.out.println("В школе, где " + numberOfClasses  +  " классов, нужно " + totalAmountOfWhitePaintForAllClasses
                + " банок белой краски и "  + totalAmountOfBrownPaintForAllClasses + " банок коричневой краски");

        System.out.println("Задача 6");
        byte bananas = 5;
        byte gramsInOneBanana = 80;

        short milk = 200;
        byte halfServingOfMilk = 100;
        byte gramsIn100MillilitersOfMilk = 105;
        int amountOfMilkNeeded = milk/halfServingOfMilk;

        byte IceCreamBriquettes = 2;
        byte oneBriquetteGrams=100;

        byte rawEggs = 4;
        byte numberOfGramsInOneRawEgg = 70;

        int numberOfGramsInFiveBananas = bananas * gramsInOneBanana;
        int numberOfGramsIn200MlOfMilk = amountOfMilkNeeded * gramsIn100MillilitersOfMilk;
        int numberOfGramsIn2IceCreamBriquettes =  IceCreamBriquettes * oneBriquetteGrams;
        int numberOfGramsIn4RawEggs = rawEggs * numberOfGramsInOneRawEgg;
        int totalGramsInBreakfast = numberOfGramsInFiveBananas + numberOfGramsIn200MlOfMilk + numberOfGramsIn2IceCreamBriquettes +
                numberOfGramsIn4RawEggs;
        float totalGramInKg = 1000f;

        float totalKgInBreakfast =  totalGramsInBreakfast /  totalGramInKg;
        System.out.println("Вес (количество граммов) такого спортзавтрака составляет " + totalGramsInBreakfast + " граммов");
        System.out.println("Вес (количество килограммов) такого спортзавтрака составляет " + totalKgInBreakfast  + " килограмм");

        System.out.println("Задача 7");
        byte  totalNumberOfKgForWeightLoss = 7;
        short totalNumberOfGramsInKilogram = 1000;
        int totalGramsForWeightLoss = 7 * 1000;
        short firstWayToLoseWeight = 250;
        short secondWayToLoseWeight = 500;
        int numberOfDaysWithTheFirstMethodOfLosingWeight = totalGramsForWeightLoss / firstWayToLoseWeight;
        int numberOfDaysWithTheSecondMethodOfLosingWeight= totalGramsForWeightLoss / secondWayToLoseWeight;
        System.out.println(numberOfDaysWithTheFirstMethodOfLosingWeight + "  дней уйдет на похудение, если спортсмен будет терять каждый день по 250 грамм");
        System.out.println(numberOfDaysWithTheSecondMethodOfLosingWeight + " дней уйдет на похудение, если спортсмен каждый день будет худеть на 500 грамм");
        byte numberOfWaysToLoseWeight = 2;
        int  sumOfDaysForCalculatingTheArithmeticMean = numberOfDaysWithTheFirstMethodOfLosingWeight + numberOfDaysWithTheSecondMethodOfLosingWeight;
        int numberOfDaysToLoseWeightOnAverage = sumOfDaysForCalculatingTheArithmeticMean / numberOfWaysToLoseWeight;
        System.out.println(numberOfDaysToLoseWeightOnAverage + " дней уйдет на похудение в среднем");

        System.out.println("Задача 8");
        int mashaCurrentSalaryPerMonth = 67760;
        int denisSalaryCurrentPerMonth = 83690;
        int christinaSalaryCurrentPerMonth = 76230;

        float salaryIncreasePercentage = 10/100f;
        float amountOf10PercentOfMashaCurrentSalary = mashaCurrentSalaryPerMonth * salaryIncreasePercentage;
        float amountOf10PercentOfDenisCurrentSalary = denisSalaryCurrentPerMonth * salaryIncreasePercentage;
        float amountOf10PercentOfChristinaCurrentSalary = christinaSalaryCurrentPerMonth * salaryIncreasePercentage;
        System.out.println("Сумма 10% от месячной зарплаты сотрудников: Маши, Дениса, Кристины соответсвенно");
        System.out.println(amountOf10PercentOfMashaCurrentSalary);
        System.out.println(amountOf10PercentOfDenisCurrentSalary);
        System.out.println(amountOf10PercentOfChristinaCurrentSalary);


        float mashaSalaryPerMonthAfterTheIncrease =  mashaCurrentSalaryPerMonth  +  amountOf10PercentOfMashaCurrentSalary;            ;
        float denisSalaryPerMonthAfterTheIncrease =  denisSalaryCurrentPerMonth  +   amountOf10PercentOfDenisCurrentSalary;
        float christinaSalaryPerMonthAfterTheIncrease = christinaSalaryCurrentPerMonth + amountOf10PercentOfChristinaCurrentSalary;
        System.out.println("Месячная зарплата сотрудников после повышения: Маши, Дениса, Кристины соответсвенно");
        System.out.println(mashaSalaryPerMonthAfterTheIncrease);
        System.out.println(denisSalaryPerMonthAfterTheIncrease);
        System.out.println(christinaSalaryPerMonthAfterTheIncrease);


        byte month = 12;
        double AnnualIncomeOfMashaAfterTheIncrease = mashaSalaryPerMonthAfterTheIncrease * month;
        double AnnualIncomeOfDenisAfterTheIncrease = denisSalaryPerMonthAfterTheIncrease * month;
        double AnnualIncomeOfChristinaAfterTheIncrease = christinaSalaryPerMonthAfterTheIncrease * month;
        System.out.println("Годовая зарплата сотрудников после повышения: Маши, Дениса, Кристины соответсвенно");
        System.out.println(AnnualIncomeOfMashaAfterTheIncrease);
        System.out.println(AnnualIncomeOfDenisAfterTheIncrease);
        System.out.println(AnnualIncomeOfChristinaAfterTheIncrease);



        int MashaAnnualIncomeBeforeTheIncrease = mashaCurrentSalaryPerMonth * month;
        int DenisAnnualIncomeBeforeTheIncrease = denisSalaryCurrentPerMonth *   month;
        int ChristinaAnnualIncomeBeforeTheIncrease = christinaSalaryCurrentPerMonth * month;
        System.out.println("Годовая зарплата сотрудников до повышения: Маши, Дениса, Кристины соответсвенно");
        System.out.println(MashaAnnualIncomeBeforeTheIncrease);
        System.out.println(DenisAnnualIncomeBeforeTheIncrease);
        System.out.println(ChristinaAnnualIncomeBeforeTheIncrease);

        System.out.println("Разница между годовыми зарплатами сотрудников до повышения и после: Маши, Дениса, Кристины соответсвенно");
        double differenceBetweenMashaAnnualSalaryBeforeThePromotionAndAfter = AnnualIncomeOfMashaAfterTheIncrease - MashaAnnualIncomeBeforeTheIncrease;
        double differenceBetweenDenisAnnualSalaryBeforeThePromotionAndAfter = AnnualIncomeOfDenisAfterTheIncrease - DenisAnnualIncomeBeforeTheIncrease;
        double differenceBetweenChristinaAnnualSalaryBeforeThePromotionAndAfter = AnnualIncomeOfChristinaAfterTheIncrease - ChristinaAnnualIncomeBeforeTheIncrease;
        System.out.println(differenceBetweenMashaAnnualSalaryBeforeThePromotionAndAfter);
        System.out.println(differenceBetweenDenisAnnualSalaryBeforeThePromotionAndAfter);
        System.out.println(differenceBetweenChristinaAnnualSalaryBeforeThePromotionAndAfter);

        System.out.println("Маша теперь получает " + mashaSalaryPerMonthAfterTheIncrease + " рублей в месяц. " +
                "Годовой доход вырос на " + differenceBetweenMashaAnnualSalaryBeforeThePromotionAndAfter +" рублей. " );
        System.out.println("Денис теперь получает " +  denisSalaryPerMonthAfterTheIncrease + " рублей в месяц. " +
                "Годовой доход вырос на " + differenceBetweenDenisAnnualSalaryBeforeThePromotionAndAfter +" рублей." );
        System.out.println("Кристина теперь получает " + christinaSalaryPerMonthAfterTheIncrease + " рублей в месяц. " +
                "Годовой доход вырос на " +  differenceBetweenChristinaAnnualSalaryBeforeThePromotionAndAfter +" рублей." );



























    }
}