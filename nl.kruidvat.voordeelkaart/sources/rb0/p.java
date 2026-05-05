package rb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ie0.CatalogState;
import ie0.CategoryLayer;
import ie0.CategoryMedicalState;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g9;

/* JADX INFO: compiled from: CatalogHostScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a±\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lo4/m;", "modifier", "Lrb0/q;", "state", "Lie0/e;", "catalogState", "Lkotlin/Function2;", "", "", "routesProvider", "Lkotlin/Function0;", "Ll30/j0;", "onOpenSearch", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "onOpenCategory", "onOpenPromotion", "onOpenOpenPurchasedProducts", "onOpenWishlist", "onSearchByScan", "onMedGuideClick", "h", "(Lo4/m;Lrb0/q;Lie0/e;Lz30/p;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;III)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: compiled from: CatalogHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.catalog.CatalogHostScreenKt$CatalogHostScreen$3$1", f = "CatalogHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CatalogUiState f65494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f65495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65496d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CatalogUiState catalogUiState, C1876s1 c1876s1, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65494b = catalogUiState;
            this.f65495c = c1876s1;
            this.f65496d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65494b, this.f65495c, this.f65496d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f65493a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f65494b.getShouldResetRootLevel()) {
                C1851m0.Y(this.f65495c, this.f65496d, false, false, 4, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CatalogHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.a implements z30.a<l30.j0> {
        b(Object obj) {
            super(0, obj, C1876s1.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1876s1) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CatalogHostScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.a implements z30.a<l30.j0> {
        c(Object obj) {
            super(0, obj, C1876s1.class, "popBackStack", "popBackStack()Z", 8);
        }

        public final void a() {
            ((C1876s1) this.f45098a).V();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public static final void h(o4.m mVar, final CatalogUiState state, final CatalogState catalogState, final z30.p<? super Integer, ? super String, String> routesProvider, final z30.a<l30.j0> onOpenSearch, final z30.l<? super NavigationCategoryHierarchy, l30.j0> onOpenCategory, final z30.l<? super String, l30.j0> onOpenPromotion, final z30.a<l30.j0> onOpenOpenPurchasedProducts, final z30.a<l30.j0> onOpenWishlist, final z30.a<l30.j0> onSearchByScan, final z30.a<l30.j0> onMedGuideClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        int i15;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        int i16;
        String str;
        C1876s1 c1876s1;
        kotlin.jvm.internal.s.i(state, "state");
        kotlin.jvm.internal.s.i(catalogState, "catalogState");
        kotlin.jvm.internal.s.i(routesProvider, "routesProvider");
        kotlin.jvm.internal.s.i(onOpenSearch, "onOpenSearch");
        kotlin.jvm.internal.s.i(onOpenCategory, "onOpenCategory");
        kotlin.jvm.internal.s.i(onOpenPromotion, "onOpenPromotion");
        kotlin.jvm.internal.s.i(onOpenOpenPurchasedProducts, "onOpenOpenPurchasedProducts");
        kotlin.jvm.internal.s.i(onOpenWishlist, "onOpenWishlist");
        kotlin.jvm.internal.s.i(onSearchByScan, "onSearchByScan");
        kotlin.jvm.internal.s.i(onMedGuideClick, "onMedGuideClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1494870255);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i11 | 6;
            mVar2 = mVar;
        } else {
            mVar2 = mVar;
            if ((i11 & 6) == 0) {
                i14 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
            } else {
                i14 = i11;
            }
        }
        if ((i11 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(state) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= interfaceC3901qJ.G(catalogState) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= interfaceC3901qJ.G(routesProvider) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenSearch) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenCategory) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenPromotion) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenOpenPurchasedProducts) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onOpenWishlist) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i14 |= interfaceC3901qJ.G(onSearchByScan) ? 536870912 : 268435456;
        }
        int i18 = i14;
        if ((i12 & 6) == 0) {
            i15 = i12 | (interfaceC3901qJ.G(onMedGuideClick) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if (interfaceC3901qJ.q(((i18 & 306783379) == 306783378 && (i15 & 3) == 2) ? false : true, i18 & 1)) {
            o4.m mVar4 = i17 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1494870255, i18, i15, "nl.kruidvat.customer.app.ui.catalog.CatalogHostScreen (CatalogHostScreen.kt:29)");
            }
            if (catalogState.getIsLoading()) {
                interfaceC3901qJ.Y(-835659959);
                C3042h7.b(null, 0L, 0.0f, 0.0f, interfaceC3901qJ, 0, 15);
                interfaceC3901qJ.R();
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M == null) {
                    return;
                }
                final o4.m mVar5 = mVar4;
                pVar = new z30.p() { // from class: rb0.i
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return p.i(mVar5, state, catalogState, routesProvider, onOpenSearch, onOpenCategory, onOpenPromotion, onOpenOpenPurchasedProducts, onOpenWishlist, onSearchByScan, onMedGuideClick, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                };
            } else {
                interfaceC3901qJ.Y(-836860589);
                interfaceC3901qJ.R();
                final HashMap<String, CategoryLayer> mapC = catalogState.c();
                if (mapC.isEmpty()) {
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    interfaceC3878m4M = interfaceC3901qJ.m();
                    if (interfaceC3878m4M == null) {
                        return;
                    }
                    final o4.m mVar6 = mVar4;
                    pVar = new z30.p() { // from class: rb0.j
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return p.j(mVar6, state, catalogState, routesProvider, onOpenSearch, onOpenCategory, onOpenPromotion, onOpenOpenPurchasedProducts, onOpenWishlist, onSearchByScan, onMedGuideClick, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    o4.m mVar7 = mVar4;
                    String strInvoke = routesProvider.invoke(0, "RootCategory");
                    final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
                    Boolean boolValueOf = Boolean.valueOf(state.getShouldResetRootLevel());
                    int i19 = i18 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    boolean zG = (i19 == 32) | interfaceC3901qJ.G(c1876s1B) | interfaceC3901qJ.X(strInvoke);
                    Object objE = interfaceC3901qJ.E();
                    if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new a(state, c1876s1B, strInvoke, null);
                        interfaceC3901qJ.w(objE);
                    }
                    C3833g1.f(boolValueOf, (z30.p) objE, interfaceC3901qJ, 0);
                    boolean zG2 = ((i15 & 14) == 4) | interfaceC3901qJ.G(mapC) | ((i18 & 7168) == 2048) | interfaceC3901qJ.G(c1876s1B) | ((458752 & i18) == 131072) | (i19 == 32) | ((57344 & i18) == 16384) | ((29360128 & i18) == 8388608) | ((234881024 & i18) == 67108864) | ((1879048192 & i18) == 536870912) | interfaceC3901qJ.G(catalogState) | ((3670016 & i18) == 1048576);
                    Object objE2 = interfaceC3901qJ.E();
                    if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                        i16 = i18;
                        str = strInvoke;
                        z30.l lVar = new z30.l() { // from class: rb0.k
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return p.k(mapC, routesProvider, c1876s1B, onOpenCategory, state, onOpenSearch, onOpenOpenPurchasedProducts, onOpenWishlist, onSearchByScan, catalogState, onOpenPromotion, onMedGuideClick, (C1864p1) obj);
                            }
                        };
                        c1876s1 = c1876s1B;
                        interfaceC3901qJ.w(lVar);
                        objE2 = lVar;
                    } else {
                        i16 = i18;
                        str = strInvoke;
                        c1876s1 = c1876s1B;
                    }
                    interfaceC3901q2 = interfaceC3901qJ;
                    g9.f(c1876s1, str, mVar7, null, null, null, null, null, null, (z30.l) objE2, interfaceC3901q2, (i16 << 6) & 896, 504);
                    mVar3 = mVar7;
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }
            }
            interfaceC3878m4M.a(pVar);
        }
        interfaceC3901q2 = interfaceC3901qJ;
        interfaceC3901q2.N();
        mVar3 = mVar2;
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: rb0.l
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p.o(mVar3, state, catalogState, routesProvider, onOpenSearch, onOpenCategory, onOpenPromotion, onOpenOpenPurchasedProducts, onOpenWishlist, onSearchByScan, onMedGuideClick, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(o4.m mVar, CatalogUiState catalogUiState, CatalogState catalogState, z30.p pVar, z30.a aVar, z30.l lVar, z30.l lVar2, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(mVar, catalogUiState, catalogState, pVar, aVar, lVar, lVar2, aVar2, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(o4.m mVar, CatalogUiState catalogUiState, CatalogState catalogState, z30.p pVar, z30.a aVar, z30.l lVar, z30.l lVar2, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(mVar, catalogUiState, catalogState, pVar, aVar, lVar, lVar2, aVar2, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(final HashMap map, final z30.p pVar, final C1876s1 c1876s1, final z30.l lVar, final CatalogUiState catalogUiState, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, final z30.a aVar4, final CatalogState catalogState, final z30.l lVar2, final z30.a aVar5, C1864p1 c1864p1) {
        C1864p1 KVNavHost = c1864p1;
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        Set<Map.Entry> setEntrySet = map.entrySet();
        kotlin.jvm.internal.s.h(setEntrySet, "<get-entries>(...)");
        for (final Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            kotlin.jvm.internal.s.h(key, "<get-key>(...)");
            g9.s.c(KVNavHost, (String) key, null, null, null, null, null, null, null, h4.m.c(-1813667386, true, new z30.r() { // from class: rb0.m
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return p.l(entry, pVar, map, c1876s1, lVar, catalogUiState, aVar, aVar2, aVar3, aVar4, catalogState, lVar2, aVar5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 254, null);
            KVNavHost = c1864p1;
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(Map.Entry entry, final z30.p pVar, final HashMap map, final C1876s1 c1876s1, final z30.l lVar, CatalogUiState catalogUiState, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, CatalogState catalogState, z30.l lVar2, z30.a aVar5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1813667386, i11, -1, "nl.kruidvat.customer.app.ui.catalog.CatalogHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CatalogHostScreen.kt:59)");
        }
        Object value = entry.getValue();
        kotlin.jvm.internal.s.h(value, "<get-value>(...)");
        final CategoryLayer categoryLayer = (CategoryLayer) value;
        boolean zX = interfaceC3901q.X(pVar) | interfaceC3901q.G(categoryLayer) | interfaceC3901q.G(map) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.l() { // from class: rb0.n
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return p.m(pVar, categoryLayer, map, c1876s1, (String) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        z30.l lVar3 = (z30.l) objE;
        boolean zG = interfaceC3901q.G(categoryLayer) | interfaceC3901q.X(lVar);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: rb0.o
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return p.n(categoryLayer, lVar, (NavigationCategoryHierarchy) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.l lVar4 = (z30.l) objE2;
        int level = categoryLayer.getLevel();
        if (level == 0) {
            interfaceC3901q.Y(-275647744);
            j0.h(categoryLayer.getNavigation(), catalogUiState.getShowQuickLinks(), null, lVar4, lVar3, aVar, aVar2, aVar3, aVar4, interfaceC3901q, 0, 4);
            interfaceC3901q.R();
        } else if (level != 1) {
            interfaceC3901q.Y(-274242824);
            NavigationCategoryHierarchy navigation = categoryLayer.getNavigation();
            CategoryMedicalState medicalState = categoryLayer.getMedicalState();
            boolean zG2 = interfaceC3901q.G(c1876s1);
            Object objE3 = interfaceC3901q.E();
            if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new c(c1876s1);
                interfaceC3901q.w(objE3);
            }
            f1.m(navigation, medicalState, null, lVar4, lVar3, (z30.a) objE3, aVar5, interfaceC3901q, 0, 4);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-275002107);
            NavigationCategoryHierarchy navigation2 = categoryLayer.getNavigation();
            long color = categoryLayer.getColor();
            CategoryMedicalState medicalState2 = categoryLayer.getMedicalState();
            CategoryPromotions categoryPromotions = catalogState.d().get(categoryLayer.getNavigation().getId());
            List<PromotionTile> promotionTiles = categoryPromotions != null ? categoryPromotions.getPromotionTiles() : null;
            if (promotionTiles == null) {
                promotionTiles = kotlin.collections.u.n();
            }
            boolean zG3 = interfaceC3901q.G(c1876s1);
            Object objE4 = interfaceC3901q.E();
            if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new b(c1876s1);
                interfaceC3901q.w(objE4);
            }
            v0.u(navigation2, promotionTiles, color, medicalState2, null, lVar4, lVar3, (z30.a) objE4, lVar2, aVar5, interfaceC3901q, 0, 16);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(z30.p pVar, CategoryLayer categoryLayer, HashMap map, C1876s1 c1876s1, String categoryId) {
        kotlin.jvm.internal.s.i(categoryId, "categoryId");
        String str = (String) pVar.invoke(Integer.valueOf(categoryLayer.getLevel() + 1), categoryId);
        CategoryLayer categoryLayer2 = (CategoryLayer) map.get(str);
        if (categoryLayer2 != null) {
            e90.a.f25306a.a(new k80.a(categoryLayer2));
            C1851m0.T(c1876s1, str, null, null, 6, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(CategoryLayer categoryLayer, z30.l lVar, NavigationCategoryHierarchy it) {
        kotlin.jvm.internal.s.i(it, "it");
        e90.a.f25306a.a(new k80.a(categoryLayer.getLevel() + 1, it.getName()));
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(o4.m mVar, CatalogUiState catalogUiState, CatalogState catalogState, z30.p pVar, z30.a aVar, z30.l lVar, z30.l lVar2, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(mVar, catalogUiState, catalogState, pVar, aVar, lVar, lVar2, aVar2, aVar3, aVar4, aVar5, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }
}
