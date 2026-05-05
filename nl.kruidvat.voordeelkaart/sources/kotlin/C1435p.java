package kotlin;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.utils.m0;
import x60.r;

/* JADX INFO: renamed from: ca0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PriceExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u0007\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\r\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"", "value", "", "a", "(Ljava/lang/Double;)Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "f", "(Lcom/ovolab/asw/consumer2/network/model/Price;)Ljava/lang/String;", "e", "d", "Landroid/content/Context;", "context", "b", "(Lcom/ovolab/asw/consumer2/network/model/Price;Landroid/content/Context;)Ljava/lang/String;", "c", "g", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1435p {
    public static final String a(Double d11) {
        String string = new BigDecimal(d11 != null ? d11.doubleValue() : 0.0d).setScale(2, RoundingMode.HALF_UP).toString();
        s.h(string, "toString(...)");
        return string;
    }

    public static final String b(Price price, Context context) {
        String oldValueLabel;
        String strP;
        s.i(context, "context");
        if (price == null || (oldValueLabel = price.getOldValueLabel()) == null || (strP = r.P(oldValueLabel, ".", "_", false, 4, null)) == null) {
            return null;
        }
        return m0.INSTANCE.d(context, strP);
    }

    public static final String c(Price price, Context context) {
        String oldValueLabel;
        String strP;
        s.i(context, "context");
        if (price == null || (oldValueLabel = price.getOldValueLabel()) == null) {
            return null;
        }
        String str = oldValueLabel + ".description";
        if (str == null || (strP = r.P(str, ".", "_", false, 4, null)) == null) {
            return null;
        }
        return m0.INSTANCE.d(context, strP);
    }

    public static final String d(Price price) {
        Double oldValue;
        if (price == null || (oldValue = price.getOldValue()) == null) {
            return null;
        }
        return a(oldValue);
    }

    public static final String e(Price price) {
        return a(price != null ? price.getOldValue() : null);
    }

    public static final String f(Price price) {
        return a(price != null ? price.getValue() : null);
    }

    public static final String g(Price price) {
        Double value;
        if (price == null || (value = price.getValue()) == null) {
            return null;
        }
        double dDoubleValue = value.doubleValue();
        if (dDoubleValue == 0.0d) {
            return null;
        }
        return new BigDecimal(dDoubleValue).setScale(2, RoundingMode.HALF_UP).toString();
    }
}
