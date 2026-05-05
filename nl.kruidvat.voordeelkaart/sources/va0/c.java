package va0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.j;
import kotlin.C3007e2;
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
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import n5.g;
import o4.m;
import t2.e3;
import t2.f0;
import u5.g0;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: AccountDeleteSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onDeleteAccount", "c", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final void c(m mVar, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDeleteAccount = aVar;
        s.i(onDeleteAccount, "onDeleteAccount");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1903744449);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onDeleteAccount) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            m mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1903744449, i13, -1, "nl.kruidvat.customer.app.ui.account.details.deletion.AccountDeleteSection (AccountDeleteSection.kt:28)");
            }
            float f11 = 16;
            m mVarN = e3.n(mVar3, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: va0.a
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return c.d((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            m mVarD = w.d(companion2, false, (l) objE, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_delete_title, interfaceC3901qJ, 6);
            long jG = x.g(21);
            long jG2 = x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeight = new FontWeight(700);
            long jU0 = ce0.a.u0();
            j.Companion companion3 = i6.j.INSTANCE;
            m mVar4 = mVar3;
            C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(jU0, jG, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 0, 0, 131068);
            m mVarR = e3.r(companion2, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_delete_subtitle, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion3.a(), 0, x.g(20), null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 48, 0, 131068);
            m mVarO = e3.o(companion2, l6.i.j(f11), l6.i.j(f11));
            long jQ = ce0.a.Q();
            long jY = ce0.a.Y();
            float fJ = l6.i.j(1);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_details_delete_action, interfaceC3901qJ, 6);
            long jG3 = x.g(16);
            long jG4 = x.g(20);
            C3007e2.h(strB2, new TextStyle(ce0.a.Q(), jG3, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), mVarO, jY, 0L, jQ, fJ, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901qJ, 1772928, 0, (i13 << 6) & 7168, 8388496);
            onDeleteAccount = aVar;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: va0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(mVar2, onDeleteAccount, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
