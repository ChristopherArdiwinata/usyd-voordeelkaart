package gb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.m;
import t2.e3;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: RestoreEntryComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "", "text", "Lkotlin/Function0;", "Ll30/j0;", "onRestore", "d", "(Lo4/m;Ljava/lang/String;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t1 {
    public static final void d(o4.m mVar, final String text, final z30.a<l30.j0> onRestore, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(onRestore, "onRestore");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1379766617);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(text) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onRestore) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1379766617, i13, -1, "nl.kruidvat.customer.app.ui.cart.entry.RestoreEntryComposable (RestoreEntryComposable.kt:27)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            mVar2 = mVar3;
            C3232b1.b(mVar2, b3.g.c(l6.i.j(8)), C3571y0.f79730a.b(ce0.a.E0(), 0L, 0L, 0L, interfaceC3901q2, (C3571y0.f79731b << 12) | 6, 14), null, null, h4.m.e(-1673693621, true, new z30.q() { // from class: gb0.r1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return t1.e(text, onRestore, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, (i13 & 14) | 196608, 24);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        final o4.m mVar4 = mVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: gb0.s1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t1.g(mVar4, text, onRestore, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(String str, final z30.a aVar, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1673693621, i11, -1, "nl.kruidvat.customer.app.ui.cart.entry.RestoreEntryComposable.<anonymous> (RestoreEntryComposable.kt:33)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarH = x3.h(e3.n(companion, l6.i.j(16)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.h(), o4.e.INSTANCE.i(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.r(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 24960, 110590);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: gb0.q1
                    @Override // z30.a
                    public final Object invoke() {
                        return t1.f(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarP = n2.f0.p(companion, false, null, null, null, (z30.a) objE, 15, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_restore, interfaceC3901q, 6), mVarP, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.r(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16642008, null), interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.y();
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
    public static final l30.j0 g(o4.m mVar, String str, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, str, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
