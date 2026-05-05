package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import java.util.List;
import java.util.Map;
import k4.d;
import k4.g;
import k4.o;
import k4.p;
import k4.s;
import k4.v;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.j0;
import z30.a;
import z30.q;

/* JADX INFO: renamed from: x2.l2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: LazySaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lk4/g;", "Ll30/j0;", "content", "d", "(Lz30/q;Lz3/q;I)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3665l2 {
    public static final void d(final q<? super g, ? super InterfaceC3901q, ? super Integer, j0> qVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-709502251);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(qVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-709502251, i12, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:39)");
            }
            final p pVar = (p) interfaceC3901qJ.Q(s.g());
            final g gVarB = o.b(interfaceC3901qJ, 0);
            Object[] objArr = {pVar};
            v<C3649h2, Map<String, List<Object>>> vVarC = C3649h2.INSTANCE.c(pVar, gVarB);
            boolean zG = interfaceC3901qJ.G(pVar) | interfaceC3901qJ.G(gVarB);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a() { // from class: x2.i2
                    @Override // z30.a
                    public final Object invoke() {
                        return C3665l2.e(pVar, gVarB);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final C3649h2 c3649h2 = (C3649h2) d.e(objArr, vVarC, (a) objE, interfaceC3901qJ, 0);
            C3881n0.c(s.g().d(c3649h2), m.e(-412824043, true, new z30.p() { // from class: x2.j2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3665l2.f(qVar, c3649h2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, C3877m3.f91614i | 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: x2.k2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3665l2.g(qVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3649h2 e(p pVar, g gVar) {
        return new C3649h2(pVar, r0.i(), gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(q qVar, C3649h2 c3649h2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-412824043, i11, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            qVar.invoke(c3649h2, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(q qVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        d(qVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
