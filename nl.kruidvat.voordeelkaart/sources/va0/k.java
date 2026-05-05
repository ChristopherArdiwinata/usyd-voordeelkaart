package va0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3007e2;
import kotlin.C3185w5;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import n5.g;
import o4.m;
import t2.e3;
import t2.f0;
import t2.x3;
import v4.r1;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: AccountDeletionSheet.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onDeleteAccount", "onDismiss", "o", "(Lo4/m;Lz30/a;Lz30/a;Lz3/q;II)V", "h", "(Lo4/m;Lz30/a;Lz3/q;II)V", "", "showDeleteAccountDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    private static final void h(m mVar, final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1014393562);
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
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        int i15 = i13;
        if (interfaceC3901qJ.q((i15 & 19) != 18, i15 & 1)) {
            m mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1014393562, i15, -1, "nl.kruidvat.customer.app.ui.account.details.deletion.AccountDeletionScreen (AccountDeletionSheet.kt:51)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            float f11 = 16;
            m mVarN = e3.n(mVar3, l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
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
            m mVar4 = mVar3;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_warning, interfaceC3901qJ, 6), "warning icon", null, r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
            m.Companion companion3 = m.INSTANCE;
            m mVarR = e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_title, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            m mVarR2 = e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_hint, interfaceC3901qJ, 6), mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            m mVarH = x3.h(e3.r(companion3, 0.0f, l6.i.j(f11), 0.0f, l6.i.j(f11), 5, null), 0.0f, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_button, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.t0(), x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: va0.g
                    @Override // z30.a
                    public final Object invoke() {
                        return k.k(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            boolean z11 = true;
            C3007e2.h(strB, textStyle, mVarH, 0L, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901qJ, 384, 0, 3072, 8388600);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (i(interfaceC3848i2)) {
                interfaceC3901qJ.Y(-406934460);
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_confirmation_title, interfaceC3901qJ, 6);
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_confirmation_content, interfaceC3901qJ, 6);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.delete_profile_button, interfaceC3901qJ, 6);
                long jQ = ce0.a.Q();
                String strB5 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_logout_button_abort, interfaceC3901qJ, 6);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: va0.h
                        @Override // z30.a
                        public final Object invoke() {
                            return k.l(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                z30.a aVar2 = (z30.a) objE3;
                if ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) != 32) {
                    z11 = false;
                }
                Object objE4 = interfaceC3901qJ.E();
                if (z11 || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: va0.i
                        @Override // z30.a
                        public final Object invoke() {
                            return k.m(aVar, interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                C3185w5.h(null, strB2, strB3, strB4, strB5, 0L, 0L, 0L, jQ, 0L, aVar2, (z30.a) objE4, interfaceC3901qJ, 100663296, 6, 737);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-410680996);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: va0.j
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.n(mVar2, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean i(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void j(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        j(interfaceC3848i2, false);
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void o(m mVar, final z30.a<j0> onDeleteAccount, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        s.i(onDeleteAccount, "onDeleteAccount");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2020191699);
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
            i13 |= interfaceC3901qJ.G(onDeleteAccount) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            final m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(2020191699, i13, -1, "nl.kruidvat.customer.app.ui.account.details.deletion.AccountDeletionSheet (AccountDeletionSheet.kt:38)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: va0.d
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(k.p((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            mVar3 = mVar4;
            a9.p(null, C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, onDismiss, null, null, null, null, h4.m.e(-111913765, true, new r() { // from class: va0.e
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return k.q(mVar4, onDeleteAccount, (m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 0, (i13 << 9) & 458752, 6, 1015805);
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
            interfaceC3878m4M.a(new p() { // from class: va0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.r(mVar3, onDeleteAccount, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(m mVar, z30.a aVar, m unused$var$, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(unused$var$, "$unused$var$");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-111913765, i11, -1, "nl.kruidvat.customer.app.ui.account.details.deletion.AccountDeletionSheet.<anonymous> (AccountDeletionSheet.kt:46)");
            }
            h(mVar, aVar, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(m mVar, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
