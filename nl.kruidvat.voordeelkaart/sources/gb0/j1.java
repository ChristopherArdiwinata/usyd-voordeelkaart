package gb0;

import com.adyen.threeds2.R;
import kotlin.C3022f7;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.e;
import o4.m;
import t2.e3;
import t2.x3;
import v4.r1;

/* JADX INFO: compiled from: FastlaneLabelComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onInfoClick", "d", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j1 {
    public static final void d(final o4.m mVar, final z30.a<l30.j0> onInfoClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        kotlin.jvm.internal.s.i(onInfoClick, "onInfoClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(290389442);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onInfoClick) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(290389442, i13, -1, "nl.kruidvat.customer.app.ui.cart.entry.FastlaneLabelComposable (FastlaneLabelComposable.kt:28)");
            }
            e.Companion companion = o4.e.INSTANCE;
            int i15 = (i13 & 14) | 1769856;
            o4.m mVar2 = mVar;
            j00.q.q(mVar2, null, companion.i(), null, null, companion.g(), h4.m.e(-276797931, true, new z30.r() { // from class: gb0.h1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return j1.e(onInfoClick, (j00.r) obj, ((Boolean) obj2).booleanValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, i15, 26);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: gb0.i1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j1.g(mVar, onInfoClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(final z30.a aVar, j00.r RowColumnAccessibility, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(RowColumnAccessibility) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-276797931, i12, -1, "nl.kruidvat.customer.app.ui.cart.entry.FastlaneLabelComposable.<anonymous> (FastlaneLabelComposable.kt:36)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_fastlane_product_badge, interfaceC3901q, 6);
            r1.Companion companion = v4.r1.INSTANCE;
            long jI = companion.i();
            long jA = companion.a();
            m.Companion companion2 = o4.m.INSTANCE;
            C3022f7.d(RowColumnAccessibility.a(companion2, 1.0f, false), strB, jI, jA, null, 0, interfaceC3901q, 28032, 32);
            o4.m mVarA = s4.f.a(e3.r(x3.r(companion2, k00.a.g(24, interfaceC3901q, 6)), l6.i.j(4), 0.0f, 0.0f, 0.0f, 14, null), b3.g.f());
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: gb0.g1
                    @Override // z30.a
                    public final Object invoke() {
                        return j1.f(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_more_info, interfaceC3901q, 6), ee0.l0.l(mVarA, (z30.a) objE), ce0.a.x0(), interfaceC3901q, z4.c.f91912g | 3072, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
