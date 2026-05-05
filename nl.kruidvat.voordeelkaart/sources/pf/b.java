package pf;

import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: AmountFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lpf/b;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/math/BigDecimal;", "c", "(Lcom/adyen/checkout/components/core/Amount;)Ljava/math/BigDecimal;", "", "value", "", "currencyCode", "b", "(JLjava/lang/String;)Ljava/math/BigDecimal;", "", "a", "(Ljava/lang/String;)I", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f61434a = new b();

    private b() {
    }

    private final int a(String currencyCode) {
        String strK = new x60.o("[^A-Z]").k(currencyCode, "");
        Locale ROOT = Locale.ROOT;
        s.h(ROOT, "ROOT");
        String upperCase = strK.toUpperCase(ROOT);
        s.h(upperCase, "toUpperCase(...)");
        try {
            return df.j.INSTANCE.a(upperCase).getFractionDigits();
        } catch (CheckoutException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, upperCase + " is an unsupported currency. Falling back to information from java.util.Currency.", e11);
            }
            try {
                return f40.k.f(Currency.getInstance(upperCase).getDefaultFractionDigits(), 0);
            } catch (IllegalArgumentException e12) {
                sf.a aVar2 = sf.a.ERROR;
                b.Companion companion2 = sf.b.INSTANCE;
                if (!companion2.a().b(aVar2)) {
                    return 0;
                }
                String name2 = b.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                sf.b bVarA2 = companion2.a();
                bVarA2.a(aVar2, "CO." + name2, "Could not determine fraction digits for " + upperCase, e12);
                return 0;
            }
        }
    }

    private final BigDecimal b(long value, String currencyCode) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(value, a(currencyCode));
        s.h(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    public static final BigDecimal c(Amount amount) {
        s.i(amount, "amount");
        b bVar = f61434a;
        long value = amount.getValue();
        String currency = amount.getCurrency();
        s.f(currency);
        return bVar.b(value, currency);
    }
}
