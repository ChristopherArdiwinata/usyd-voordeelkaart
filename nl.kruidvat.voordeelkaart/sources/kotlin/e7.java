package kotlin;

import b6.FontWeight;
import com.adyen.threeds2.R;
import i6.j;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.j0;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z30.p;
import z4.c;

/* JADX INFO: compiled from: EmptyCartComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lfb0/g5;", "cartType", "Ll30/j0;", "b", "(Lo4/m;Lfb0/g5;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e7 {
    public static final void b(m mVar, final EnumC2024g5 cartType, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        s.i(cartType, "cartType");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1536568688);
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
            i13 |= interfaceC3901qJ.d(cartType.ordinal()) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1536568688, i13, -1, "nl.kruidvat.customer.app.ui.cart.EmptyCartComposable (EmptyCartComposable.kt:26)");
            }
            m mVarH = x3.h(mVar4, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarH);
            g.Companion companion = g.INSTANCE;
            a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            j0 j0Var = j0.f70646a;
            m.Companion companion2 = m.INSTANCE;
            m mVarR = x3.r(companion2, i.j(170));
            EnumC2024g5 enumC2024g5 = EnumC2024g5.ONLINE;
            C3559x2.e(d.c(cartType == enumC2024g5 ? 2131165531 : 2131165533, interfaceC3901qJ, 0), "empty basket icon", mVarR, r1.INSTANCE.h(), interfaceC3901qJ, c.f91912g | 3504, 0);
            m mVarR2 = e3.r(companion2, 0.0f, i.j(24), 0.0f, 0.0f, 13, null);
            String strB = f.b(cartType == enumC2024g5 ? nl.kruidvat.voordeelkaart.R.string.empty_cart_title : nl.kruidvat.voordeelkaart.R.string.empty_notes_list_title, interfaceC3901qJ, 0);
            long jG = x.g(21);
            long jG2 = x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight fontWeightK = companion3.k();
            long jU0 = ce0.a.u0();
            j.Companion companion4 = i6.j.INSTANCE;
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar4;
            C3423nc.o(strB, mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeightK, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
            m mVarR3 = e3.r(companion2, 0.0f, i.j((float) 0.5d), 0.0f, 0.0f, 13, null);
            C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.empty_cart_subtitle, interfaceC3901q2, 6), mVarR3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), companion3.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion4.a(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q2, 48, 0, 131068);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: fb0.d7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e7.c(mVar3, cartType, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(m mVar, EnumC2024g5 enumC2024g5, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, enumC2024g5, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
