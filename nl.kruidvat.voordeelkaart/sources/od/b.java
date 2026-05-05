package od;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import nf.a;
import nf.g;
import nf.h;
import nf.i;
import ol.d0;
import pd.AwaitOutputData;

/* JADX INFO: compiled from: AwaitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u0007¨\u0006\b"}, d2 = {"Lod/b;", "Lnf/a;", "Lnf/c;", "Lnf/i;", "Lpd/a;", "Lnf/h;", "Lol/d0;", "Lnf/g;", "await_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends nf.a, nf.c, i<AwaitOutputData>, h, d0, g {

    /* JADX INFO: compiled from: AwaitDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static void a(b bVar, CheckoutException e11) {
            s.i(e11, "e");
            a.C0813a.a(bVar, e11);
        }
    }
}
