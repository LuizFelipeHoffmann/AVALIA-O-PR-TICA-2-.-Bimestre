package adapter;

public final class CurrencyCodec {
    private CurrencyCodec() {}

    public static int toLegacy(String currency) {
        if (currency == null) return 0;
        switch (currency.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0;
        }
    }

    public static String fromLegacy(int code) {
        switch (code) {
            case 1: return "USD";
            case 2: return "EUR";
            case 3: return "BRL";
            default: return "UNK";
        }
    }
}
