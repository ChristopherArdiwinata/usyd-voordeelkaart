package nc0;

import android.content.Context;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.C1426g;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: LoyaltyCardSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "cardNumber", "", "isFullBright", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "onCardNumberCopied", "v", "(Ljava/lang/String;ZLz30/a;Lz30/a;Lz3/q;II)V", "Lo4/m;", "modifier", "m", "(Lo4/m;Ljava/lang/String;ZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l1 {
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(o4.m r26, final java.lang.String r27, boolean r28, z30.a<l30.j0> r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc0.l1.m(o4.m, java.lang.String, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(final String str, final Context context, final z30.a aVar, final String str2, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(Card) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1210054451, i12, -1, "nl.kruidvat.customer.app.ui.home.LoyaltyCardScreen.<anonymous>.<anonymous> (LoyaltyCardSheet.kt:108)");
            }
            z4.c cVarC = s5.d.c(2131165362, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_koko, interfaceC3901q, 6);
            InterfaceC2414l interfaceC2414lD = InterfaceC2414l.INSTANCE.d();
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            float f11 = 32;
            float f12 = 16;
            n2.k1.c(cVarC, strB, e3.o(x3.h(Card.c(companion, companion2.g()), 0.0f, 1, null), l6.i.j(f12), l6.i.j(f11)), null, interfaceC2414lD, 0.0f, null, interfaceC3901q, z4.c.f91912g | 24576, 104);
            C3571y0 c3571y0 = C3571y0.f79730a;
            long jE0 = ce0.a.e0();
            int i13 = C3571y0.f79731b;
            C3232b1.b(Card.c(e3.n(companion, l6.i.j(f12)), companion2.g()), b3.g.c(ce0.b.r()), c3571y0.b(jE0, 0L, 0L, 0L, interfaceC3901q, (i13 << 12) | 6, 14), null, null, h4.m.e(199979291, true, new z30.q() { // from class: nc0.a1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l1.p(str, context, aVar, str2, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 196608, 24);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_screen_card_number_header, interfaceC3901q, 6) + ":", e3.n(Card.c(companion, companion2.g()), l6.i.j(f12)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), l6.x.g(24), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
            C3232b1.b(e3.r(Card.c(companion, companion2.g()), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null), b3.g.c(ce0.b.q()), c3571y0.b(ce0.a.e0(), 0L, 0L, 0L, interfaceC3901q, (i13 << 12) | 6, 14), null, null, h4.m.e(-1987868412, true, new z30.q() { // from class: nc0.b1
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return l1.s(str2, str, (t2.i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 196608, 24);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(final String str, final Context context, final z30.a aVar, final String str2, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(199979291, i11, -1, "nl.kruidvat.customer.app.ui.home.LoyaltyCardScreen.<anonymous>.<anonymous>.<anonymous> (LoyaltyCardSheet.kt:130)");
            }
            ee0.k.e(null, str, l6.i.j(ModuleDescriptor.MODULE_VERSION), null, null, null, interfaceC3901q, 384, 57);
            final String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, interfaceC3901q, 6);
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 8;
            o4.m mVarR = e3.r(e3.p(x3.h(companion, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null);
            boolean zG = interfaceC3901q.G(context) | interfaceC3901q.X(strB) | interfaceC3901q.X(str) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nc0.z0
                    @Override // z30.a
                    public final Object invoke() {
                        return l1.q(context, strB, str, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarR, (z30.a) objE);
            j.f fVarE = t2.j.f70622a.e();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarE, companion2.i(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarL);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            u3 u3Var = u3.f70811a;
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.g(12), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16645976, null);
            boolean zX = interfaceC3901q.X(str2);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: nc0.c1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l1.r(str2, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3423nc.o(str, u5.w.d(companion, false, (z30.l) objE2, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_copy, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.str_ada_copy, interfaceC3901q, 6), u3Var.c(x3.r(e3.p(companion, l6.i.j(12), 0.0f, 2, null), k00.a.g(16, interfaceC3901q, 6)), companion2.i()), 0L, interfaceC3901q, z4.c.f91912g, 8);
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
    public static final l30.j0 q(Context context, String str, String str2, z30.a aVar) {
        e90.a.f25306a.a(new n80.a("copy_card_number", null, "loyalty_card_widget", 2, null));
        C1426g.a(context, str, str2, aVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(final String str, String str2, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1987868412, i11, -1, "nl.kruidvat.customer.app.ui.home.LoyaltyCardScreen.<anonymous>.<anonymous>.<anonymous> (LoyaltyCardSheet.kt:203)");
            }
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(24), FontWeight.INSTANCE.f(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(30), null, null, null, 0, 0, null, 16613336, null);
            m.Companion companion = o4.m.INSTANCE;
            boolean zX = interfaceC3901q.X(str);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: nc0.d1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l1.t(str, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3423nc.o(str2, e3.o(u5.w.d(companion, false, (z30.l) objE, 1, null), l6.i.j(16), l6.i.j(8)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(o4.m mVar, String str, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        m(mVar, str, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void v(final java.lang.String r35, boolean r36, z30.a<l30.j0> r37, z30.a<l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc0.l1.v(java.lang.String, boolean, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(String str, boolean z11, z30.a aVar, o4.m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2091240223, i11, -1, "nl.kruidvat.customer.app.ui.home.LoyaltyCardSheet.<anonymous> (LoyaltyCardSheet.kt:68)");
            }
            m(modifier, str, z11, aVar, interfaceC3901q, i11 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(String str, boolean z11, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v(str, z11, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
