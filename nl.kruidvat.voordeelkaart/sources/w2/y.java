package w2;

import com.adyen.threeds2.R;
import kotlin.C3681p2;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lw2/i1;", "state", "Lkotlin/Function1;", "Lw2/x0;", "Ll30/j0;", "content", "Lkotlin/Function0;", "Lw2/s;", "c", "(Lw2/i1;Lz30/l;Lz3/q;I)Lz30/a;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {
    public static final z30.a<s> c(final i1 i1Var, z30.l<? super x0, l30.j0> lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1898306282, i11, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridItemProviderLambda (LazyGridItemProvider.kt:40)");
        }
        final InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(lVar, interfaceC3901q, (i11 >> 3) & 14);
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(i1Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            final InterfaceC3928t5 interfaceC3928t5D = C3837g5.d(C3837g5.o(), new z30.a() { // from class: w2.w
                @Override // z30.a
                public final Object invoke() {
                    return y.d(interfaceC3928t5P);
                }
            });
            objE = new kotlin.jvm.internal.d0(C3837g5.d(C3837g5.o(), new z30.a() { // from class: w2.x
                @Override // z30.a
                public final Object invoke() {
                    return y.e(interfaceC3928t5D, i1Var);
                }
            })) { // from class: w2.y.a
                @Override // g40.m
                public Object get() {
                    return ((InterfaceC3928t5) this.receiver).getValue();
                }
            };
            interfaceC3901q.w(objE);
        }
        g40.m mVar = (g40.m) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p d(InterfaceC3928t5 interfaceC3928t5) {
        return new p((z30.l) interfaceC3928t5.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v e(InterfaceC3928t5 interfaceC3928t5, i1 i1Var) {
        p pVar = (p) interfaceC3928t5.getValue();
        return new v(i1Var, pVar, new C3681p2(i1Var.C(), pVar));
    }
}
