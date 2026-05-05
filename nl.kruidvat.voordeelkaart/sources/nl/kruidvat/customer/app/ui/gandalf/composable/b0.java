package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3126q1;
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
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import vy.GandalfColoredBannerCarouselComponent;
import x5.TextStyle;

/* JADX INFO: compiled from: ColoredBannerCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lo4/m;", "modifier", "Lvy/a;", "component", "", "isAutoPlayed", "Ll6/i;", "imageSize", "Lkotlin/Function1;", "", "Ll30/j0;", "onClick", "f", "(Lo4/m;Lvy/a;ZFLz30/l;Lz3/q;II)V", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "Lnl/kruidvat/customer/app/ui/gandalf/composable/c0;", "banners", "g", "(Lo4/m;Ljava/lang/String;JJFLjava/util/List;ZLz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r17, final vy.GandalfColoredBannerCarouselComponent r18, final boolean r19, float r20, final z30.l<? super java.lang.String, l30.j0> r21, kotlin.InterfaceC3901q r22, final int r23, final int r24) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.b0.f(o4.m, vy.a, boolean, float, z30.l, z3.q, int, int):void");
    }

    public static final void g(o4.m mVar, final String str, final long j11, final long j12, final float f11, final List<ColoredBannerUiModel> banners, final boolean z11, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        String str2;
        int i14;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(banners, "banners");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-848812992);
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
            str2 = str;
            i13 |= interfaceC3901qJ.X(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.e(j12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i16 = i13;
        if ((i11 & 24576) == 0) {
            i14 = i16 | (interfaceC3901qJ.c(f11) ? 16384 : 8192);
        } else {
            i14 = i16;
        }
        if ((i11 & 196608) == 0) {
            i14 |= interfaceC3901qJ.G(banners) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= interfaceC3901qJ.b(z11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= interfaceC3901qJ.G(onClick) ? 8388608 : 4194304;
        }
        if (interfaceC3901qJ.q((i14 & 4793491) != 4793490, i14 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-848812992, i14, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ColoredBannerCarouselComposable (ColoredBannerCarouselComposable.kt:76)");
            }
            o4.m mVarD = n2.j.d(mVar4, ce0.a.c(), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarD);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            long jU0 = ce0.a.u0();
            m.Companion companion2 = o4.m.INSTANCE;
            int i17 = i14;
            c7.f(n2.j.d(companion2, ce0.a.c(), null, 2, null), str2, null, v4.r1.j(jU0), null, null, interfaceC3901qJ, (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 3078, 52);
            float fJ = l6.i.j(R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901qJ.Y(1229536470);
            boolean z12 = ((i17 & 896) == 256) | ((57344 & i17) == 16384);
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.x
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return b0.i(j11, f11, (x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarB = s4.k.b(companion2, (z30.l) objE);
            interfaceC3901qJ.R();
            w1.f(banners, mVarB, null, z11, fJ, 0L, h4.m.e(-60897289, true, new z30.s() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.y
                @Override // z30.s
                public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return b0.j(onClick, f11, j12, (o4.m) obj, ((Integer) obj2).intValue(), (ColoredBannerUiModel) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i17 >> 15) & 14) | 1597440 | ((i17 >> 9) & 7168), 36);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b0.l(mVar3, str, j11, j12, f11, banners, z11, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, GandalfColoredBannerCarouselComponent gandalfColoredBannerCarouselComponent, boolean z11, float f11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, gandalfColoredBannerCarouselComponent, z11, f11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(long j11, float f11, x4.f drawBehind) {
        kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
        float fO1 = drawBehind.O1(l6.i.j(f11 * 0.75f));
        x4.f.i0(drawBehind, j11, u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fO1)) & 4294967295L)), 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(final z30.l lVar, float f11, long j11, o4.m modifier, int i11, final ColoredBannerUiModel banner, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(modifier, "modifier");
        kotlin.jvm.internal.s.i(banner, "banner");
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901q.X(modifier) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901q.X(banner) ? 256 : 128;
        }
        if (interfaceC3901q.q((i13 & 1155) != 1154, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-60897289, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ColoredBannerCarouselComposable.<anonymous>.<anonymous> (ColoredBannerCarouselComposable.kt:107)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            e.b bVarG = o4.e.INSTANCE.g();
            boolean zX = interfaceC3901q.X(lVar) | ((i13 & 896) == 256);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return b0.k(banner, lVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarL = ee0.l0.l(modifier, (z30.a) objE);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, bVarG, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarL);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3126q1.b(banner.getImage(), t2.x3.r(o4.m.INSTANCE, f11), null, null, InterfaceC2414l.INSTANCE.a(), null, null, interfaceC3901q, 24576, 108);
            String text = banner.getText();
            if (text == null) {
                text = "";
            }
            C3423nc.o(text, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, c80.d.c(2, null, interfaceC3901q, 6, 2), 0, null, new TextStyle(j11, l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613208, null), interfaceC3901q, 0, 384, 110590);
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
    public static final l30.j0 k(ColoredBannerUiModel coloredBannerUiModel, z30.l lVar) {
        String url = coloredBannerUiModel.getUrl();
        if (url != null) {
            lVar.invoke(url);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, String str, long j11, long j12, float f11, List list, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, str, j11, j12, f11, list, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
