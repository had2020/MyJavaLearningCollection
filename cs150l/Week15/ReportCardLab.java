public class ReportCardLab {
    public static void main(String[] args) {
        StudentReport first = new StudentReport("Alex", new int[]{78, 84, 90});
        StudentReport second = new StudentReport("Sam", new int[]{62, 70, 68});
        System.out.println(first.name);
        System.out.println(second.name);
        // StudentReport will show the name of that object and @ and the address in hexdemial,
        // as a toString method was not defined.
        first.printScores();
        second.printScores();
        StudentReport third = new StudentReport("Hadrian", new int[]{89,100,99});
        third.printScores();
        System.out.println("First average: " + first.calculateAverage());
        System.out.println("Second average " + second.calculateAverage());

        System.out.println("First passing: " + first.isPassing());
        System.out.println("Second passing: " + second.isPassing());

    }
}

/*
1. How are first and second different objects ?

Answer : They are stored in memory with ptrs refering their addresses.

2. Why does calculateAverage use a loop ?

Answer : because you must go through ever element and
get the sum of all, to divde by the number of elements for an average.

3. What did the debugger show about total ?

Answer : it showed how total accumlates the the sums.

4. What part of this lab did you complete most independently ?

Answer : My friend did not show up at class so we did'nt talk much about anything cool coding related,
like last time we where talking about how we might solve problems labeled stack problems on leetcodes a bit.

*/
