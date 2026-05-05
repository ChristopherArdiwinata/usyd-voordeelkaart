package androidx.view;

import com.adyen.threeds2.R;
import f70.e1;
import f70.w2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/s;", "a", "(Landroidx/lifecycle/Lifecycle;)Landroidx/lifecycle/s;", "coroutineScope", "lifecycle-common"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1416w {
    public static final AbstractC1412s a(Lifecycle lifecycle) {
        C1413t c1413t;
        s.i(lifecycle, "<this>");
        do {
            C1413t c1413t2 = (C1413t) lifecycle.c().b();
            if (c1413t2 != null) {
                return c1413t2;
            }
            c1413t = new C1413t(lifecycle, w2.b(null, 1, null).plus(e1.c().X1()));
        } while (!lifecycle.c().a(null, c1413t));
        c1413t.b();
        return c1413t;
    }
}
