package ph;

import com.adyen.threeds2.R;
import df.i;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: InstantPaymentConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ldf/i;", "", "paymentMethod", "Lph/c;", "a", "(Ldf/i;Ljava/lang/String;)Lph/c;", "instant_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final c a(i iVar, String paymentMethod) {
        s.i(iVar, "<this>");
        s.i(paymentMethod, "paymentMethod");
        return (c) iVar.k(paymentMethod);
    }

    public static /* synthetic */ c b(i iVar, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "GLOBAL_INSTANT_CONFIG_KEY";
        }
        return a(iVar, str);
    }
}
