package xc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.ProductUiState;
import ie0.Shop4NopProductDetails;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import l00.a;
import n5.g;
import nl.kruidvat.customer.app.model.Shop4NopType;
import o4.m;
import t2.e3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: FreeProductsCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¡\u0001\u0010\u0015\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lm9/a;", "Lie0/e0;", "freeProductsPagingItems", "", "userPoints", "", "", "Lie0/m0;", "details", "", "hasError", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ll30/j0;", "onRemoveFreeProduct", "onAddFreeProduct", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "onOpenFreeProducts", "Lkotlin/Function0;", "onShowFreeProductMaxQuantityWarning", "onGetDetails", "d", "(Lm9/a;ILjava/util/Map;ZLz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f87053a;

        public a(List list) {
            this.f87053a = list;
        }

        public final Object a(int i11) {
            this.f87053a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements z30.r<v2.f, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f87054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f87055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f87056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f87057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f87058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f87059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f87060g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l f87061h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.a f87062i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.l f87063j;

        public b(List list, List list2, Map map, int i11, int i12, boolean z11, z30.l lVar, z30.l lVar2, z30.a aVar, z30.l lVar3) {
            this.f87054a = list;
            this.f87055b = list2;
            this.f87056c = map;
            this.f87057d = i11;
            this.f87058e = i12;
            this.f87059f = z11;
            this.f87060g = lVar;
            this.f87061h = lVar2;
            this.f87062i = aVar;
            this.f87063j = lVar3;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(fVar) ? 4 : 2);
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(2039820996, i13, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            ProductUiState productUiState = (ProductUiState) this.f87054a.get(i11);
            interfaceC3901q.Y(-1279662032);
            float f11 = 10;
            o4.m mVarN = e3.n(n2.p.h(n2.j.c(x3.w(e3.r(o4.m.INSTANCE, l6.i.j(i11 == 0 ? 16 : 0), 0.0f, l6.i.j(i11 == kotlin.collections.u.p(this.f87055b) ? 16 : 0), 0.0f, 10, null), k00.a.d(240, 0.0f, new a.ScreenWidth(0.75f), interfaceC3901q, 6, 1)), ce0.a.c0(), b3.g.c(l6.i.j(f11))), l6.i.j(1), ce0.a.a(), b3.g.c(l6.i.j(f11))), l6.i.j(16));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarN);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            Shop4NopProductDetails shop4NopProductDetails = (Shop4NopProductDetails) this.f87056c.get(productUiState.getProduct().getCode());
            bd0.m.k(null, productUiState, this.f87057d - this.f87058e, this.f87059f, shop4NopProductDetails != null ? shop4NopProductDetails.getInfo() : null, shop4NopProductDetails != null ? shop4NopProductDetails.getLabel() : null, this.f87060g, this.f87061h, this.f87062i, this.f87063j, interfaceC3901q, 0, 1);
            interfaceC3901q.y();
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void d(final m9.a<ProductUiState> freeProductsPagingItems, final int i11, final Map<String, Shop4NopProductDetails> details, final boolean z11, final z30.l<? super Product, l30.j0> onRemoveFreeProduct, final z30.l<? super Product, l30.j0> onAddFreeProduct, final z30.l<? super Shop4NopType, l30.j0> onOpenFreeProducts, final z30.a<l30.j0> onShowFreeProductMaxQuantityWarning, final z30.l<? super Product, l30.j0> onGetDetails, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        int i14;
        InterfaceC3901q interfaceC3901q2;
        int i15;
        final List<ProductUiState> list;
        kotlin.jvm.internal.s.i(freeProductsPagingItems, "freeProductsPagingItems");
        kotlin.jvm.internal.s.i(details, "details");
        kotlin.jvm.internal.s.i(onRemoveFreeProduct, "onRemoveFreeProduct");
        kotlin.jvm.internal.s.i(onAddFreeProduct, "onAddFreeProduct");
        kotlin.jvm.internal.s.i(onOpenFreeProducts, "onOpenFreeProducts");
        kotlin.jvm.internal.s.i(onShowFreeProductMaxQuantityWarning, "onShowFreeProductMaxQuantityWarning");
        kotlin.jvm.internal.s.i(onGetDetails, "onGetDetails");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1554894032);
        if ((i12 & 6) == 0) {
            i13 = ((i12 & 8) == 0 ? interfaceC3901qJ.X(freeProductsPagingItems) : interfaceC3901qJ.G(freeProductsPagingItems) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 = i11;
            i13 |= interfaceC3901qJ.d(i14) ? 32 : 16;
        } else {
            i14 = i11;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(details) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onRemoveFreeProduct) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            i13 |= interfaceC3901qJ.G(onAddFreeProduct) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i12) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenFreeProducts) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(onShowFreeProductMaxQuantityWarning) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i13 |= interfaceC3901qJ.G(onGetDetails) ? 67108864 : 33554432;
        }
        if (interfaceC3901qJ.q((i13 & 38347923) != 38347922, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1554894032, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.FreeProductsCarouselComposable (FreeProductsCarouselComposable.kt:60)");
            }
            t2.j jVar = t2.j.f70622a;
            float f11 = 16;
            j.f fVarR = jVar.r(l6.i.j(f11));
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarP = e3.p(n2.j.d(companion, ce0.a.f0(), null, 2, null), 0.0f, l6.i.j(f11), 1, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarP);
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
            p.b(n2.j.d(x3.h(companion, 0.0f, 1, null), ce0.a.f0(), null, 2, null), interfaceC3901qJ, 6, 0);
            List<ProductUiState> listF = freeProductsPagingItems.h().f();
            j.f fVarR2 = jVar.r(l6.i.j(8));
            boolean zG = ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901qJ.G(listF) | interfaceC3901qJ.G(details) | ((i13 & 7168) == 2048) | ((57344 & i13) == 16384) | ((458752 & i13) == 131072) | ((29360128 & i13) == 8388608) | ((234881024 & i13) == 67108864);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                i15 = i13;
                list = listF;
                final int i16 = i14;
                objE = new z30.l() { // from class: xc0.q
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return t.e(list, details, i16, z11, onRemoveFreeProduct, onAddFreeProduct, onShowFreeProductMaxQuantityWarning, onGetDetails, (v2.r0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            } else {
                i15 = i13;
                list = listF;
            }
            boolean z12 = true;
            v2.e.h(null, null, null, false, fVarR2, null, null, false, null, (z30.l) objE, interfaceC3901qJ, 24576, 495);
            long jB0 = ce0.a.b0();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.my_kruidvat_free_products_action, interfaceC3901qJ, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(24);
            TextStyle textStyle = new TextStyle(ce0.a.s(), jG, new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, v4.r1.j(ce0.a.s()), null, null, 12, null);
            o4.m mVarP2 = e3.p(companion, l6.i.j(f11), 0.0f, 2, null);
            if ((i15 & 3670016) != 1048576) {
                z12 = false;
            }
            boolean zG2 = interfaceC3901qJ.G(list) | z12;
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: xc0.r
                    @Override // z30.a
                    public final Object invoke() {
                        return t.f(onOpenFreeProducts, list);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3007e2.h(strB, textStyle, mVarP2, jB0, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901qJ, 3456, 0, 0, 8388080);
            interfaceC3901q2 = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new z30.p() { // from class: xc0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return t.g(freeProductsPagingItems, i11, details, z11, onRemoveFreeProduct, onAddFreeProduct, onOpenFreeProducts, onShowFreeProductMaxQuantityWarning, onGetDetails, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(List list, Map map, int i11, boolean z11, z30.l lVar, z30.l lVar2, z30.a aVar, z30.l lVar3, v2.r0 LazyRow) {
        Double pointsForRedemption;
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        Iterator it = list.iterator();
        int iDoubleValue = 0;
        while (it.hasNext()) {
            ProductUiState productUiState = (ProductUiState) it.next();
            if (productUiState.getQuantity() > 0) {
                TopPromotion topPromotion = productUiState.getProduct().getTopPromotion();
                iDoubleValue += (topPromotion == null || (pointsForRedemption = topPromotion.getPointsForRedemption()) == null) ? 0 : (int) pointsForRedemption.doubleValue();
            }
        }
        LazyRow.c(list.size(), null, new a(list), h4.m.c(2039820996, true, new b(list, list, map, i11, iDoubleValue, z11, lVar, lVar2, aVar, lVar3)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(z30.l lVar, List list) {
        lVar.invoke(!list.isEmpty() ? Shop4NopType.ONLINE_FREE_PRODUCTS : Shop4NopType.IN_STORE_FREE_PRODUCTS);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(m9.a aVar, int i11, Map map, boolean z11, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar2, z30.l lVar4, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(aVar, i11, map, z11, lVar, lVar2, lVar3, aVar2, lVar4, interfaceC3901q, C3905q3.a(i12 | 1));
        return l30.j0.f45804a;
    }
}
