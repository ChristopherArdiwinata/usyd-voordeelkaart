package t4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusTargetModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lt4/s0;", "focusability", "Lkotlin/Function2;", "Lt4/k0;", "Ll30/j0;", "onFocusChange", "Lt4/m0;", "a", "(ILz30/p;)Lt4/m0;", "Lu4/g;", "c", "(Lt4/m0;)Lu4/g;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 {
    public static final m0 a(int i11, z30.p<? super k0, ? super k0, l30.j0> pVar) {
        return new o0(i11, false, pVar, null, 10, null);
    }

    public static /* synthetic */ m0 b(int i11, z30.p pVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = s0.INSTANCE.a();
        }
        if ((i12 & 2) != 0) {
            pVar = null;
        }
        return a(i11, pVar);
    }

    public static final u4.g c(m0 m0Var) {
        if (!m0Var.getNode().getIsAttached()) {
            return null;
        }
        k0 k0VarD0 = m0Var.d0();
        if (!k0VarD0.b()) {
            return null;
        }
        if (k0VarD0.a()) {
            kotlin.jvm.internal.s.g(m0Var, "null cannot be cast to non-null type androidx.compose.ui.focus.FocusTargetNode");
            return o0.i3((o0) m0Var, null, 1, null);
        }
        o0 o0VarM = n5.k.r(m0Var).getFocusOwner().m();
        if (o0VarM != null) {
            return o0VarM.h3(n5.k.o(m0Var));
        }
        return null;
    }
}
