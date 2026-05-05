package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.d3;

/* JADX INFO: compiled from: LayoutModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a'\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ln5/e0;", "Ll30/j0;", "d", "(Ln5/e0;)V", "a", "c", "b", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "e", "(Ln5/e0;Lz30/l;)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {
    public static final void a(e0 e0Var) {
        k.l(e0Var, h1.a(2)).j3();
    }

    public static final void b(e0 e0Var) {
        k.q(e0Var).S0();
    }

    public static final void c(e0 e0Var) {
        j0.I1(k.q(e0Var), false, 1, null);
    }

    public static final void d(e0 e0Var) {
        k.q(e0Var).h();
    }

    public static final void e(e0 e0Var, z30.l<? super d3, l30.j0> lVar) {
        f1 wrapped;
        if (e0Var.getNode().getIsAttached() && (wrapped = k.l(e0Var, h1.a(2)).getWrapped()) != null) {
            wrapped.U3(lVar, true);
        }
    }
}
