package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMainBannerComponent;
import com.ovolab.aswgandalf.model.GandalfMobile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C1421b;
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
import x5.TextStyle;

/* JADX INFO: compiled from: MainBannerComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfMainBannerComponent;", "component", "Lkotlin/Function1;", "", "Ll30/j0;", "onClick", "e", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfMainBannerComponent;Lz30/l;Lz3/q;II)V", "image", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "titleColor", "Lkotlin/Function0;", "h", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/r1;Lv4/r1;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s2 {
    public static final void e(o4.m mVar, final GandalfMainBannerComponent component, final z30.l<? super String, l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        GandalfImage mobile;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-902616018);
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
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-902616018, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.MainBannerComposable (MainBannerComposable.kt:30)");
            }
            GandalfMobile backgroundMedia = component.getBackgroundMedia();
            String url = (backgroundMedia == null || (mobile = backgroundMedia.getMobile()) == null) ? null : mobile.getUrl();
            String headline = component.getHeadline();
            String subtitle = component.getSubtitle();
            String headerColor = component.getHeaderColor();
            v4.r1 r1VarJ = headerColor != null ? v4.r1.j(C1421b.a(headerColor)) : null;
            String colorText = component.getColorText();
            v4.r1 r1VarJ2 = colorText != null ? v4.r1.j(C1421b.a(colorText)) : null;
            boolean zG = interfaceC3901qJ.G(component) | ((i13 & 896) == 256);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.o2
                    @Override // z30.a
                    public final Object invoke() {
                        return s2.f(component, onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            h(mVar2, url, headline, subtitle, r1VarJ2, r1VarJ, (z30.a) objE, interfaceC3901qJ, i13 & 14, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar3 = mVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.p2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s2.g(mVar3, component, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(GandalfMainBannerComponent gandalfMainBannerComponent, z30.l lVar) {
        String localizedUrlLink = gandalfMainBannerComponent.getLocalizedUrlLink();
        if (localizedUrlLink == null) {
            localizedUrlLink = gandalfMainBannerComponent.getUrlLink();
        }
        if (localizedUrlLink != null) {
            lVar.invoke(localizedUrlLink);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(o4.m mVar, GandalfMainBannerComponent gandalfMainBannerComponent, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, gandalfMainBannerComponent, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void h(o4.m mVar, final String str, final String str2, final String str3, final v4.r1 r1Var, final v4.r1 r1Var2, final z30.a<l30.j0> onClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        int i14;
        kotlin.jvm.internal.s.i(onClick, "onClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(564005277);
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
            i13 |= interfaceC3901qJ.X(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(str3) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(r1Var) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.X(r1Var2) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onClick) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(564005277, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.MainBannerComposable (MainBannerComposable.kt:53)");
            }
            boolean z11 = (3670016 & i13) == 1048576;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.q2
                    @Override // z30.a
                    public final Object invoke() {
                        return s2.i(onClick);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVar4, (z30.a) objE);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            InterfaceC2414l interfaceC2414lA = InterfaceC2414l.INSTANCE.a();
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVar5 = mVar4;
            C3126q1.b(str, t2.x3.i(companion3, l6.i.j(218)), null, null, interfaceC2414lA, null, null, interfaceC3901qJ, ((i13 >> 3) & 14) | 24624, 108);
            e.b bVarG = companion.g();
            o4.m mVarN = t2.e3.n(yVar.j(t2.x3.h(companion3, 0.0f, 1, null), companion.b()), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), bVarG, interfaceC3901qJ, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            if (str2 == null) {
                interfaceC3901qJ.Y(-2100189989);
                interfaceC3901qJ.R();
                i14 = 16;
            } else {
                interfaceC3901qJ.Y(-2100189988);
                long jG = l6.x.g(21);
                long jG2 = l6.x.g(26);
                i14 = 16;
                C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(r1Var2 != null ? r1Var2.getValue() : ce0.a.t0(), jG, new FontWeight(800), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 0, 0, 131070);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            if (str3 == null) {
                interfaceC3901qJ.Y(-2099707381);
                interfaceC3901qJ.R();
                interfaceC3901q2 = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-2099707380);
                long jG3 = l6.x.g(i14);
                long jG4 = l6.x.g(24);
                b6.m mVarB = ce0.c.b();
                interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(str3, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(r1Var != null ? r1Var.getValue() : ce0.a.t0(), jG3, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, mVarB, null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG4, null, null, null, 0, 0, null, 16613208, null), interfaceC3901q2, 0, 0, 131070);
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.r2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return s2.j(mVar3, str, str2, str3, r1Var, r1Var2, onClick, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, String str, String str2, String str3, v4.r1 r1Var, v4.r1 r1Var2, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, str2, str3, r1Var, r1Var2, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
