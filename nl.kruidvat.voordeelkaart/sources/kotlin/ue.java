package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ee0.l0;
import java.util.List;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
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
import t2.q3;
import t2.t3;
import t2.u3;
import u5.g0;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: compiled from: KVSelector.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ag\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "", "labels", "selected", "placeholder", "sheetTitle", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lkotlin/Function0;", "onTooltip", "o", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz30/a;Lz3/q;II)V", OTUXParamsKeys.OT_UX_TITLE, "options", "selectedOption", "C", "(Lo4/m;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lz30/l;Lz3/q;II)V", "", "showSelect", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ue {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(l lVar, a aVar, String it) {
        s.i(it, "it");
        lVar.invoke(it);
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(m mVar, List list, String str, String str2, String str3, l lVar, a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, list, str, str2, str3, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void C(m mVar, final String str, final List<String> list, String str2, final l<? super String, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final String str3;
        final m mVar3;
        int i14;
        m mVar4;
        final String str4;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(406016458);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            m mVar5 = i15 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(406016458, i13, -1, "nl.kruidvat.customer.app.ui.common.SelectableOptions (KVSelector.kt:159)");
            }
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVar5);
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
            t2.j0 j0Var = t2.j0.f70646a;
            if (str == null) {
                interfaceC3901qJ.Y(806611393);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                i14 = i13;
            } else {
                interfaceC3901qJ.Y(806611394);
                float f11 = 16;
                i14 = i13;
                mVar4 = mVar5;
                C3423nc.o(str, e3.r(e3.p(m.INSTANCE, i.j(f11), 0.0f, 2, null), 0.0f, i.j(32), 0.0f, i.j(f11), 5, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
                interfaceC3901qJ = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.Y(1827152338);
            for (final String str5 : list) {
                C3156t4.b(null, 0L, 0.0f, false, interfaceC3901qJ, 0, 15);
                float f12 = 16;
                j.f fVarR = j.f70622a.r(i.j(f12));
                e.c cVarI = e.INSTANCE.i();
                m.Companion companion2 = m.INSTANCE;
                int i16 = i14;
                boolean zX = ((57344 & i16) == 16384) | interfaceC3901qJ.X(str5);
                Object objE = interfaceC3901qJ.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new a() { // from class: tb0.le
                        @Override // z30.a
                        public final Object invoke() {
                            return ue.D(lVar, str5);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                m mVarO = e3.o(l0.l(companion2, (a) objE), i.j(f12), i.j(8));
                InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
                m mVarE2 = k.e(interfaceC3901qJ, mVarO);
                g.Companion companion3 = g.INSTANCE;
                a<g> aVarB2 = companion3.b();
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
                TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
                m mVarE3 = t3.e(u3Var, companion2, 1.0f, false, 2, null);
                boolean zX2 = interfaceC3901qJ.X(str5) | ((i16 & 7168) == 2048);
                Object objE2 = interfaceC3901qJ.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    str4 = str2;
                    objE2 = new l() { // from class: tb0.me
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return ue.E(str5, str4, (i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                } else {
                    str4 = str2;
                }
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                i14 = i16;
                C3423nc.o(str5, w.d(mVarE3, false, (l) objE2, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q2, 0, 0, 131068);
                interfaceC3901qJ = interfaceC3901q2;
                if (s.e(str5, str4)) {
                    interfaceC3901qJ.Y(575705284);
                    C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_check, interfaceC3901qJ, 6), null, null, ce0.a.O(), interfaceC3901qJ, z4.c.f91912g | 3120, 4);
                } else {
                    interfaceC3901qJ.Y(568009658);
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.y();
            }
            str3 = str2;
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            str3 = str2;
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.ne
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return ue.F(mVar3, str, list, str3, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(l lVar, String str) {
        lVar.invoke(str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(String str, String str2, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        g0.p0(semantics, u5.l.INSTANCE.a());
        g0.v0(semantics, s.e(str, str2) ? "selected" : "unselected");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(m mVar, String str, List list, String str2, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        C(mVar, str, list, str2, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void o(m mVar, final List<String> labels, final String str, final String placeholder, String str2, l<? super String, j0> onValueChange, final a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final l<? super String, j0> lVar;
        final String str3;
        m mVar3;
        int i14;
        Object obj;
        boolean z11;
        final String str4 = str;
        s.i(labels, "labels");
        s.i(placeholder, "placeholder");
        s.i(onValueChange, "onValueChange");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1327062737);
        int i15 = i12 & 1;
        if (i15 != 0) {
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
            i13 |= interfaceC3901qJ.G(labels) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str4) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(placeholder) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onValueChange) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((i13 & 599187) != 599186, i13 & 1)) {
            m mVar4 = i15 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1327062737, i13, -1, "nl.kruidvat.customer.app.ui.common.KVSelector (KVSelector.kt:54)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            final String strB = f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_filter_dropdownlist_expanded, interfaceC3901qJ, 6);
            final String strB2 = f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_filter_dropdownlist_collapsed, interfaceC3901qJ, 6);
            final String strC = f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_account_icon_info, new Object[]{str4 == null ? placeholder : str4}, interfaceC3901qJ, 6);
            m.Companion companion2 = m.INSTANCE;
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, companion2);
            g.Companion companion4 = g.INSTANCE;
            a<g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(i.j(8)), companion3.i(), interfaceC3901qJ, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = k.e(interfaceC3901qJ, mVar4);
            a<g> aVarB2 = companion4.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            u3 u3Var = u3.f70811a;
            float f11 = 16;
            j.f fVarR = jVar.r(i.j(f11));
            e.c cVarI = companion3.i();
            float f12 = 10;
            m mVarD = n2.j.d(s4.f.a(n2.p.h(t3.e(u3Var, companion2, 1.0f, false, 2, null), i.j(1), ce0.a.v0(), b3.g.c(i.j(f12))), b3.g.c(i.j(f12))), ce0.a.c(), null, 2, null);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new a() { // from class: tb0.oe
                    @Override // z30.a
                    public final Object invoke() {
                        return ue.r(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            m mVarN = e3.n(l0.l(mVarD, (a) objE2), i.j(f11));
            boolean zX = ((i13 & 7168) == 2048) | ((i13 & 896) == 256) | interfaceC3901qJ.X(strB) | interfaceC3901qJ.X(strB2);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                i14 = 6;
                obj = new l() { // from class: tb0.pe
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return ue.s(str, placeholder, strB, strB2, interfaceC3848i2, (i0) obj2);
                    }
                };
                str4 = str;
                interfaceC3901qJ.w(obj);
            } else {
                obj = objE3;
                i14 = 6;
                str4 = str;
            }
            m mVarC = w.c(mVarN, true, (l) obj);
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            m mVarE3 = k.e(interfaceC3901qJ, mVarC);
            a<g> aVarB3 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B2, companion4.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
            C3970z5.g(interfaceC3901qC3, companion4.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
            String str5 = str4 == null ? placeholder : str4;
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            m mVarE4 = t3.e(u3Var, companion2, 1.0f, false, 2, null);
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new l() { // from class: tb0.qe
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return ue.t((i0) obj2);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            m mVarA = w.a(mVarE4, (l) objE4);
            mVar3 = mVar4;
            String str6 = str5;
            int i16 = i13;
            C3423nc.o(str6, mVarA, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
            z4.c cVarC = d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_down, interfaceC3901qJ, i14);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new l() { // from class: tb0.re
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return ue.u((i0) obj2);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            m mVarA2 = w.a(companion2, (l) objE5);
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new a() { // from class: tb0.se
                    @Override // z30.a
                    public final Object invoke() {
                        return ue.v(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            m mVarL = l0.l(mVarA2, (a) objE6);
            int i17 = z4.c.f91912g;
            C3559x2.e(cVarC, null, mVarL, 0L, interfaceC3901qJ, i17 | 48, 8);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (aVar == null) {
                interfaceC3901qJ.Y(117796430);
                interfaceC3901qJ.R();
                z11 = true;
            } else {
                interfaceC3901qJ.Y(117796431);
                boolean z12 = (i16 & 3670016) == 1048576;
                Object objE7 = interfaceC3901qJ.E();
                if (z12 || objE7 == companion.a()) {
                    objE7 = new a() { // from class: tb0.te
                        @Override // z30.a
                        public final Object invoke() {
                            return ue.w(aVar);
                        }
                    };
                    interfaceC3901qJ.w(objE7);
                }
                m mVarL2 = l0.l(companion2, (a) objE7);
                boolean zX2 = interfaceC3901qJ.X(strC);
                Object objE8 = interfaceC3901qJ.E();
                if (zX2 || objE8 == companion.a()) {
                    objE8 = new l() { // from class: tb0.he
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return ue.x(strC, (i0) obj2);
                        }
                    };
                    interfaceC3901qJ.w(objE8);
                }
                z11 = true;
                C3559x2.e(d.c(com.ovolab.asw.consumer2.forms.R.drawable.icon_info, interfaceC3901qJ, i14), "tooltip", w.d(mVarL2, false, (l) objE8, 1, null), ce0.a.B(), interfaceC3901qJ, i17 | 3120, 0);
                interfaceC3901qJ = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            if (p(interfaceC3848i2)) {
                interfaceC3901qJ.Y(-608585039);
                Object objE9 = interfaceC3901qJ.E();
                if (objE9 == companion.a()) {
                    objE9 = new a() { // from class: tb0.ie
                        @Override // z30.a
                        public final Object invoke() {
                            return ue.y(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE9);
                }
                str3 = str2;
                lVar = onValueChange;
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (a) objE9, null, null, null, null, h4.m.e(280622278, z11, new r() { // from class: tb0.je
                    @Override // z30.r
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return ue.z(str3, labels, str4, lVar, (m) obj2, (a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                    }
                }, interfaceC3901qJ, 54), interfaceC3901q2, 0, 196608, 6, 1015807);
                interfaceC3901qJ = interfaceC3901q2;
            } else {
                str3 = str2;
                lVar = onValueChange;
                interfaceC3901qJ.Y(-613793783);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            lVar = onValueChange;
            str3 = str2;
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final String str7 = str3;
            final m mVar5 = mVar3;
            interfaceC3878m4M.a(new p() { // from class: tb0.ke
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return ue.B(mVar5, labels, str4, placeholder, str7, lVar, aVar, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(String str, String str2, String str3, String str4, InterfaceC3848i2 interfaceC3848i2, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        g0.b0(semantics, str);
        g0.p0(semantics, u5.l.INSTANCE.a());
        if (!p(interfaceC3848i2)) {
            str3 = str4;
        }
        g0.v0(semantics, str3);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(String str, List list, String str2, final l lVar, m m11, final a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(m11, "m");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(m11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(280622278, i12, -1, "nl.kruidvat.customer.app.ui.common.KVSelector.<anonymous>.<anonymous> (KVSelector.kt:137)");
            }
            boolean zX = interfaceC3901q.X(lVar) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: tb0.ge
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return ue.A(lVar, aVar, (String) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C(m11, str, list, str2, (l) objE, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
