package kotlin;

import android.content.Context;
import b6.FontWeight;
import c80.AccessibleIconParams;
import ce0.c;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ee0.l0;
import i6.v;
import j00.r;
import kotlin.C1426g;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import n2.k1;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import o4.t;
import s5.d;
import s5.f;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.s2;
import t2.u3;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import v4.t1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: tb0.e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVLoyaltyCard.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aÍ\u0001\u0010\u0018\u001a\u00020\u00122\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a{\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010 \u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"", "loyaltyPoints", "", "cardNumber", "Lo4/m;", "modifier", "userName", "", "showBarCode", "showNumber", "showKokoCTA", "showKoko", "isOfflineMode", "Ll6/i;", "barcodeHeight", "barcodePadding", "showPointsAsterisk", "Lkotlin/Function0;", "Ll30/j0;", "onOpenClub", "Lkotlin/Function1;", "onOpenCard", "onCardNumberCopied", "trackingLocation", "E", "(Ljava/lang/Long;Ljava/lang/String;Lo4/m;Ljava/lang/String;ZZZZZFFZLz30/a;Lz30/l;Lz30/a;Ljava/lang/String;Lz3/q;III)V", "canCopy", "s", "(Ljava/lang/String;Lo4/m;ZZFFLz30/l;Lz30/a;Ljava/lang/String;Lz3/q;II)V", i.f21752m, "(Ljava/lang/String;)Ljava/lang/String;", "onAddToWallet", "B", "(Ljava/lang/String;FLz30/a;Lz30/a;Lz3/q;II)V", "isRow", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3013e8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(String str, m mVar, boolean z11, boolean z12, float f11, float f12, l lVar, a aVar, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(str, mVar, z11, z12, f11, f12, lVar, aVar, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(final java.lang.String r19, float r20, z30.a<l30.j0> r21, z30.a<l30.j0> r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3013e8.B(java.lang.String, float, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(String str, float f11, a aVar, a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        B(str, f11, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E(final java.lang.Long r76, final java.lang.String r77, o4.m r78, java.lang.String r79, boolean r80, boolean r81, boolean r82, boolean r83, boolean r84, float r85, float r86, boolean r87, z30.a<l30.j0> r88, z30.l<? super java.lang.String, l30.j0> r89, z30.a<l30.j0> r90, java.lang.String r91, kotlin.InterfaceC3901q r92, final int r93, final int r94, final int r95) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3013e8.E(java.lang.Long, java.lang.String, o4.m, java.lang.String, boolean, boolean, boolean, boolean, boolean, float, float, boolean, z30.a, z30.l, z30.a, java.lang.String, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H() {
        return j0.f45804a;
    }

    private static final boolean I(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void J(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(String str, String str2, String str3, a aVar, l lVar) {
        e90.a.f25306a.a(new n80.a(str, null, str2, 2, null));
        if (str3 != null) {
            lVar.invoke(str3);
        } else if (aVar != null) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L(float f11) {
        return f11 <= 1.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(boolean z11, InterfaceC3848i2 interfaceC3848i2, String str, Long l11, boolean z12, boolean z13, final String str2, final String str3, final String str4, final l lVar, final a aVar, r RowColumnAccessibility, boolean z14, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        m mVar;
        int i13;
        String str5;
        m mVar2;
        m mVar3;
        m mVarA;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(RowColumnAccessibility) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q2.b(z14) ? 32 : 16;
        }
        if (interfaceC3901q2.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1210023698, i12, -1, "nl.kruidvat.customer.app.ui.common.KVLoyaltyCard.<anonymous>.<anonymous>.<anonymous> (KVLoyaltyCard.kt:130)");
            }
            J(interfaceC3848i2, z14);
            m mVarA2 = m.INSTANCE;
            if (I(interfaceC3848i2)) {
                mVar = mVarA2;
                mVarA2 = r.a.a(RowColumnAccessibility, mVarA2, 0.3f, false, 2, null);
            } else {
                mVar = mVarA2;
            }
            m mVarP = e3.p(mVar.x(mVarA2), 0.0f, l6.i.j(8), 1, null);
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            m mVarE = k.e(interfaceC3901q2, mVarP);
            g.Companion companion2 = g.INSTANCE;
            a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (str == null) {
                interfaceC3901q2.Y(-134594363);
                interfaceC3901q2.R();
                mVar2 = mVar;
                str5 = " ";
                i13 = 16;
            } else {
                interfaceC3901q2.Y(-134594362);
                i13 = 16;
                str5 = " ";
                C3423nc.o(f.b(nl.kruidvat.voordeelkaart.R.string.user_points_greetings, interfaceC3901q2, 6) + " " + str + "!", mVar, 0L, null, 0L, null, null, null, 0L, null, null, 0L, v.INSTANCE.b(), false, 1, 0, null, new TextStyle(ce0.a.t0(), x.g(16), FontWeight.INSTANCE.f(), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), interfaceC3901q, 48, 24960, 110588);
                mVar2 = mVar;
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901q2.R();
            }
            if (l11 == null) {
                interfaceC3901q2.Y(-133897793);
            } else {
                interfaceC3901q2.Y(-133897792);
                long jLongValue = l11.longValue();
                interfaceC3901q2.Y(1796798496);
                e.b bVar = new e.b(0, 1, null);
                long jG = x.g(18);
                b6.m mVarA3 = c.a();
                FontWeight.Companion companion3 = FontWeight.INSTANCE;
                int iQ = bVar.q(new SpanStyle(t1.d(4294967295L), jG, companion3.c(), null, null, mVarA3, null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                try {
                    bVar.h(String.valueOf(jLongValue));
                    j0 j0Var3 = j0.f45804a;
                    bVar.n(iQ);
                    interfaceC3901q2.Y(1796816756);
                    iQ = bVar.q(new SpanStyle(t1.d(4294967295L), x.g(i13), companion3.f(), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                    try {
                        bVar.h(str5 + f.b(nl.kruidvat.voordeelkaart.R.string.loyalty_points, interfaceC3901q2, 6));
                        if (z12) {
                            bVar.h("*");
                        }
                        bVar.n(iQ);
                        interfaceC3901q2.R();
                        x5.e eVarR = bVar.r();
                        interfaceC3901q2.R();
                        C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, interfaceC3901q, 0, 0, 524286);
                        interfaceC3901q2 = interfaceC3901q;
                    } finally {
                    }
                } finally {
                }
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (z11) {
                interfaceC3901q2.Y(1103446798);
                if (I(interfaceC3848i2)) {
                    m mVar4 = mVar2;
                    mVarA = r.a.a(RowColumnAccessibility, mVar4, 0.7f, false, 2, null);
                    mVar3 = mVar4;
                } else {
                    mVar3 = mVar2;
                    mVarA = mVar3;
                }
                m mVarX = mVar3.x(mVarA);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.f(), companion.l(), interfaceC3901q2, 6);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                m mVarE2 = k.e(interfaceC3901q2, mVarX);
                a<g> aVarB2 = companion2.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
                C3970z5.g(interfaceC3901qC2, companion2.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
                u3 u3Var = u3.f70811a;
                if (z13) {
                    interfaceC3901q2.Y(-1369853249);
                    k1.c(d.c(2131165792, interfaceC3901q2, 6), null, t.a(s2.e(x3.r(mVar3, k00.a.g(64, interfaceC3901q2, 6)), l6.i.j(i13), l6.i.j(-16)), 1.0f), null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                } else {
                    interfaceC3901q2.Y(-1378141037);
                }
                interfaceC3901q2.R();
                m mVarE3 = x3.E(u3Var.c(mVar3, companion.i()), null, false, 3, null);
                TextStyle textStyle = new TextStyle(t1.d(4294967295L), x.g(13), FontWeight.INSTANCE.f(), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.e(), 0, 0L, null, null, null, 0, 0, null, 16744408, null);
                float fJ = l6.i.j(12);
                long jR = ce0.a.R();
                float fJ2 = l6.i.j(32);
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right, null, null, null, 14, null);
                boolean zX = interfaceC3901q2.X(str2) | interfaceC3901q2.X(str3) | interfaceC3901q2.X(str4) | interfaceC3901q2.X(lVar) | interfaceC3901q2.X(aVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a() { // from class: tb0.u7
                        @Override // z30.a
                        public final Object invoke() {
                            return C3013e8.N(str2, str3, str4, aVar, lVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3007e2.h(str2, textStyle, mVarE3, jR, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, fJ2, fJ, 0.0f, null, 0, null, false, false, null, null, (a) objE, interfaceC3901q, 3072, 27648, 0, 8363504);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
            } else {
                interfaceC3901q2.Y(-160875212);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 N(java.lang.String r7, java.lang.String r8, java.lang.String r9, z30.a r10, z30.l r11) {
        /*
            e90.a r0 = e90.a.f25306a
            n80.a r1 = new n80.a
            r5 = 2
            r6 = 0
            r3 = 0
            r2 = r7
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r0.a(r1)
            if (r9 == 0) goto L1c
            if (r11 == 0) goto L19
            r11.invoke(r9)
            l30.j0 r7 = l30.j0.f45804a
            goto L1a
        L19:
            r7 = 0
        L1a:
            if (r7 != 0) goto L23
        L1c:
            if (r10 == 0) goto L23
            r10.invoke()
            l30.j0 r7 = l30.j0.f45804a
        L23:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3013e8.N(java.lang.String, java.lang.String, java.lang.String, z30.a, z30.l):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O(Long l11, String str, m mVar, String str2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, float f11, float f12, boolean z16, a aVar, l lVar, a aVar2, String str3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        E(l11, str, mVar, str2, z11, z12, z13, z14, z15, f11, f12, z16, aVar, lVar, aVar2, str3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    public static final String P(String cardNumber) {
        s.i(cardNumber, "cardNumber");
        char[] charArray = cardNumber.toCharArray();
        s.h(charArray, "toCharArray(...)");
        return n.I0(charArray, " ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(final java.lang.String r26, o4.m r27, boolean r28, boolean r29, float r30, float r31, z30.l<? super java.lang.String, l30.j0> r32, z30.a<l30.j0> r33, java.lang.String r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3013e8.s(java.lang.String, o4.m, boolean, boolean, float, float, z30.l, z30.a, java.lang.String, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(Context context, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.a());
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_barcode_full);
        s.h(string, "getString(...)");
        g0.b0(semantics, string);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(final String str, float f11, final String str2, final l lVar, boolean z11, boolean z12, final Context context, final a aVar, t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        m mVarL;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(Card, "$this$Card");
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2019600592, i11, -1, "nl.kruidvat.customer.app.ui.common.KVBarcodeCard.<anonymous> (KVLoyaltyCard.kt:294)");
            }
            boolean zX = interfaceC3901q2.X(str2) | interfaceC3901q2.X(lVar);
            Object objE = interfaceC3901q2.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.r7
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3013e8.x(str2, lVar, (String) obj);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            ee0.k.e(null, str, f11, null, null, (l) objE, interfaceC3901q2, 0, 25);
            if (z11) {
                interfaceC3901q2.Y(2019846775);
                final String strB = f.b(nl.kruidvat.voordeelkaart.R.string.clipboard_card_number_copied, interfaceC3901q2, 6);
                m.Companion companion = m.INSTANCE;
                float f12 = 8;
                m mVarR = e3.r(e3.p(x3.h(companion, 0.0f, 1, null), l6.i.j(f12), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f12), 7, null);
                if (z12) {
                    interfaceC3901q2.Y(2020133153);
                    boolean zG = interfaceC3901q2.G(context) | interfaceC3901q2.X(strB) | interfaceC3901q2.X(str) | interfaceC3901q2.X(aVar);
                    Object objE2 = interfaceC3901q2.E();
                    if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new a() { // from class: tb0.s7
                            @Override // z30.a
                            public final Object invoke() {
                                return C3013e8.y(context, strB, str, aVar);
                            }
                        };
                        interfaceC3901q2.w(objE2);
                    }
                    mVarL = l0.l(companion, (a) objE2);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(-489001192);
                    interfaceC3901q2.R();
                    mVarL = companion;
                }
                m mVarX = mVarR.x(mVarL);
                j.f fVarE = j.f70622a.e();
                e.Companion companion2 = o4.e.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarE, companion2.i(), interfaceC3901q2, 54);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                m mVarE = k.e(interfaceC3901q2, mVarX);
                g.Companion companion3 = g.INSTANCE;
                a<g> aVarB = companion3.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
                C3970z5.g(interfaceC3901qC, companion3.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
                u3 u3Var = u3.f70811a;
                TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), null, null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646108, null);
                int iA = i6.j.INSTANCE.a();
                boolean zX2 = interfaceC3901q2.X(str);
                Object objE3 = interfaceC3901q2.E();
                if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new l() { // from class: tb0.t7
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3013e8.z(str, (i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                C3423nc.o(str, w.d(companion, false, (l) objE3, 1, null), 0L, null, 0L, null, null, null, 0L, null, i6.j.h(iA), 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 130044);
                interfaceC3901q2 = interfaceC3901q;
                if (z12) {
                    interfaceC3901q2.Y(1884555386);
                    C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_copy, interfaceC3901q2, 6), f.b(nl.kruidvat.voordeelkaart.R.string.str_ada_copy, interfaceC3901q2, 6), u3Var.c(x3.r(e3.p(companion, l6.i.j(12), 0.0f, 2, null), k00.a.g(16, interfaceC3901q2, 6)), companion2.i()), 0L, interfaceC3901q2, z4.c.f91912g, 8);
                } else {
                    interfaceC3901q2.Y(1869968305);
                }
                interfaceC3901q2.R();
                interfaceC3901q2.y();
            } else {
                interfaceC3901q2.Y(2006961842);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(String str, l lVar, String it) {
        s.i(it, "it");
        e90.a.f25306a.a(new n80.a("barcode", null, str, 2, null));
        lVar.invoke(it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(Context context, String str, String str2, a aVar) {
        e90.a.f25306a.a(new n80.a("copy_card_number", null, "loyalty_card_widget", 2, null));
        C1426g.a(context, str, str2, aVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, P(str));
        return j0.f45804a;
    }
}
