package rv;

import com.adyen.threeds2.R;
import cx.x;
import dt.d0;
import java.util.Map;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: options.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000bB\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"Lrv/k;", "", "Ldt/l;", "", "Lcx/x;", "options", "<init>", "(Ldt/l;)V", "Lkotlin/Function2;", "Ll30/j0;", "f", "a", "(Lz30/p;)V", "Ldt/l;", "b", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f66330c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final dt.l<String, x> options;

    static {
        dt.l lVarL = dt.l.l();
        kotlin.jvm.internal.s.h(lVarL, "of(...)");
        f66330c = new k(lVarL);
    }

    public k(dt.l<String, x> options) {
        kotlin.jvm.internal.s.i(options, "options");
        this.options = options;
    }

    public final void a(z30.p<? super String, ? super x, j0> f11) {
        kotlin.jvm.internal.s.i(f11, "f");
        d0 it = ((dt.m) this.options.entrySet()).iterator();
        kotlin.jvm.internal.s.h(it, "iterator(...)");
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            kotlin.jvm.internal.s.h(key, "<get-key>(...)");
            Object value = entry.getValue();
            kotlin.jvm.internal.s.h(value, "<get-value>(...)");
            f11.invoke(key, value);
        }
    }
}
