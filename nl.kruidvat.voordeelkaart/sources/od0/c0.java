package od0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3126q1;
import kotlin.C3423nc;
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
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: ModifaceProductComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "name", "image", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "c", "(Ljava/lang/String;Ljava/lang/String;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {
    public static final void c(final String name, final String image, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(image, "image");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1836248457);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(name) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(image) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onClick) ? 256 : 128;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1836248457, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceProductComposable (ModifaceProductComposable.kt:30)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            e.c cVarI = o4.e.INSTANCE.i();
            m.Companion companion = o4.m.INSTANCE;
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: od0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return c0.d(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarN = t2.e3.n(n2.j.d(ee0.l0.l(companion, (z30.a) objE), ce0.a.c(), null, 2, null), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.u3 u3Var = t2.u3.f70811a;
            C3126q1.b(image, t2.x3.r(companion, l6.i.j(60)), null, null, null, null, null, interfaceC3901qJ, ((i13 >> 3) & 14) | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q2 = interfaceC3901qJ;
            C3423nc.o(name, t2.t3.e(u3Var, companion, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.39d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(19), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q2, i13 & 14, 0, 131068);
            n2.k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_kruidvat_action_24, interfaceC3901q2, 6), null, null, null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: od0.b0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c0.e(name, image, onClick, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(String str, String str2, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c(str, str2, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
