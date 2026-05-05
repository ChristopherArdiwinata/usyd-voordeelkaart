package qc0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3246c0;
import kotlin.C3364jd;
import kotlin.C3423nc;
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
import kotlin.lf;
import kotlin.pd;
import l30.j0;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.x;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: BlackFridayMaintenanceScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aE\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "Lqc0/a;", "params", "Lkotlin/Function0;", "Ll30/j0;", "onRetry", "Lkotlin/Function1;", "", "onOpenUrl", "e", "(Lo4/m;Lqc0/a;Lz30/a;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final void e(o4.m mVar, final BlackFridayMaintenanceParams blackFridayMaintenanceParams, final z30.a<j0> onRetry, final z30.l<? super String, j0> onOpenUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onRetry, "onRetry");
        kotlin.jvm.internal.s.i(onOpenUrl, "onOpenUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2099668337);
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
            i13 |= interfaceC3901qJ.X(blackFridayMaintenanceParams) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onRetry) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-2099668337, i13, -1, "nl.kruidvat.customer.app.ui.maintenance.BlackFridayMaintenanceScreen (BlackFridayMaintenanceScreen.kt:55)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(mVar4, h4.m.e(137902464, true, new z30.p() { // from class: qc0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.f(blackFridayMaintenanceParams, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, ce0.a.a0(), 0L, null, false, false, false, null, null, null, null, null, null, null, h4.m.e(-643318841, true, new z30.r() { // from class: qc0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return f.h(blackFridayMaintenanceParams, onRetry, (x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (i13 & 14) | 1572912, 805306368, 524220);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: qc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.i(mVar3, blackFridayMaintenanceParams, onRetry, onOpenUrl, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(final BlackFridayMaintenanceParams blackFridayMaintenanceParams, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(137902464, i11, -1, "nl.kruidvat.customer.app.ui.maintenance.BlackFridayMaintenanceScreen.<anonymous> (BlackFridayMaintenanceScreen.kt:60)");
            }
            C3246c0.o(h4.m.e(463190203, true, new z30.p() { // from class: qc0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.g(blackFridayMaintenanceParams, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, null, null, 0.0f, null, C3364jd.f78397a.i(ce0.a.a0(), 0L, 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 18) | 6, 62), null, interfaceC3901q, 6, 190);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(BlackFridayMaintenanceParams blackFridayMaintenanceParams, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(463190203, i11, -1, "nl.kruidvat.customer.app.ui.maintenance.BlackFridayMaintenanceScreen.<anonymous>.<anonymous> (BlackFridayMaintenanceScreen.kt:65)");
            }
            String header = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getHeader() : null;
            if (header == null) {
                interfaceC3901q.Y(-830534502);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-830534501);
                C3126q1.b(header, x3.i(x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(32)), null, null, InterfaceC2414l.INSTANCE.c(), null, null, interfaceC3901q, 221232, 76);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(BlackFridayMaintenanceParams blackFridayMaintenanceParams, z30.a aVar, x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        m.Companion companion;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q2.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-643318841, i11, -1, "nl.kruidvat.customer.app.ui.maintenance.BlackFridayMaintenanceScreen.<anonymous> (BlackFridayMaintenanceScreen.kt:79)");
            }
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarF = x3.f(companion2, 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarF);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            e.b bVarG = companion3.g();
            o4.m mVarI = v2.i(i0.e(j0Var, x3.h(companion2, 0.0f, 1, null), 1.0f, false, 2, null), v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), bVarG, interfaceC3901q2, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarI);
            z30.a<n5.g> aVarB2 = companion4.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB2);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            String image = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getImage() : null;
            if (image == null) {
                interfaceC3901q2.Y(-188752145);
            } else {
                interfaceC3901q2.Y(-188752144);
                C3126q1.b(image, x3.h(companion2, 0.0f, 1, null), null, null, InterfaceC2414l.INSTANCE.d(), null, null, interfaceC3901q, 221232, 76);
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var2 = j0.f45804a;
            }
            interfaceC3901q2.R();
            String title = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getTitle() : null;
            if (title == null) {
                interfaceC3901q2.Y(-188423390);
                interfaceC3901q2.R();
                companion = companion2;
            } else {
                interfaceC3901q2.Y(-188423389);
                long jC = ce0.b.c();
                long jM = ce0.b.m();
                companion = companion2;
                C3423nc.o(title, e3.p(companion2, l6.i.j(16), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jC, new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.h(), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jM, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 48, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var3 = j0.f45804a;
                interfaceC3901q2.R();
            }
            String subtitle = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getSubtitle() : null;
            if (subtitle == null) {
                interfaceC3901q2.Y(-187743188);
            } else {
                interfaceC3901q2.Y(-187743187);
                long jE = ce0.b.e();
                long jO = ce0.b.o();
                C3423nc.o(subtitle, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jE, new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.j(), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jO, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 0, 0, 131070);
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var4 = j0.f45804a;
            }
            interfaceC3901q2.R();
            String button = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getButton() : null;
            if (button == null) {
                interfaceC3901q2.Y(963797419);
                button = s5.f.b(nl.kruidvat.voordeelkaart.R.string.maintenance_action_black_friday, interfaceC3901q2, 6);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(963796117);
                interfaceC3901q2.R();
            }
            String str = button;
            float f11 = 16;
            m.Companion companion5 = companion;
            C3007e2.h(str, new TextStyle(ce0.a.s(), ce0.b.a(), new FontWeight(700), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null), e3.o(companion5, l6.i.j(f11), l6.i.j(32)), ce0.a.Y(), 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 3456, 0, 0, 8388592);
            interfaceC3901q.y();
            interfaceC3901q.Y(950136256);
            String tipTitle = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getTipTitle() : null;
            String tipContent = blackFridayMaintenanceParams != null ? blackFridayMaintenanceParams.getTipContent() : null;
            if (tipTitle != null && tipContent != null) {
                C3423nc.o(tipTitle, e3.r(e3.p(n2.j.d(x3.h(companion5, 0.0f, 1, null), ce0.a.c(), null, 2, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(8), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(20), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.2d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(26), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 48, 0, 131068);
                lf.h(tipContent, e3.r(e3.p(n2.j.d(x3.h(companion5, 0.0f, 1, null), ce0.a.c(), null, 2, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), new TextStyle(ce0.a.u0(), ce0.b.a(), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, ce0.b.f(), null, null, null, 0L, null, null, null, 0, 0, ce0.b.k(), null, null, null, 0, 0, null, 16645976, null), true, interfaceC3901q, 3120, 0);
                j0 j0Var5 = j0.f45804a;
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(o4.m mVar, BlackFridayMaintenanceParams blackFridayMaintenanceParams, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, blackFridayMaintenanceParams, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
