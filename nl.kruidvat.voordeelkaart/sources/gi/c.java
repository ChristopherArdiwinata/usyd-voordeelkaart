package gi;

import com.adyen.threeds2.R;
import df.i;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MealVoucherFRConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldf/i;", "Lgi/b;", "a", "(Ldf/i;)Lgi/b;", "meal-voucher-fr_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final b a(i iVar) {
        s.i(iVar, "<this>");
        Iterator<T> it = a.f32481m.iterator();
        while (it.hasNext()) {
            b bVar = (b) iVar.k((String) it.next());
            if (bVar != null) {
                return bVar;
            }
        }
        return null;
    }
}
