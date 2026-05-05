package xb0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.k;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import t2.q3;
import t2.u3;
import u5.l;
import x5.TextStyle;

/* JADX INFO: compiled from: ForgottenEmailScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aQ\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "phoneNumber", "Lkotlin/Function0;", "Ll30/j0;", "onOpenCustomService", "onCallCustomerService", "onCancel", "r", "(Lo4/m;Ljava/lang/String;Lz30/a;Lz30/a;Lz30/a;Lz3/q;II)V", "l", "(Ljava/lang/String;Lz30/a;Lz30/a;Lz3/q;I)V", "", "isTalkbackEnabled", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {
    private static final void l(String str, final z30.a<l30.j0> aVar, final z30.a<l30.j0> aVar2, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final String str2 = str;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(278331574);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(str2) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(aVar2) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(278331574, i12, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.AccessibleTextWithLinks (ForgottenEmailScreen.kt:227)");
            }
            TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
            final String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_forgotten_email_link, new Object[]{s5.f.b(nl.kruidvat.voordeelkaart.R.string.customer_service_livechat, interfaceC3901qJ, 6), str2}, interfaceC3901qJ, 6);
            t2.j jVar = t2.j.f70622a;
            j.f fVarR = jVar.r(l6.i.j(0));
            m.Companion companion = o4.m.INSTANCE;
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion2.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, companion);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.customer_service_info, interfaceC3901qJ, 6);
            boolean zX = interfaceC3901qJ.X(strC);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xb0.z
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d0.m(strC, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3423nc.o(strB, u5.w.d(companion, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(l6.i.j(4)), companion2.l(), interfaceC3901qJ, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.customer_service_livechat, interfaceC3901qJ, 6);
            long jS0 = ce0.a.s0();
            k.Companion companion4 = i6.k.INSTANCE;
            TextStyle textStyleC = TextStyle.c(textStyle, jS0, 0L, null, null, null, null, null, 0L, null, null, null, 0L, companion4.d(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773118, null);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.customer_service_livechat, interfaceC3901qJ, 6);
            l.Companion companion5 = u5.l.INSTANCE;
            u5.l lVarJ = u5.l.j(companion5.a());
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: xb0.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.n(aVar);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3423nc.o(strB2, n2.f0.p(companion, false, strB3, lVarJ, null, (z30.a) objE2, 9, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleC, interfaceC3901qJ, 0, 0, 131068);
            String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.customer_service_phone, interfaceC3901qJ, 6);
            boolean zX2 = interfaceC3901qJ.X(strC);
            Object objE3 = interfaceC3901qJ.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.l() { // from class: xb0.b0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d0.o(strC, (u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            C3423nc.o(strB4, u5.w.d(companion, false, (z30.l) objE3, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
            TextStyle textStyleC2 = TextStyle.c(textStyle, ce0.a.s0(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, companion4.d(), null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16773118, null);
            u5.l lVarJ2 = u5.l.j(companion5.a());
            boolean z12 = (i12 & 896) == 256;
            Object objE4 = interfaceC3901qJ.E();
            if (z12 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.a() { // from class: xb0.c0
                    @Override // z30.a
                    public final Object invoke() {
                        return d0.p(aVar2);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            str2 = str;
            C3423nc.o(str2, n2.f0.p(companion, false, str2, lVarJ2, null, (z30.a) objE4, 9, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleC2, interfaceC3901q2, i12 & 14, 0, 131068);
            interfaceC3901q2.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: xb0.t
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d0.q(str2, aVar, aVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(String str, z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(str, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(o4.m r102, final java.lang.String r103, z30.a<l30.j0> r104, z30.a<l30.j0> r105, z30.a<l30.j0> r106, kotlin.InterfaceC3901q r107, final int r108, final int r109) {
        /*
            Method dump skipped, instruction units count: 2035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xb0.d0.r(o4.m, java.lang.String, z30.a, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u() {
        return l30.j0.f45804a;
    }

    private static final boolean v(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, String str, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(mVar, str, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
