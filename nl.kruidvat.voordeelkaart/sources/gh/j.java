package gh;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GooglePayConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldf/i;", "Lgh/i;", "a", "(Ldf/i;)Lgh/i;", "googlepay_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final i a(df.i iVar) {
        s.i(iVar, "<this>");
        Iterator<T> it = g.f32396i.iterator();
        while (it.hasNext()) {
            i iVar2 = (i) iVar.k((String) it.next());
            if (iVar2 != null) {
                return iVar2;
            }
        }
        return null;
    }
}
