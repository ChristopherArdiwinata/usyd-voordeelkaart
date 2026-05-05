package kotlin;

import com.adyen.threeds2.R;
import java.util.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ca0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CurrencyExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0011\u0010\u0003\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Ljava/util/Currency;", "a", "()Ljava/util/Currency;", "EURO", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1428i {
    public static final Currency a() {
        Currency currency = Currency.getInstance("EUR");
        s.h(currency, "getInstance(...)");
        return currency;
    }
}
