public class Praktikum {
    public static void main(String[] args) {

        String cardName = "Тимоти Шаламе";

        Account account = new Account(cardName);
        boolean result = account.checkNameToEmboss();

        System.out.println("Можно ли напечатать имя на карте? — " + result);
    }
}