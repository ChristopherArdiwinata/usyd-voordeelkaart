package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.C3007e2;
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
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: PromoBlockComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aO\u0010\f\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "banners", "", "showMore", "", "creativeSlotPrefix", "Lkotlin/Function1;", "Ll30/j0;", "onOpenBanner", "Lkotlin/Function0;", "onMoreBanners", "b", "(Ljava/util/List;ZLjava/lang/String;Lz30/l;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p5 {
    public static final void b(final List<GandalfPromoBannerComponent> banners, final boolean z11, final String creativeSlotPrefix, final z30.l<? super String, l30.j0> lVar, final z30.a<l30.j0> onMoreBanners, InterfaceC3901q interfaceC3901q, final int i11) {
        z30.l<? super String, l30.j0> onOpenBanner = lVar;
        kotlin.jvm.internal.s.i(banners, "banners");
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        kotlin.jvm.internal.s.i(onOpenBanner, "onOpenBanner");
        kotlin.jvm.internal.s.i(onMoreBanners, "onMoreBanners");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(451515439);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(banners) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.X(creativeSlotPrefix) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onOpenBanner) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onMoreBanners) ? 16384 : 8192;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(451515439, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.PromoBlockComposable (PromoBlockComposable.kt:31)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            float f11 = 16;
            o4.m mVarP = t2.e3.p(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarP);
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
            interfaceC3901qJ.Y(1324353189);
            int i14 = 0;
            for (Object obj : banners) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.u.x();
                }
                n5.g(null, (GandalfPromoBannerComponent) obj, i14, creativeSlotPrefix, onOpenBanner, interfaceC3901qJ, 64512 & (i13 << 3), 1);
                onOpenBanner = lVar;
                i14 = i15;
            }
            interfaceC3901qJ.R();
            if (z11) {
                interfaceC3901qJ.Y(-1894413758);
                C3007e2.h(s5.f.b(nl.kruidvat.voordeelkaart.R.string.home_promo_block_action, interfaceC3901qJ, 6), new TextStyle(ce0.a.s(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), t2.e3.r(o4.m.INSTANCE, l6.i.j(f11), 0.0f, 0.0f, 0.0f, 14, null), ce0.a.Y(), 0L, ce0.a.i(), 0.0f, null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, v4.r1.j(ce0.a.v0()), null, null, 12, null), null, null, false, k00.a.g(36, interfaceC3901qJ, 6), l6.i.j(f11), 0.0f, null, 0, null, false, false, null, null, onMoreBanners, interfaceC3901qJ, 200064, 24576, (i13 >> 3) & 7168, 8363472);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(-1896194243);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.o5
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return p5.c(banners, z11, creativeSlotPrefix, lVar, onMoreBanners, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(List list, boolean z11, String str, z30.l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(list, z11, str, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
