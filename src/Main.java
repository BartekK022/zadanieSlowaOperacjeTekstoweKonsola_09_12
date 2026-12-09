public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");
        System.out.println(OperacjeTekstowe.zwrocLiteryNajczestsza("AAAAA"));
        System.out.println(OperacjeTekstowe.zwrocLiteryNajczestsza("BBBBxjAAAA"));
        System.out.println(OperacjeTekstowe.usunieteDuplikaty("aabbdfgd"));
        System.out.println(OperacjeTekstowe.usunieteDuplikaty("abhd"));
        System.out.println(OperacjeTekstowe.usunieteDuplikaty("abhdssssssssssssssssss"));
        System.out.println(OperacjeTekstowe.usunieteDuplikaty(""));
        System.out.println(OperacjeTekstowe.usunieteDuplikaty("s"));

    }
}