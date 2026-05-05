package xc0;

import b3.RoundedCornerShape;
import com.adyen.threeds2.R;
import kotlin.C3232b1;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;

/* JADX INFO: compiled from: FreeProductsBannerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lo4/m;", "modifier", "Ll30/j0;", "b", "(Lo4/m;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {
    public static final void b(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1709526854);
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
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1709526854, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.FreeProductsBannerComposable (FreeProductsBannerComposable.kt:44)");
            }
            o4.m mVarD = n2.j.d(mVar3, ce0.a.f0(), null, 2, null);
            o4.m mVar4 = mVar3;
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), companion.i(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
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
            u3 u3Var = u3.f70811a;
            m.Companion companion3 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.y yVar = t2.y.f70889a;
            float f11 = 16;
            o4.m mVarR = e3.r(x3.g(companion3, 0.8f), l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(f11));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float fJ = l6.i.j(12);
            int i15 = C3571y0.f79731b;
            C3232b1.b(mVarR, roundedCornerShapeC, c3571y0.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901qJ, (i15 << 12) | 6, 14), c3571y0.c(fJ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901qJ, (i15 << 18) | 6, 62), null, j.f86927a.c(), interfaceC3901qJ, 196614, 16);
            o4.m mVarA = o4.t.a(yVar.j(s4.t.a(e3.r(companion3, 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), 150.0f), companion.c()), 2.0f);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech, interfaceC3901qJ, 6);
            long jC0 = ce0.a.c0();
            int i16 = z4.c.f91912g;
            C3559x2.e(cVarC, "speech", mVarA, jC0, interfaceC3901qJ, i16 | 3120, 0);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            n2.k1.c(s5.d.c(2131165797, interfaceC3901qJ, 6), "koko mascot", o4.t.a(t3.e(u3Var, x3.i(x3.w(companion3, l6.i.j(93)), l6.i.j(101)), 1.0f, false, 2, null), 2.0f), null, InterfaceC2414l.INSTANCE.f(), 0.0f, null, interfaceC3901qJ, i16 | 24624, 104);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xc0.o
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p.c(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
