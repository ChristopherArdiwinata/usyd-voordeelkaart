package dc0;

import b3.RoundedCornerShape;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3007e2;
import kotlin.C3126q1;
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
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import n2.j;
import n2.p;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import o4.t;
import t2.e3;
import t2.f0;
import t2.i0;
import t2.j;
import t2.q3;
import t2.s2;
import t2.u3;
import t2.x3;
import t2.y;
import v4.t1;
import x5.TextStyle;
import z30.q;
import z30.r;
import zb0.DigitalSavingsPointsState;
import zb0.DigitalSavingsWarningDialogInfo;
import zb0.a1;

/* JADX INFO: compiled from: DigitalSavingsQuantityWarningComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lzb0/o2;", "warningDialogInfo", "Lzb0/t1;", "points", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "j", "(Lzb0/o2;Lzb0/t1;Lz30/a;Lz3/q;I)V", "Lo4/m;", "modifier", "g", "(Lo4/m;Lzb0/o2;Lzb0/t1;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final void g(m mVar, final DigitalSavingsWarningDialogInfo warningDialogInfo, final DigitalSavingsPointsState points, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final m mVar3;
        s.i(warningDialogInfo, "warningDialogInfo");
        s.i(points, "points");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1655924757);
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
            i13 |= interfaceC3901qJ.X(warningDialogInfo) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(points) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1655924757, i13, -1, "nl.kruidvat.customer.app.ui.digital_saving.warning.DigitalSavingsQuantityWarningComposable (DigitalSavingsQuantityWarningComposable.kt:81)");
            }
            float fJ = i.j(58);
            m mVar5 = mVar4;
            float f11 = 24;
            float f12 = 16;
            m mVarR = e3.r(j.d(mVar4, ce0.a.c(), null, 2, null), 0.0f, i.j(f11), 0.0f, i.j(f12), 5, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarR);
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
            m.Companion companion3 = m.INSTANCE;
            m mVarH = x3.h(companion3, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = k.e(interfaceC3901qJ, mVarH);
            z30.a<n5.g> aVarB2 = companion2.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            int i15 = i13;
            C3126q1.b(warningDialogInfo.getImage(), yVar.j(x3.i(companion3, i.j(160)), companion.f()), null, null, InterfaceC2414l.INSTANCE.e(), null, null, interfaceC3901qJ, 24576, 108);
            m mVarJ = yVar.j(e3.p(companion3, i.j(f12), 0.0f, 2, null), companion.h());
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            m mVarE3 = k.e(interfaceC3901qJ, mVarJ);
            z30.a<n5.g> aVarB3 = companion2.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            m mVarG = x3.g(companion3, 0.6f);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(i.j(f12));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float fJ2 = i.j(12);
            int i16 = C3571y0.f79731b;
            C3232b1.b(mVarG, roundedCornerShapeC, c3571y0.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901qJ, (i16 << 12) | 6, 14), c3571y0.c(fJ2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901qJ, (i16 << 18) | 6, 62), null, h4.m.e(1946565879, true, new q() { // from class: dc0.b
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return g.h(warningDialogInfo, (i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 196614, 16);
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech_corner, interfaceC3901qJ, 6), null, t.a(s2.e(yVar.j(companion3, companion.n()), i.j(20), i.j(13)), 2.0f), ce0.a.c0(), interfaceC3901qJ, z4.c.f91912g | 3120, 0);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            m mVarH2 = x3.h(e3.n(p.h(e3.n(companion3, i.j(f12)), i.j(2), t1.d(4292730333L), b3.g.c(i.j(f12))), i.j(f11)), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(companion.o(), false);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            m mVarE4 = k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0I3, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
            j.f fVarR = jVar.r(i.j(f12));
            m mVarJ2 = yVar.j(companion3, companion.e());
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, companion.l(), interfaceC3901qJ, 6);
            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901qJ.t();
            m mVarE5 = k.e(interfaceC3901qJ, mVarJ2);
            z30.a<n5.g> aVarB5 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB5);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion2.f());
            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion2.c());
            C3970z5.g(interfaceC3901qC5, companion2.a());
            C3970z5.i(interfaceC3901qC5, mVarE5, companion2.e());
            u3 u3Var = u3.f70811a;
            a1.g(points.getAvailableCards(), fJ, false, interfaceC3901qJ, 432);
            a1.e(points.getIncompleteStamps(), points.getStampsForEachCard(), fJ, false, interfaceC3901qJ, 3456);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            String buttonText = warningDialogInfo.getButtonText();
            if (buttonText == null) {
                interfaceC3901qJ.Y(-621482789);
            } else {
                interfaceC3901qJ.Y(-621482788);
                C3007e2.h(buttonText, new TextStyle(ce0.a.u0(), x.g(21), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), x3.h(e3.p(companion3, i.j(f12), 0.0f, 2, null), 0.0f, 1, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, onDismiss, interfaceC3901qJ, 200064, 0, i15 & 7168, 8388560);
                interfaceC3901qJ = interfaceC3901qJ;
                j0 j0Var2 = j0.f45804a;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: dc0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.i(mVar3, warningDialogInfo, points, onDismiss, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Card, "$this$Card");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1946565879, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.warning.DigitalSavingsQuantityWarningComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsQuantityWarningComposable.kt:110)");
            }
            String title = digitalSavingsWarningDialogInfo.getTitle();
            if (title == null) {
                interfaceC3901q.Y(-504267457);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-504267456);
                b6.m mVarB = ce0.c.b();
                C3423nc.o(title, e3.n(m.INSTANCE, i.j(16)), ce0.a.u0(), null, x.g(20), null, FontWeight.INSTANCE.b(), mVarB, 0L, null, null, x.g(26), 0, false, 0, 0, null, null, interfaceC3901q, 14180784, 48, 259880);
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
    public static final j0 i(m mVar, DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, DigitalSavingsPointsState digitalSavingsPointsState, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, digitalSavingsWarningDialogInfo, digitalSavingsPointsState, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void j(final DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, final DigitalSavingsPointsState points, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(points, "points");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1341943908);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(digitalSavingsWarningDialogInfo) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(points) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1341943908, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.warning.DigitalSavingsQuantityWarningSheet (DigitalSavingsQuantityWarningComposable.kt:53)");
            }
            if (digitalSavingsWarningDialogInfo == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new z30.p() { // from class: dc0.d
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return g.k(digitalSavingsWarningDialogInfo, points, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(m.INSTANCE, 0.0f, 1, null), null, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, 0L, 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(-1531277148, true, new r() { // from class: dc0.e
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return g.l(digitalSavingsWarningDialogInfo, points, (m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 6, ((i12 << 9) & 458752) | 6, 6, 1014778);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901q2.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new z30.p() { // from class: dc0.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(digitalSavingsWarningDialogInfo, points, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, DigitalSavingsPointsState digitalSavingsPointsState, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        j(digitalSavingsWarningDialogInfo, digitalSavingsPointsState, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, DigitalSavingsPointsState digitalSavingsPointsState, m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1531277148, i12, -1, "nl.kruidvat.customer.app.ui.digital_saving.warning.DigitalSavingsQuantityWarningSheet.<anonymous> (DigitalSavingsQuantityWarningComposable.kt:64)");
            }
            boolean z11 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: dc0.a
                    @Override // z30.a
                    public final Object invoke() {
                        return g.m(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            g(modifier, digitalSavingsWarningDialogInfo, digitalSavingsPointsState, (z30.a) objE, interfaceC3901q, i12 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(DigitalSavingsWarningDialogInfo digitalSavingsWarningDialogInfo, DigitalSavingsPointsState digitalSavingsPointsState, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        j(digitalSavingsWarningDialogInfo, digitalSavingsPointsState, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
