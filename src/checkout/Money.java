package checkout;

import java.text.NumberFormat;
import java.util.Locale;

/** Display utility (not part of any pattern). */
public final class Money {
    private Money() {}
    public static String format(long amount) {
        NumberFormat nf = NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN"));
        return nf.format(amount) + " VND";
    }
}
