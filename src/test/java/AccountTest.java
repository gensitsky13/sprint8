import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AccountTest {

    @Test
    public void validNameReturnsTrue() {
        Account acc = new Account("Тимоти Шаламе");
        Assertions.assertTrue(acc.checkNameToEmboss());
    }

    @Test
    public void nameTooShortReturnsFalse() {
        Account acc = new Account("А Б");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }

    @Test
    public void nameTooLongReturnsFalse() {
        Account acc = new Account("ОченьДлинное ИмяФамилия");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }

    @Test
    public void spaceAtStartReturnsFalse() {
        Account acc = new Account(" Тимоти Шаламе");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }

    @Test
    public void spaceAtEndReturnsFalse() {
        Account acc = new Account("Тимоти Шаламе ");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }

    @Test
    public void twoSpacesReturnsFalse() {
        Account acc = new Account("Тимоти  Шаламе");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }

    @Test
    public void noSpaceReturnsFalse() {
        Account acc = new Account("ТимотиШаламе");
        Assertions.assertFalse(acc.checkNameToEmboss());
    }
}