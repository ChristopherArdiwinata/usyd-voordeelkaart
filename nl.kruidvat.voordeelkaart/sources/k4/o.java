package k4;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: SaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lk4/g;", "b", "(Lz3/q;I)Lk4/g;", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    public static final g b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(15454635, i11, -1, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:57)");
        }
        interfaceC3901q.Y(1967007413);
        Object[] objArr = new Object[0];
        v<m, ?> vVarA = m.INSTANCE.a();
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: k4.n
                @Override // z30.a
                public final Object invoke() {
                    return o.c();
                }
            };
            interfaceC3901q.w(objE);
        }
        m mVar = (m) d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 384);
        mVar.s((p) interfaceC3901q.Q(s.g()));
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m c() {
        return new m(null, 1, null);
    }
}
