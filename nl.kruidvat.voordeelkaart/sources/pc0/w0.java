package pc0;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3353j2;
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
import t2.x3;

/* JADX INFO: compiled from: MainTabNavigationBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aU\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0083\u0001\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lo4/m;", "modifier", "Lpc0/p;", "currentTab", "", "cartQuantity", "Lkotlin/Function1;", "Ll30/j0;", "onSelect", "onReselect", "m", "(Lo4/m;Lpc0/p;ILz30/l;Lz30/l;Lz3/q;II)V", "", "text", "Lz4/c;", "icon", "", "isSelected", "showDot", "innerText", "accessibleInnerText", "Ll6/i;", "iconSize", "accessibilityPosition", "Lkotlin/Function0;", "onClick", "onAccessibilityLongClick", "s", "(Lo4/m;Ljava/lang/String;Lz4/c;ZZLjava/lang/String;Ljava/lang/String;FLjava/lang/String;Lz30/a;Lz30/a;Lz3/q;III)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w0 {
    public static final void m(o4.m mVar, p pVar, final int i11, final z30.l<? super p, l30.j0> onSelect, final z30.l<? super p, l30.j0> onReselect, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        int i15;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        final p pVar2;
        final p pVar3;
        kotlin.jvm.internal.s.i(onSelect, "onSelect");
        kotlin.jvm.internal.s.i(onReselect, "onReselect");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-500264000);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        int i17 = i13 & 2;
        if (i17 != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.d(pVar == null ? -1 : pVar.ordinal()) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i15 = i11;
            i14 |= interfaceC3901qJ.d(i15) ? 256 : 128;
        } else {
            i15 = i11;
        }
        if ((i12 & 3072) == 0) {
            i14 |= interfaceC3901qJ.G(onSelect) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(onReselect) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i14 & 9363) != 9362, i14 & 1)) {
            o4.m mVar4 = i16 != 0 ? o4.m.INSTANCE : mVar2;
            p pVar4 = i17 != 0 ? null : pVar;
            if (C3804c0.m()) {
                C3804c0.q(-500264000, i14, -1, "nl.kruidvat.customer.app.ui.main.MainTabNavigationBar (MainTabNavigationBar.kt:72)");
            }
            final Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarI = t2.j.f70622a.i();
            o4.m mVar5 = mVar4;
            o4.m mVarI = x3.i(x3.h(n2.j.d(mVar4, ce0.a.e0(), null, 2, null), 0.0f, 1, null), l6.i.j(70));
            boolean zG = ((i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | ((i14 & 896) == 256) | ((57344 & i14) == 16384) | ((i14 & 7168) == 2048) | interfaceC3901qJ.G(context);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                pVar3 = pVar4;
                final int i18 = i15;
                z30.l lVar = new z30.l() { // from class: pc0.t0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return w0.n(pVar3, i18, onReselect, onSelect, context, (v2.r0) obj);
                    }
                };
                interfaceC3901qJ.w(lVar);
                objE = lVar;
            } else {
                pVar3 = pVar4;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            v2.e.h(mVarI, null, null, false, fVarI, cVarI, null, false, null, (z30.l) objE, interfaceC3901q2, 221184, 462);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            pVar2 = pVar3;
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
            pVar2 = pVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: pc0.u0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return w0.r(mVar3, pVar2, i11, onSelect, onReselect, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(final p pVar, final int i11, final z30.l lVar, final z30.l lVar2, final Context context, v2.r0 r0Var) {
        v2.r0 LazyRow = r0Var;
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        final int i12 = 0;
        for (p pVar2 : p.c()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.u.x();
            }
            final p pVar3 = pVar2;
            v2.r0.g(LazyRow, null, null, h4.m.c(121853100, true, new z30.q() { // from class: pc0.v0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w0.o(pVar, pVar3, i11, i12, lVar, lVar2, context, (v2.f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            LazyRow = r0Var;
            i12 = i13;
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(p pVar, final p pVar2, int i11, int i12, final z30.l lVar, final z30.l lVar2, final Context context, v2.f item, InterfaceC3901q interfaceC3901q, int i13) {
        String strA;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i13 & 17) != 16, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(121853100, i13, -1, "nl.kruidvat.customer.app.ui.main.MainTabNavigationBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainTabNavigationBar.kt:86)");
            }
            final boolean z11 = pVar == pVar2;
            final String strB = s5.f.b(pVar2.getLabel(), interfaceC3901q, 0);
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarG = x3.g(companion, 0.2f);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.h(), o4.e.INSTANCE.g(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarG);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float f11 = 2;
            C3353j2.h(x3.w(s4.f.a(s4.a.a(companion, z11 ? 1.0f : 0.0f), b3.g.e(0.0f, 0.0f, l6.i.j(f11), l6.i.j(f11), 3, null)), l6.i.j(64)), k00.a.g(3, interfaceC3901q, 6), ce0.a.H(), interfaceC3901q, 384, 0);
            z4.c cVarC = s5.d.c(pVar2.getIcon(), interfaceC3901q, 0);
            p pVar3 = p.CART;
            String strValueOf = pVar2 == pVar3 ? String.valueOf(i11) : null;
            if (pVar2 == pVar3) {
                interfaceC3901q.Y(1542741723);
                strA = s5.f.a(nl.kruidvat.voordeelkaart.R.plurals.accessibility_tab_cart_products, i11, new Object[]{Integer.valueOf(i11)}, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1543011888);
                interfaceC3901q.R();
                strA = null;
            }
            boolean z12 = pVar2 == pVar3 && i11 > 0;
            String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_list_index, new Object[]{Integer.valueOf(i12 + 1), Integer.valueOf(p.c().size())}, interfaceC3901q, 6);
            o4.m mVarF = x3.f(companion, 0.0f, 1, null);
            boolean zB = interfaceC3901q.b(z11) | interfaceC3901q.X(lVar) | interfaceC3901q.d(pVar2.ordinal()) | interfaceC3901q.X(lVar2);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: pc0.l0
                    @Override // z30.a
                    public final Object invoke() {
                        return w0.p(z11, lVar, pVar2, lVar2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            boolean zG = interfaceC3901q.G(context) | interfaceC3901q.X(strB);
            Object objE2 = interfaceC3901q.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: pc0.m0
                    @Override // z30.a
                    public final Object invoke() {
                        return w0.q(context, strB);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            s(mVarF, strB, cVarC, z11, z12, strValueOf, strA, 0.0f, strC, aVar, (z30.a) objE2, interfaceC3901q, 6 | (z4.c.f91912g << 6), 0, 128);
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
    public static final l30.j0 p(boolean z11, z30.l lVar, p pVar, z30.l lVar2) {
        if (z11) {
            lVar.invoke(pVar);
        } else {
            lVar2.invoke(pVar);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(Context context, String str) {
        Toast.makeText(context, str, 0).show();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, p pVar, int i11, z30.l lVar, z30.l lVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        m(mVar, pVar, i11, lVar, lVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void s(o4.m r78, final java.lang.String r79, final z4.c r80, final boolean r81, final boolean r82, java.lang.String r83, java.lang.String r84, float r85, java.lang.String r86, final z30.a<l30.j0> r87, z30.a<l30.j0> r88, kotlin.InterfaceC3901q r89, final int r90, final int r91, final int r92) {
        /*
            Method dump skipped, instruction units count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pc0.w0.s(o4.m, java.lang.String, z4.c, boolean, boolean, java.lang.String, java.lang.String, float, java.lang.String, z30.a, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(boolean z11, Context context, String str, String str2, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.h());
        u5.g0.b0(semantics, (z11 ? context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_tab_selected) : "") + " " + str + ", " + str2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        if (str != null) {
            u5.g0.b0(semantics, str);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(float f11, x4.f drawBehind) {
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        x4.f.Z0(drawBehind, ce0.a.F(), drawBehind.O1(l6.i.j(f11 / 10)), 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(o4.m mVar, String str, z4.c cVar, boolean z11, boolean z12, String str2, String str3, float f11, String str4, z30.a aVar, z30.a aVar2, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s(mVar, str, cVar, z11, z12, str2, str3, f11, str4, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }
}
