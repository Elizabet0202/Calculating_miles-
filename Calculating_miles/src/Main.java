public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();
        int price1 = 10_000;
        int miles1 = service.calculate(price1); // должно получиться 500
        System.out.println(miles1);

        int price2 = 8_000;
        int miles2 = service.calculate(price2); // должно получиться 400
        System.out.println(miles2);

        int price3 = 1_500;
        int miles3 = service.calculate(price3); // должно получиться 75
        System.out.println(miles3);

        int price4 = 20;
        int miles4 = service.calculate(price4); // должно получиться 1
        System.out.println(miles4);
    }
}