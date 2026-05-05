package ae0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import java.util.Locale;
import kotlin.C3007e2;
import kotlin.C3423nc;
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
import kotlin.kc;
import n5.g;
import o4.m;
import t2.e3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: CategoryPromotionsComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a¡\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\n26\u0010\u000f\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "category", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onTileClick", "onCategoryButtonClick", "Lkotlin/Function1;", "onInactiveTileClick", "Lkotlin/Function6;", "", "Ld80/b;", "onTrackPromo", "e", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;Lz30/p;Lz30/p;Lz30/l;Lz30/t;Lz3/q;II)V", "Ll6/s;", "carouselItemsSize", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final void e(o4.m mVar, final CategoryPromotions category, final z30.p<? super Boolean, ? super String, l30.j0> onTileClick, final z30.p<? super String, ? super String, l30.j0> onCategoryButtonClick, final z30.l<? super String, l30.j0> onInactiveTileClick, final z30.t<? super String, ? super String, ? super Integer, ? super String, ? super String, ? super d80.b, l30.j0> onTrackPromo, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        int i14;
        final String str;
        kotlin.jvm.internal.s.i(category, "category");
        kotlin.jvm.internal.s.i(onTileClick, "onTileClick");
        kotlin.jvm.internal.s.i(onCategoryButtonClick, "onCategoryButtonClick");
        kotlin.jvm.internal.s.i(onInactiveTileClick, "onInactiveTileClick");
        kotlin.jvm.internal.s.i(onTrackPromo, "onTrackPromo");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(402324044);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(category) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onTileClick) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onCategoryButtonClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onInactiveTileClick) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onTrackPromo) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i13) != 74898, i13 & 1)) {
            o4.m mVar2 = i15 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(402324044, i13, -1, "nl.kruidvat.customer.app.ui.taxonomy.CategoryPromotionsComposable (CategoryPromotionsComposable.kt:42)");
            }
            String title = category.getTitle();
            final String uid = category.getUid();
            o4.m mVarH = x3.h(mVar2, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            if (title == null) {
                interfaceC3901qJ.Y(-1312119110);
                interfaceC3901qJ.R();
                i14 = i13;
                str = title;
            } else {
                interfaceC3901qJ.Y(-1312119109);
                float f11 = 16;
                o4.m mVarH2 = x3.h(e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                Object objE = interfaceC3901qJ.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: ae0.h
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l.f((u5.i0) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                C3423nc.o(title, u5.w.d(mVarH2, false, (z30.l) objE, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                i14 = i13;
                str = title;
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion2.a()) {
                objE2 = C3886n5.e(null, null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE2;
            m.Companion companion3 = o4.m.INSTANCE;
            float f12 = 16;
            o4.m mVarH3 = x3.h(e3.r(companion3, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            List<PromotionTile> promotionTiles = category.getPromotionTiles();
            if (promotionTiles == null) {
                promotionTiles = kotlin.collections.u.n();
            }
            l6.s sVarG = g(interfaceC3848i2);
            Object objE3 = interfaceC3901qJ.E();
            int i16 = i14;
            if (objE3 == companion2.a()) {
                objE3 = new z30.l() { // from class: ae0.i
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.i(interfaceC3848i2, (l6.s) obj);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            int i17 = i16 << 18;
            int i18 = (i16 >> 12) & R.styleable.AppCompatTheme_windowNoTitle;
            mVar = mVar2;
            kc.l(mVarH3, promotionTiles, true, str, uid, sVarG, true, (z30.l) objE3, onTileClick, onCategoryButtonClick, onInactiveTileClick, onTrackPromo, interfaceC3901qJ, (234881024 & i17) | 14156166 | (i17 & 1879048192), i18, 0);
            interfaceC3901qJ.Y(2035927460);
            if (str != null && uid != null) {
                o4.m mVarR = e3.r(companion3, l6.i.j(f12), l6.i.j(f12), 0.0f, 0.0f, 12, null);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
                String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.go_to_category_button, new Object[]{lowerCase}, interfaceC3901qJ, 6);
                long jY = ce0.a.Y();
                TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
                long jI = ce0.a.i();
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
                boolean zX = ((i16 & 7168) == 2048) | interfaceC3901qJ.X(str) | interfaceC3901qJ.X(uid);
                Object objE4 = interfaceC3901qJ.E();
                if (zX || objE4 == companion2.a()) {
                    objE4 = new z30.a() { // from class: ae0.j
                        @Override // z30.a
                        public final Object invoke() {
                            return l.j(onCategoryButtonClick, str, uid);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                C3007e2.h(strC, textStyle, mVarR, jY, 0L, jI, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE4, interfaceC3901q2, 199680, 0, 0, 8388048);
                interfaceC3901qJ = interfaceC3901q2;
                l30.j0 j0Var3 = l30.j0.f45804a;
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar3 = mVar;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: ae0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.k(mVar3, category, onTileClick, onCategoryButtonClick, onInactiveTileClick, onTrackPromo, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    private static final l6.s g(InterfaceC3848i2<l6.s> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void h(InterfaceC3848i2<l6.s> interfaceC3848i2, l6.s sVar) {
        interfaceC3848i2.setValue(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(InterfaceC3848i2 interfaceC3848i2, l6.s sVar) {
        h(interfaceC3848i2, sVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(z30.p pVar, String str, String str2) {
        pVar.invoke(str, str2);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, CategoryPromotions categoryPromotions, z30.p pVar, z30.p pVar2, z30.l lVar, z30.t tVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(mVar, categoryPromotions, pVar, pVar2, lVar, tVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
