package kc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3341i5;
import kotlin.C3423nc;
import kotlin.C3437ob;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.KeyboardOptions;
import kotlin.Metadata;
import o4.m;
import t2.x3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: KVFormTextField.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008d\u0002\u0010#\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00172\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001a0\u001e2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u0012H\u0001¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"", "text", "label", "Lo4/m;", "modifier", "", "enabled", "Lc3/i3;", "keyboardOptions", "isError", "errorMsg", "Lc80/a;", "endIcon", "showMaxWidth", "Lt4/d0;", "focusRequester", "", "maxLength", "Lv3/ob;", "textFieldColors", "prefix", "Lc6/e1;", "visualTransformation", "Lkotlin/Function1;", "filter", "Lt4/k0;", "Ll30/j0;", "onFocusChange", "Lp4/x;", "contentType", "Lkotlin/Function2;", "", "onValueChange", "Lkotlin/Function0;", "onEndIconClick", "k", "(Ljava/lang/String;Ljava/lang/String;Lo4/m;ZLc3/i3;Ljava/lang/Boolean;Ljava/lang/String;Lc80/a;ZLt4/d0;Ljava/lang/Integer;Lv3/ob;Ljava/lang/String;Lc6/e1;Lz30/l;Lz30/l;Lp4/x;Lz30/p;Lz30/a;Lz3/q;III)V", "v", "(Lz3/q;I)Lv3/ob;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l3 {
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x024b A[PHI: r30
      0x024b: PHI (r30v11 int) = (r30v4 int), (r30v7 int), (r30v8 int) binds: [B:188:0x0249, B:196:0x025f, B:195:0x025c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final java.lang.String r73, final java.lang.String r74, o4.m r75, boolean r76, kotlin.KeyboardOptions r77, java.lang.Boolean r78, java.lang.String r79, c80.AccessibleIconParams r80, boolean r81, t4.d0 r82, java.lang.Integer r83, kotlin.C3437ob r84, java.lang.String r85, c6.e1 r86, z30.l<? super java.lang.String, java.lang.Boolean> r87, z30.l<? super t4.k0, l30.j0> r88, p4.x r89, z30.p<? super java.lang.String, java.lang.Object, l30.j0> r90, z30.a<l30.j0> r91, kotlin.InterfaceC3901q r92, final int r93, final int r94, final int r95) {
        /*
            Method dump skipped, instruction units count: 1406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.l3.k(java.lang.String, java.lang.String, o4.m, boolean, c3.i3, java.lang.Boolean, java.lang.String, c80.a, boolean, t4.d0, java.lang.Integer, v3.ob, java.lang.String, c6.e1, z30.l, z30.l, p4.x, z30.p, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(String str, Object obj) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1549255575, i11, -1, "nl.kruidvat.customer.app.ui.form.KVFormTextField.<anonymous> (KVFormTextField.kt:137)");
            }
            String str2 = str == null ? "" : str;
            long jG = l6.x.g(13);
            long jG2 = l6.x.g(16);
            String str3 = str2;
            C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.p0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(String str, String str2, o4.m mVar, boolean z11, KeyboardOptions keyboardOptions, Boolean bool, String str3, AccessibleIconParams accessibleIconParams, boolean z12, t4.d0 d0Var, Integer num, C3437ob c3437ob, String str4, c6.e1 e1Var, z30.l lVar, z30.l lVar2, p4.x xVar, z30.p pVar, z30.a aVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        k(str, str2, mVar, z11, keyboardOptions, bool, str3, accessibleIconParams, z12, d0Var, num, c3437ob, str4, e1Var, lVar, lVar2, xVar, pVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1731269904, i11, -1, "nl.kruidvat.customer.app.ui.form.KVFormTextField.<anonymous>.<anonymous> (KVFormTextField.kt:84)");
            }
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(AccessibleIconParams accessibleIconParams, final z30.a aVar, final String str, InterfaceC3901q interfaceC3901q, int i11) {
        float value;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1704507726, i11, -1, "nl.kruidvat.customer.app.ui.form.KVFormTextField.<anonymous>.<anonymous> (KVFormTextField.kt:99)");
            }
            m.Companion companion = o4.m.INSTANCE;
            l6.i size = accessibleIconParams.getSize();
            if (size == null) {
                interfaceC3901q.Y(1649388433);
                value = k00.a.g(28, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1649387937);
                interfaceC3901q.R();
                value = size.getValue();
            }
            o4.m mVarR = x3.r(companion, value);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: kc0.j3
                    @Override // z30.a
                    public final Object invoke() {
                        return l3.r(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarR, (z30.a) objE);
            boolean zX2 = interfaceC3901q.X(str);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: kc0.k3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l3.s(str, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            String strB = null;
            o4.m mVarD = u5.w.d(mVarL, false, (z30.l) objE2, 1, null);
            z4.c cVarC = s5.d.c(accessibleIconParams.getId(), interfaceC3901q, 0);
            v4.r1 tint = accessibleIconParams.getTint();
            long value2 = tint != null ? tint.getValue() : ce0.a.B();
            Integer contentDescription = accessibleIconParams.getContentDescription();
            if (contentDescription == null) {
                interfaceC3901q.Y(-408134887);
            } else {
                interfaceC3901q.Y(-408134886);
                strB = s5.f.b(contentDescription.intValue(), interfaceC3901q, 0);
            }
            interfaceC3901q.R();
            C3559x2.e(cVarC, strB, mVarD, value2, interfaceC3901q, z4.c.f91912g, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.l lVar, Integer num, z30.p pVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (x60.r.q0(it) || ((lVar == null || ((Boolean) lVar.invoke(it)).booleanValue()) && (num == null || it.length() <= num.intValue()))) {
            pVar.invoke(it, l30.j0.f45804a);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1196027036, i11, -1, "nl.kruidvat.customer.app.ui.form.KVFormTextField.<anonymous> (KVFormTextField.kt:122)");
            }
            ee0.f.f(str, null, 0L, null, new TextStyle(0L, l6.x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646105, null), null, null, null, 0L, null, 0, 0L, 0, false, 1, 0, l6.w.b(l6.x.g(10)), null, null, interfaceC3901q, 0, 1597440, 442350);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public static final C3437ob v(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1867142446, i11, -1, "nl.kruidvat.customer.app.ui.form.kvFormTextFieldColors (KVFormTextField.kt:170)");
        }
        C3341i5 c3341i5 = C3341i5.f78259a;
        r1.Companion companion = v4.r1.INSTANCE;
        long jG = companion.g();
        long jV0 = ce0.a.v0();
        long jU0 = ce0.a.u0();
        long jV02 = ce0.a.v0();
        long jV03 = ce0.a.v0();
        long jG2 = companion.g();
        long jU02 = ce0.a.u0();
        long jU03 = ce0.a.u0();
        long jU04 = ce0.a.u0();
        long jU05 = ce0.a.u0();
        long jG3 = companion.g();
        long jK = ce0.a.k();
        long jK2 = ce0.a.k();
        long jK3 = ce0.a.k();
        long jK4 = ce0.a.k();
        C3437ob c3437obH = c3341i5.h(jU03, jU0, ce0.a.u0(), jK2, jG2, jG, companion.g(), jG3, 0L, 0L, null, jU02, jV0, 0L, jK, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jU04, jV02, ce0.a.v0(), jK3, jU05, jV03, ce0.a.v0(), jK4, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC3901q, 14380470, 25008, 920349696, 6, 3072, 8365824, 4095);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3437obH;
    }
}
