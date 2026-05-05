package sa0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3007e2;
import kotlin.C3353j2;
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
import l30.j0;
import l6.x;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import z30.p;

/* JADX INFO: compiled from: AccountLoginItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "b", "(Lo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final void b(o4.m mVar, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        final z30.a<j0> onClick = aVar;
        s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1415540462);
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
            i13 |= interfaceC3901qJ.G(onClick) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1415540462, i15, -1, "nl.kruidvat.customer.app.ui.account.common.AccountLoginItem (AccountLoginItem.kt:38)");
            }
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarR = x3.r(e3.r(j0Var.c(companion3, companion.k()), l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null), k00.a.g(32, interfaceC3901qJ, 6));
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_profile_logged_out, interfaceC3901qJ, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_profile_logged_out, interfaceC3901qJ, 6);
            r1.Companion companion4 = r1.INSTANCE;
            C3559x2.e(cVarC, strB, mVarR, companion4.h(), interfaceC3901qJ, z4.c.f91912g | 3072, 0);
            o4.m mVarR2 = e3.r(x3.h(j0Var.c(companion3, companion.k()), 0.0f, 1, null), l6.i.j(f11), l6.i.j(8), l6.i.j(f11), 0.0f, 8, null);
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_login, interfaceC3901qJ, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            o4.m mVarR3 = e3.r(x3.h(companion3, 0.0f, 1, null), l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null);
            float fG = k00.a.g(36, interfaceC3901qJ, 6);
            C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_button_text, interfaceC3901qJ, 6), new TextStyle(ce0.a.t0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), mVarR3, 0L, 0L, 0L, 0.0f, null, false, null, null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901qJ, 0, 0, (i15 << 6) & 7168, 8380408);
            onClick = aVar;
            interfaceC3901qJ = interfaceC3901qJ;
            C3353j2.h(x3.h(e3.r(companion3, 0.0f, l6.i.j(24), 0.0f, 0.0f, 13, null), 0.0f, 1, null), k00.a.g(1, interfaceC3901qJ, 6), companion4.e(), interfaceC3901qJ, 390, 0);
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
            interfaceC3878m4M.a(new p() { // from class: sa0.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.c(mVar2, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
