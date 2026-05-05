package kotlin;

import android.view.KeyEvent;
import com.adyen.threeds2.R;
import f5.a;
import f5.d;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, d2 = {"Lc3/c3;", "a", "Lc3/c3;", "()Lc3/c3;", "platformDefaultKeyMapping", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c3 f11642a = new a();

    /* JADX INFO: compiled from: KeyMapping.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"c3/e3$a", "Lc3/c3;", "Lf5/b;", "event", "Lc3/a3;", "a", "(Landroid/view/KeyEvent;)Lc3/a3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements c3 {
        a() {
        }

        @Override // kotlin.c3
        public a3 a(KeyEvent event) {
            a3 a3Var = null;
            if (d.f(event) && d.d(event)) {
                long jA = d.a(event);
                a.Companion companion = f5.a.INSTANCE;
                if (f5.a.G(jA, companion.k())) {
                    a3Var = a3.SELECT_LINE_LEFT;
                } else if (f5.a.G(jA, companion.l())) {
                    a3Var = a3.SELECT_LINE_RIGHT;
                } else if (f5.a.G(jA, companion.m())) {
                    a3Var = a3.SELECT_HOME;
                } else if (f5.a.G(jA, companion.j())) {
                    a3Var = a3.SELECT_END;
                }
            } else if (d.d(event)) {
                long jA2 = d.a(event);
                a.Companion companion2 = f5.a.INSTANCE;
                if (f5.a.G(jA2, companion2.k())) {
                    a3Var = a3.LINE_LEFT;
                } else if (f5.a.G(jA2, companion2.l())) {
                    a3Var = a3.LINE_RIGHT;
                } else if (f5.a.G(jA2, companion2.m())) {
                    a3Var = a3.HOME;
                } else if (f5.a.G(jA2, companion2.j())) {
                    a3Var = a3.END;
                }
            }
            return a3Var == null ? Function1.b().a(event) : a3Var;
        }
    }

    public static final c3 a() {
        return f11642a;
    }
}
