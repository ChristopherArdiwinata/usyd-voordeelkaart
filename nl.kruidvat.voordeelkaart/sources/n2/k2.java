package n2;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3860k0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: Overscroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ln2/h2;", "d", "(Lz3/q;I)Ln2/h2;", "Lz3/l3;", "Ln2/i2;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "LocalOverscrollFactory", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<i2> f50687a = C3881n0.i(new z30.l() { // from class: n2.j2
        @Override // z30.l
        public final Object invoke(Object obj) {
            return k2.b((InterfaceC3860k0) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final i2 b(InterfaceC3860k0 interfaceC3860k0) {
        return g.b(interfaceC3860k0);
    }

    public static final AbstractC3870l3<i2> c() {
        return f50687a;
    }

    public static final h2 d(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(282942128);
        if (C3804c0.m()) {
            C3804c0.q(282942128, i11, -1, "androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)");
        }
        i2 i2Var = (i2) interfaceC3901q.Q(f50687a);
        if (i2Var == null) {
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return null;
        }
        boolean zX = interfaceC3901q.X(i2Var);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = i2Var.a();
            interfaceC3901q.w(objE);
        }
        h2 h2Var = (h2) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return h2Var;
    }
}
