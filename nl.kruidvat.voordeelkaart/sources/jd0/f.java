package jd0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import id0.e4;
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
import kotlin.cf;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import l6.x;
import ld0.ProductFiltersUiState;
import n2.v2;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import x5.PlatformTextStyle;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: ProductListActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n2\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00070\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo4/m;", "modifier", "Lid0/e4$h;", "uiState", "Lld0/b;", "filtersState", "Lkotlin/Function0;", "Ll30/j0;", "onSortingClick", "onFilteringClicked", "Lkotlin/Function1;", "", "onTogglePromoQuickFilter", "Lkotlin/Function2;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Value;", "onToggleKvBrandQuickFilter", "f", "(Lo4/m;Lid0/e4$h;Lld0/b;Lz30/a;Lz30/a;Lz30/l;Lz30/p;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final void f(m mVar, final e4.ProductListActionsUiState uiState, final ProductFiltersUiState filtersState, final z30.a<j0> onSortingClick, final z30.a<j0> onFilteringClicked, final l<? super Boolean, j0> onTogglePromoQuickFilter, final p<? super Boolean, ? super List<Value>, j0> onToggleKvBrandQuickFilter, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        m mVar3;
        String name;
        h4.f fVarE;
        s.i(uiState, "uiState");
        s.i(filtersState, "filtersState");
        s.i(onSortingClick, "onSortingClick");
        s.i(onFilteringClicked, "onFilteringClicked");
        s.i(onTogglePromoQuickFilter, "onTogglePromoQuickFilter");
        s.i(onToggleKvBrandQuickFilter, "onToggleKvBrandQuickFilter");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2130936806);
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
            i13 |= interfaceC3901qJ.G(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(filtersState) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onSortingClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onFilteringClicked) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onTogglePromoQuickFilter) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onToggleKvBrandQuickFilter) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-2130936806, i13, -1, "nl.kruidvat.customer.app.ui.plp.actions.ProductListActions (ProductListActions.kt:52)");
            }
            if (uiState.getIsDefaultSorting()) {
                interfaceC3901qJ.Y(869143246);
                name = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_list_sorting_action, interfaceC3901qJ, 6);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(1173706292);
                SortType currentSorting = uiState.getCurrentSorting();
                name = currentSorting != null ? currentSorting.getName() : null;
                if (name == null) {
                    interfaceC3901qJ.Y(869146478);
                    name = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_list_sorting_action, interfaceC3901qJ, 6);
                } else {
                    interfaceC3901qJ.Y(869145486);
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.R();
            }
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarR = j.f70622a.r(i.j(4));
            final String str = name;
            float f11 = 16;
            m mVarP = e3.p(v2.c(x3.h(mVar4, 0.0f, 1, null), v2.d(0, interfaceC3901qJ, 0, 1), false, null, false, 14, null), i.j(f11), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarP);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_list_filtering_action, interfaceC3901qJ, 6);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            float fG = k00.a.g(36, interfaceC3901qJ, 6);
            float fJ = i.j(f11);
            long jY = ce0.a.Y();
            long jX = ce0.a.x();
            float f12 = 1;
            float fJ2 = i.j(f12);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_filter, r1.j(ce0.a.B()), null, null, 12, null);
            if (uiState.getFiltersCount() != 0) {
                accessibleIconParams = null;
            }
            if (uiState.getFiltersCount() > 0) {
                interfaceC3901qJ.Y(-912077635);
                fVarE = h4.m.e(-1945228831, true, new p() { // from class: jd0.a
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return f.g(uiState, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901qJ, 54);
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-911296033);
                interfaceC3901qJ.R();
                fVarE = null;
            }
            mVar3 = mVar4;
            int i15 = i13;
            C3007e2.h(strB, textStyle, null, jY, 0L, jX, fJ2, null, false, accessibleIconParams, null, null, false, fG, fJ, 0.0f, null, 0, null, false, true, null, fVarE, onFilteringClicked, interfaceC3901qJ, 1772544, 24576, ((i13 >> 3) & 7168) | 6, 3120532);
            TextStyle textStyle2 = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            m.Companion companion2 = m.INSTANCE;
            boolean zX = interfaceC3901qJ.X(str);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: jd0.b
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return f.h(str, (i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            boolean z11 = false;
            C3007e2.h(str, textStyle2, w.d(companion2, false, (l) objE, 1, null), ce0.a.Y(), 0L, uiState.getIsDefaultSorting() ? ce0.a.x() : ce0.a.i(), i.j(f12), null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_sort_plp, r1.j(ce0.a.B()), i.d(k00.a.g(24, interfaceC3901qJ, 6)), null, 8, null), null, null, false, k00.a.g(36, interfaceC3901qJ, 6), i.j(f11), 0.0f, null, 0, null, false, true, null, null, onSortingClick, interfaceC3901qJ, 1575936, 24576, (i15 & 7168) | 6, 7314832);
            interfaceC3901q2 = interfaceC3901qJ;
            if (filtersState.getShowPromoQuickFilter()) {
                interfaceC3901q2.Y(-910162610);
                final boolean isPromoQuickFilterActive = filtersState.getIsPromoQuickFilterActive();
                String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_quick_filter_promotions, interfaceC3901q2, 6);
                TextStyle textStyle3 = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
                float fG2 = k00.a.g(36, interfaceC3901q2, 6);
                float fJ3 = i.j(f11);
                long jY2 = ce0.a.Y();
                float fJ4 = i.j(f12);
                long jI = isPromoQuickFilterActive ? ce0.a.i() : ce0.a.x();
                AccessibleIconParams accessibleIconParams2 = isPromoQuickFilterActive ? new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_check_16, r1.j(ce0.a.O()), i.d(k00.a.g(24, interfaceC3901q2, 6)), null, 8, null) : null;
                boolean zB = ((i15 & 458752) == 131072) | interfaceC3901q2.b(isPromoQuickFilterActive);
                Object objE2 = interfaceC3901q2.E();
                if (zB || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: jd0.c
                        @Override // z30.a
                        public final Object invoke() {
                            return f.i(onTogglePromoQuickFilter, isPromoQuickFilterActive);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                C3007e2.h(strB2, textStyle3, null, jY2, 0L, jI, fJ4, null, false, null, null, accessibleIconParams2, false, fG2, fJ3, 0.0f, null, 0, null, false, true, null, null, (z30.a) objE2, interfaceC3901q2, 1575936, 24576, 6, 7313300);
            } else {
                interfaceC3901q2.Y(-915965500);
            }
            interfaceC3901q2.R();
            if (filtersState.getShowBrandQuickFilter()) {
                interfaceC3901q2.Y(-908929678);
                final boolean isBrandQuickFilterActive = filtersState.getIsBrandQuickFilterActive();
                String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.plp_quick_filter_kruidvat, interfaceC3901q2, 6);
                TextStyle textStyle4 = new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
                float fG3 = k00.a.g(36, interfaceC3901q2, 6);
                float fJ5 = i.j(f11);
                long jY3 = ce0.a.Y();
                float fJ6 = i.j(f12);
                long jI2 = isBrandQuickFilterActive ? ce0.a.i() : ce0.a.x();
                AccessibleIconParams accessibleIconParams3 = new AccessibleIconParams(isBrandQuickFilterActive ? nl.kruidvat.voordeelkaart.R.drawable.icon_check_16 : nl.kruidvat.voordeelkaart.R.drawable.icon_nav_home_inverted, r1.j(isBrandQuickFilterActive ? ce0.a.O() : r1.INSTANCE.h()), i.d(k00.a.g(24, interfaceC3901q2, 6)), Integer.valueOf(isBrandQuickFilterActive ? nl.kruidvat.voordeelkaart.R.string.accessibility_icon_filter_kv_mark_active : nl.kruidvat.voordeelkaart.R.string.accessibility_icon_filter_kv_mark_inactive), null);
                boolean zG = interfaceC3901q2.G(filtersState);
                if ((i15 & 3670016) == 1048576) {
                    z11 = true;
                }
                boolean zB2 = zG | z11 | interfaceC3901q2.b(isBrandQuickFilterActive);
                Object objE3 = interfaceC3901q2.E();
                if (zB2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: jd0.d
                        @Override // z30.a
                        public final Object invoke() {
                            return f.j(filtersState, onToggleKvBrandQuickFilter, isBrandQuickFilterActive);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                C3007e2.h(strB3, textStyle4, null, jY3, 0L, jI2, fJ6, null, false, null, null, accessibleIconParams3, false, fG3, fJ5, 0.0f, null, 0, null, false, true, null, null, (z30.a) objE3, interfaceC3901q2, 1575936, 24576, 6, 7313300);
            } else {
                interfaceC3901q2.Y(-915965500);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final m mVar5 = mVar3;
            interfaceC3878m4M.a(new p() { // from class: jd0.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.k(mVar5, uiState, filtersState, onSortingClick, onFilteringClicked, onTogglePromoQuickFilter, onToggleKvBrandQuickFilter, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(e4.ProductListActionsUiState productListActionsUiState, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1945228831, i11, -1, "nl.kruidvat.customer.app.ui.plp.actions.ProductListActions.<anonymous>.<anonymous> (ProductListActions.kt:89)");
            }
            String strValueOf = String.valueOf(productListActionsUiState.getFiltersCount());
            long jJ0 = ce0.a.J0();
            long jG = x.g(16);
            long jG2 = x.g(20);
            cf.b(null, strValueOf, jJ0, new TextStyle(ce0.a.t0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, new PlatformTextStyle(false), null, 0, 0, null, 16089048, null), 2, interfaceC3901q, 24960, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(l lVar, boolean z11) {
        lVar.invoke(Boolean.valueOf(z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(ProductFiltersUiState productFiltersUiState, p pVar, boolean z11) {
        List<Value> listC = productFiltersUiState.c();
        if (listC != null) {
            pVar.invoke(Boolean.valueOf(z11), listC);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(m mVar, e4.ProductListActionsUiState productListActionsUiState, ProductFiltersUiState productFiltersUiState, z30.a aVar, z30.a aVar2, l lVar, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, productListActionsUiState, productFiltersUiState, aVar, aVar2, lVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
