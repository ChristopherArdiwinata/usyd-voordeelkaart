package oi;

import com.adyen.threeds2.R;
import df.i;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MolpayConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldf/i;", "Loi/c;", "a", "(Ldf/i;)Loi/c;", "molpay_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final c a(i iVar) {
        s.i(iVar, "<this>");
        Iterator<T> it = a.f58106i.iterator();
        while (it.hasNext()) {
            c cVar = (c) iVar.k((String) it.next());
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }
}
