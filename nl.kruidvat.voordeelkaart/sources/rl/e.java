package rl;

import com.adyen.threeds2.R;
import f70.o0;
import i70.l0;
import i70.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lf70/o0;", "scope", "Li70/g;", "Lol/j;", "paymentMethodViewFlow", "genericActionViewFlow", "initialValue", "Li70/l0;", "started", "Li70/p0;", "a", "(Lf70/o0;Li70/g;Li70/g;Lol/j;Li70/l0;)Li70/p0;", "ui-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final p0<ol.j> a(o0 scope, i70.g<? extends ol.j> paymentMethodViewFlow, i70.g<? extends ol.j> genericActionViewFlow, ol.j jVar, l0 started) {
        s.i(scope, "scope");
        s.i(paymentMethodViewFlow, "paymentMethodViewFlow");
        s.i(genericActionViewFlow, "genericActionViewFlow");
        s.i(started, "started");
        return pf.k.b(scope, started, jVar, paymentMethodViewFlow, i70.i.t(genericActionViewFlow, 1));
    }

    public static /* synthetic */ p0 b(o0 o0Var, i70.g gVar, i70.g gVar2, ol.j jVar, l0 l0Var, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            jVar = null;
        }
        if ((i11 & 16) != 0) {
            l0Var = l0.INSTANCE.d();
        }
        return a(o0Var, gVar, gVar2, jVar, l0Var);
    }
}
