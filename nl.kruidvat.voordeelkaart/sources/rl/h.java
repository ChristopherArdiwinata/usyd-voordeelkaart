package rl;

import android.content.Context;
import com.adyen.checkout.components.core.Amount;
import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PayButtonFormatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\n2\b\b\u0003\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lrl/h;", "", "<init>", "()V", "Lcom/adyen/checkout/components/core/Amount;", "amount", "Ljava/util/Locale;", "locale", "Landroid/content/Context;", "localizedContext", "", "emptyAmountStringResId", "zeroAmountStringResId", "positiveAmountStringResId", "", "a", "(Lcom/adyen/checkout/components/core/Amount;Ljava/util/Locale;Landroid/content/Context;III)Ljava/lang/String;", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f65999a = new h();

    private h() {
    }

    public static /* synthetic */ String b(h hVar, Amount amount, Locale locale, Context context, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i11 = kl.h.f44856j;
        }
        int i15 = i11;
        if ((i14 & 16) != 0) {
            i12 = kl.h.f44853g;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = kl.h.f44857k;
        }
        return hVar.a(amount, locale, context, i15, i16, i13);
    }

    public final String a(Amount amount, Locale locale, Context localizedContext, int emptyAmountStringResId, int zeroAmountStringResId, int positiveAmountStringResId) {
        s.i(locale, "locale");
        s.i(localizedContext, "localizedContext");
        if (amount == null) {
            String string = localizedContext.getString(emptyAmountStringResId);
            s.f(string);
            return string;
        }
        if (pf.a.b(amount)) {
            String string2 = localizedContext.getString(zeroAmountStringResId);
            s.f(string2);
            return string2;
        }
        String string3 = localizedContext.getString(positiveAmountStringResId, pf.i.f61442a.b(amount, locale));
        s.f(string3);
        return string3;
    }
}
