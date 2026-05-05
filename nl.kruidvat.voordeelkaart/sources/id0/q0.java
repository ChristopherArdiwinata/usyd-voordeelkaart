package id0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.product.Facet;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Value;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.criteo.model.CriteoPlacementDetail;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.CartUpdate;
import id0.e4;
import ie0.ProductUiState;
import java.util.List;
import java.util.Set;
import kk0.CMessagesState;
import kotlin.C3169u9;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ld0.ProductFiltersUiState;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.utils.ConnectionUiState;
import pa0.c;

/* JADX INFO: compiled from: ProductListFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001au\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001a\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006(²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u0004\u0018\u00010\u001f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\"\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020#8\nX\u008a\u0084\u0002²\u0006\u0012\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u0004\u0018\u00010\u001f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\"\u001a\u0004\u0018\u00010!8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lid0/e4;", "plpViewModel", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "onSearchByScan", "onOpenWishlist", "onOpenPurchasedProducts", "Lkotlin/Function2;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "onProductSelected", "s", "(Lo4/m;Lid0/e4;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/p;Lz3/q;II)V", "Lnl/kruidvat/customer/utils/m;", "connectionState", "Lkk0/a;", "messagesState", "Lid0/e4$k;", "productListUiState", "Lid0/e4$j;", "headerUiState", "Lid0/e4$h;", "actionsUiState", "Lpa0/c$b;", "eventsUiState", "", "", "recentSearchTerms", "Lid0/e4$m;", "offlineNoteState", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Lld0/b;", "filtersUiState", "", "Lie0/e0;", "highlightedProducts", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.ProductListFragmentKt$PLPContainerScreen$1$1$1", f = "ProductListFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4 f37788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ nl.kruidvat.customer.app.core.c f37789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MainTabActivity f37790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<e4.ProductListUiState> f37791e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e4 e4Var, nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, InterfaceC3928t5<e4.ProductListUiState> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37788b = e4Var;
            this.f37789c = cVar;
            this.f37790d = mainTabActivity;
            this.f37791e = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37788b, this.f37789c, this.f37790d, this.f37791e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f37787a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            String webViewUrl = q0.x(this.f37791e).getWebViewUrl();
            if (webViewUrl != null) {
                this.f37788b.o0();
                nl.kruidvat.customer.app.core.c.y(this.f37789c, this.f37790d, webViewUrl, null, false, 12, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a0 extends kotlin.jvm.internal.p implements z30.l<SortType, l30.j0> {
        a0(Object obj) {
            super(1, obj, e4.class, "setSorting", "setSorting(Lcom/ovolab/asw/consumer2/network/model/SortType;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(SortType sortType) {
            m(sortType);
            return l30.j0.f45804a;
        }

        public final void m(SortType sortType) {
            ((e4) this.receiver).P0(sortType);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.l<Boolean, l30.j0> {
        b(Object obj) {
            super(1, obj, e4.class, "togglePromoQuickFilter", "togglePromoQuickFilter(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return l30.j0.f45804a;
        }

        public final void m(boolean z11) {
            ((e4) this.receiver).W0(z11);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b0 extends kotlin.jvm.internal.p implements z30.s<Product, Integer, g80.c, Boolean, jd0.g, l30.j0> {
        b0(Object obj) {
            super(5, obj, e4.class, "toggleWishlist", "toggleWishlist(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILnl/kruidvat/customer/app/analytics/entities/ListId;ZLnl/kruidvat/customer/app/ui/plp/actions/ProductListVisualization;)V", 0);
        }

        public final void m(Product p02, int i11, g80.c p22, boolean z11, jd0.g gVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p22, "p2");
            ((e4) this.receiver).Y0(p02, i11, p22, z11, gVar);
        }

        @Override // z30.s
        public /* bridge */ /* synthetic */ l30.j0 y(Product product, Integer num, g80.c cVar, Boolean bool, jd0.g gVar) {
            m(product, num.intValue(), cVar, bool.booleanValue(), gVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.p<Boolean, List<? extends Value>, l30.j0> {
        c(Object obj) {
            super(2, obj, e4.class, "toggleBrandQuickFilter", "toggleBrandQuickFilter(ZLjava/util/List;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, List<? extends Value> list) {
            m(bool.booleanValue(), list);
            return l30.j0.f45804a;
        }

        public final void m(boolean z11, List<Value> p12) {
            kotlin.jvm.internal.s.i(p12, "p1");
            ((e4) this.receiver).T0(z11, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c0 extends kotlin.jvm.internal.p implements z30.p<Value, Facet, l30.j0> {
        c0(Object obj) {
            super(2, obj, ld0.d.class, "toggleFilterValue", "toggleFilterValue(Lcom/ovolab/asw/consumer2/network/model/product/Value;Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Value value, Facet facet) {
            m(value, facet);
            return l30.j0.f45804a;
        }

        public final void m(Value p02, Facet p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            ((ld0.d) this.receiver).p(p02, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        d(Object obj) {
            super(1, obj, e4.class, "saveRecentTerms", "saveRecentTerms(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).E0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class d0 extends kotlin.jvm.internal.p implements z30.l<Facet, l30.j0> {
        d0(Object obj) {
            super(1, obj, ld0.d.class, "selectFilterDetails", "selectFilterDetails(Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Facet facet) {
            m(facet);
            return l30.j0.f45804a;
        }

        public final void m(Facet facet) {
            ((ld0.d) this.receiver).n(facet);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        e(Object obj) {
            super(0, obj, e4.class, "deleteRecentTerms", "deleteRecentTerms()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).p0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class e0 extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        e0(Object obj) {
            super(0, obj, e4.class, "resetFilters", "resetFilters()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).D0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        f(Object obj) {
            super(1, obj, e4.class, "updateOfflineNoteText", "updateOfflineNoteText(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).e1(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class f0 extends kotlin.jvm.internal.p implements z30.l<Facet, l30.j0> {
        f0(Object obj) {
            super(1, obj, ld0.d.class, "resetFilter", "resetFilter(Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Facet facet) {
            m(facet);
            return l30.j0.f45804a;
        }

        public final void m(Facet p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ld0.d) this.receiver).m(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        g(Object obj) {
            super(1, obj, e4.class, "toggleOfflineNoteState", "toggleOfflineNoteState(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).V0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class g0 extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        g0(Object obj) {
            super(0, obj, e4.class, "submitFilters", "submitFilters()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).R0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h extends kotlin.jvm.internal.p implements z30.l<Product, l30.j0> {
        h(Object obj) {
            super(1, obj, e4.class, "addProductNote", "addProductNote(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            m(product);
            return l30.j0.f45804a;
        }

        public final void m(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).m0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class h0 extends kotlin.jvm.internal.p implements z30.l<Boolean, l30.j0> {
        h0(Object obj) {
            super(1, obj, e4.class, "togglePromoQuickFilter", "togglePromoQuickFilter(Z)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
            m(bool.booleanValue());
            return l30.j0.f45804a;
        }

        public final void m(boolean z11) {
            ((e4) this.receiver).W0(z11);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class i extends kotlin.jvm.internal.p implements z30.p<CriteoPlacementDetail, String, l30.j0> {
        i(Object obj) {
            super(2, obj, le0.b.class, "onViewBeacon", "onViewBeacon(Lcom/ovolab/criteo/model/CriteoPlacementDetail;Ljava/lang/String;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(CriteoPlacementDetail criteoPlacementDetail, String str) {
            m(criteoPlacementDetail, str);
            return l30.j0.f45804a;
        }

        public final void m(CriteoPlacementDetail p02, String p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            ((le0.b) this.receiver).d(p02, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class j extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        j(Object obj) {
            super(0, obj, e4.class, "onToggleVisualization", "onToggleVisualization()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).A0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class k extends kotlin.jvm.internal.p implements z30.l<SortType, l30.j0> {
        k(Object obj) {
            super(1, obj, e4.class, "setSorting", "setSorting(Lcom/ovolab/asw/consumer2/network/model/SortType;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(SortType sortType) {
            m(sortType);
            return l30.j0.f45804a;
        }

        public final void m(SortType sortType) {
            ((e4) this.receiver).P0(sortType);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class l extends kotlin.jvm.internal.p implements z30.s<Product, Integer, g80.c, Boolean, jd0.g, l30.j0> {
        l(Object obj) {
            super(5, obj, e4.class, "toggleWishlist", "toggleWishlist(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILnl/kruidvat/customer/app/analytics/entities/ListId;ZLnl/kruidvat/customer/app/ui/plp/actions/ProductListVisualization;)V", 0);
        }

        public final void m(Product p02, int i11, g80.c p22, boolean z11, jd0.g gVar) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p22, "p2");
            ((e4) this.receiver).Y0(p02, i11, p22, z11, gVar);
        }

        @Override // z30.s
        public /* bridge */ /* synthetic */ l30.j0 y(Product product, Integer num, g80.c cVar, Boolean bool, jd0.g gVar) {
            m(product, num.intValue(), cVar, bool.booleanValue(), gVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class m extends kotlin.jvm.internal.p implements z30.p<Value, Facet, l30.j0> {
        m(Object obj) {
            super(2, obj, ld0.d.class, "toggleFilterValue", "toggleFilterValue(Lcom/ovolab/asw/consumer2/network/model/product/Value;Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Value value, Facet facet) {
            m(value, facet);
            return l30.j0.f45804a;
        }

        public final void m(Value p02, Facet p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            ((ld0.d) this.receiver).p(p02, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class n extends kotlin.jvm.internal.p implements z30.l<Facet, l30.j0> {
        n(Object obj) {
            super(1, obj, ld0.d.class, "selectFilterDetails", "selectFilterDetails(Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Facet facet) {
            m(facet);
            return l30.j0.f45804a;
        }

        public final void m(Facet facet) {
            ((ld0.d) this.receiver).n(facet);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class o extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        o(Object obj) {
            super(0, obj, e4.class, "resetFilters", "resetFilters()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).D0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class p extends kotlin.jvm.internal.p implements z30.l<Facet, l30.j0> {
        p(Object obj) {
            super(1, obj, ld0.d.class, "resetFilter", "resetFilter(Lcom/ovolab/asw/consumer2/network/model/product/Facet;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Facet facet) {
            m(facet);
            return l30.j0.f45804a;
        }

        public final void m(Facet p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ld0.d) this.receiver).m(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class q extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        q(Object obj) {
            super(0, obj, e4.class, "submitFilters", "submitFilters()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).R0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class r extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        r(Object obj) {
            super(0, obj, e4.class, "onToggleVisualization", "onToggleVisualization()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).A0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class s extends kotlin.jvm.internal.p implements z30.p<Boolean, List<? extends Value>, l30.j0> {
        s(Object obj) {
            super(2, obj, e4.class, "toggleBrandQuickFilter", "toggleBrandQuickFilter(ZLjava/util/List;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool, List<? extends Value> list) {
            m(bool.booleanValue(), list);
            return l30.j0.f45804a;
        }

        public final void m(boolean z11, List<Value> p12) {
            kotlin.jvm.internal.s.i(p12, "p1");
            ((e4) this.receiver).T0(z11, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class t extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        t(Object obj) {
            super(1, obj, e4.class, "saveRecentTerms", "saveRecentTerms(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).E0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class u extends kotlin.jvm.internal.p implements z30.a<l30.j0> {
        u(Object obj) {
            super(0, obj, e4.class, "deleteRecentTerms", "deleteRecentTerms()V", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            m();
            return l30.j0.f45804a;
        }

        public final void m() {
            ((e4) this.receiver).p0();
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class v extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        v(Object obj) {
            super(1, obj, e4.class, "updateOfflineNoteText", "updateOfflineNoteText(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).e1(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class w extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        w(Object obj) {
            super(1, obj, e4.class, "toggleOfflineNoteState", "toggleOfflineNoteState(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).V0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class x extends kotlin.jvm.internal.p implements z30.l<Product, l30.j0> {
        x(Object obj) {
            super(1, obj, e4.class, "addProductNote", "addProductNote(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            m(product);
            return l30.j0.f45804a;
        }

        public final void m(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((e4) this.receiver).m0(p02);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class y extends kotlin.jvm.internal.p implements z30.p<CriteoPlacementDetail, String, l30.j0> {
        y(Object obj) {
            super(2, obj, le0.b.class, "onViewBeacon", "onViewBeacon(Lcom/ovolab/criteo/model/CriteoPlacementDetail;Ljava/lang/String;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(CriteoPlacementDetail criteoPlacementDetail, String str) {
            m(criteoPlacementDetail, str);
            return l30.j0.f45804a;
        }

        public final void m(CriteoPlacementDetail p02, String p12) {
            kotlin.jvm.internal.s.i(p02, "p0");
            kotlin.jvm.internal.s.i(p12, "p1");
            ((le0.b) this.receiver).d(p02, p12);
        }
    }

    /* JADX INFO: compiled from: ProductListFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class z extends kotlin.jvm.internal.p implements z30.l<String, l30.j0> {
        z(Object obj) {
            super(1, obj, le0.b.class, "trackBeacon", "trackBeacon(Ljava/lang/String;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(String str) {
            m(str);
            return l30.j0.f45804a;
        }

        public final void m(String str) {
            ((le0.b) this.receiver).e(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(e4 e4Var, InterfaceC3928t5 interfaceC3928t5, CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        e4Var.Z0(cartUpdate, y(interfaceC3928t5).getSearchedText());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(e4 e4Var, c.a event) {
        kotlin.jvm.internal.s.i(event, "event");
        e4Var.B(event.getIdentifier());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(e4 e4Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        e4.N0(e4Var, it, null, 2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.B1();
        }
        return l30.j0.f45804a;
    }

    private static final c.EventUiState E(InterfaceC3928t5<c.EventUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            MainTabActivity.p1(mainTabActivity, null, 1, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, String str) {
        nl.kruidvat.customer.app.core.c.y(cVar, mainTabActivity, str, null, false, 12, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(e4 e4Var, String str) {
        e4Var.getCriteoProductsUseCase().e(str);
        return l30.j0.f45804a;
    }

    private static final Set<String> I(InterfaceC3928t5<? extends Set<String>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final e4.SearchOfflineNoteState J(InterfaceC3928t5<e4.SearchOfflineNoteState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final User K(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final ProductFiltersUiState L(InterfaceC3928t5<ProductFiltersUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final List<ProductUiState> M(InterfaceC3928t5<? extends List<ProductUiState>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 N(final id0.e4 r50, o4.m r51, boolean r52, z30.a r53, final nl.kruidvat.customer.app.ui.main.MainTabActivity r54, z30.a r55, z30.a r56, z30.a r57, final nl.kruidvat.customer.app.core.c r58, z30.l r59, kotlin.InterfaceC3928t5 r60, kotlin.InterfaceC3901q r61, int r62) {
        /*
            Method dump skipped, instruction units count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id0.q0.N(id0.e4, o4.m, boolean, z30.a, nl.kruidvat.customer.app.ui.main.MainTabActivity, z30.a, z30.a, z30.a, nl.kruidvat.customer.app.core.c, z30.l, z3.t5, z3.q, int):l30.j0");
    }

    private static final Set<String> O(InterfaceC3928t5<? extends Set<String>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final e4.ProductListHeaderUiState P(InterfaceC3928t5<e4.ProductListHeaderUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final e4.SearchOfflineNoteState Q(InterfaceC3928t5<e4.SearchOfflineNoteState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(MainTabActivity mainTabActivity, Product product, boolean z11) {
        if (mainTabActivity != null) {
            MainTabActivity.v1(mainTabActivity, product != null ? product.getCode() : null, z11, false, 4, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(e4 e4Var, InterfaceC3928t5 interfaceC3928t5, CartUpdate it) {
        kotlin.jvm.internal.s.i(it, "it");
        e4Var.Z0(it, P(interfaceC3928t5).getSearchedText());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(e4 e4Var, c.a event) {
        kotlin.jvm.internal.s.i(event, "event");
        e4Var.B(event.getIdentifier());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(e4 e4Var, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        e4.N0(e4Var, it, null, 2, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            mainTabActivity.B1();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(MainTabActivity mainTabActivity) {
        if (mainTabActivity != null) {
            MainTabActivity.p1(mainTabActivity, null, 1, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, String str) {
        nl.kruidvat.customer.app.core.c.y(cVar, mainTabActivity, str, null, false, 12, null);
        return l30.j0.f45804a;
    }

    private static final User Y(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(o4.m mVar, e4 e4Var, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, e4Var, aVar, aVar2, aVar3, aVar4, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void s(o4.m mVar, final e4 plpViewModel, final z30.a<l30.j0> onBack, final z30.a<l30.j0> onSearchByScan, final z30.a<l30.j0> onOpenWishlist, final z30.a<l30.j0> onOpenPurchasedProducts, final z30.p<? super Product, ? super Boolean, l30.j0> onProductSelected, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(plpViewModel, "plpViewModel");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onSearchByScan, "onSearchByScan");
        kotlin.jvm.internal.s.i(onOpenWishlist, "onOpenWishlist");
        kotlin.jvm.internal.s.i(onOpenPurchasedProducts, "onOpenPurchasedProducts");
        kotlin.jvm.internal.s.i(onProductSelected, "onProductSelected");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(997768073);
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
            i13 |= interfaceC3901qJ.G(plpViewModel) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onBack) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onSearchByScan) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenWishlist) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenPurchasedProducts) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onProductSelected) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(997768073, i13, -1, "nl.kruidvat.customer.app.ui.plp.PLPContainerScreen (ProductListFragment.kt:132)");
            }
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            final nl.kruidvat.customer.app.core.c cVar = (nl.kruidvat.customer.app.core.c) objE;
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI2 = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX2 = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI2);
            Object objE2 = interfaceC3901qJ.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = xj0.a.c(aVarI2, kotlin.jvm.internal.o0.c(kk0.b.class), null, null, 4, null);
                interfaceC3901qJ.w(objE2);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            kk0.b bVar = (kk0.b) objE2;
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI3 = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX3 = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI3);
            Object objE3 = interfaceC3901qJ.E();
            if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = xj0.a.c(aVarI3, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.utils.n.class), null, null, 4, null);
                interfaceC3901qJ.w(objE3);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            final boolean zE = kotlin.jvm.internal.s.e(t(v8.a.c(((nl.kruidvat.customer.utils.n) objE3).d(), null, null, null, interfaceC3901qJ, 0, 7)).getConnectionState(), "DISCONNECTED");
            Object objQ = interfaceC3901qJ.Q(d0.f.a());
            final MainTabActivity mainTabActivity = objQ instanceof MainTabActivity ? (MainTabActivity) objQ : null;
            boolean zG = interfaceC3901qJ.G(cVar) | interfaceC3901qJ.G(mainTabActivity);
            Object objE4 = interfaceC3901qJ.E();
            if (zG || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new z30.l() { // from class: id0.y
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q0.u(cVar, mainTabActivity, (String) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            final z30.l lVar = (z30.l) objE4;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(bVar.y(), null, null, null, interfaceC3901qJ, 0, 7);
            final MainTabActivity mainTabActivity2 = mainTabActivity;
            final o4.m mVar4 = mVar2;
            h4.f fVarE = h4.m.e(-1655851899, true, new z30.p() { // from class: id0.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q0.w(plpViewModel, cVar, mainTabActivity2, mVar2, zE, onBack, onProductSelected, onSearchByScan, onOpenPurchasedProducts, onOpenWishlist, lVar, interfaceC3928t5C, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            h4.f fVarE2 = h4.m.e(-473619164, true, new z30.p() { // from class: id0.i0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q0.N(plpViewModel, mVar4, zE, onBack, mainTabActivity2, onSearchByScan, onOpenPurchasedProducts, onOpenWishlist, cVar, lVar, interfaceC3928t5C, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54);
            interfaceC3901qJ = interfaceC3901qJ;
            C3169u9.i(fVarE, fVarE2, null, null, null, null, interfaceC3901qJ, 54, 60);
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
            interfaceC3878m4M.a(new z30.p() { // from class: id0.j0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return q0.Z(mVar3, plpViewModel, onBack, onSearchByScan, onOpenWishlist, onOpenPurchasedProducts, onProductSelected, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ConnectionUiState t(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, String url) {
        kotlin.jvm.internal.s.i(url, "url");
        nl.kruidvat.customer.app.core.c.y(cVar, mainTabActivity, url, null, false, 8, null);
        return l30.j0.f45804a;
    }

    private static final CMessagesState v(InterfaceC3928t5<CMessagesState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 w(final id0.e4 r50, final nl.kruidvat.customer.app.core.c r51, final nl.kruidvat.customer.app.ui.main.MainTabActivity r52, o4.m r53, boolean r54, z30.a r55, z30.p r56, z30.a r57, z30.a r58, z30.a r59, z30.l r60, kotlin.InterfaceC3928t5 r61, kotlin.InterfaceC3901q r62, int r63) {
        /*
            Method dump skipped, instruction units count: 1184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: id0.q0.w(id0.e4, nl.kruidvat.customer.app.core.c, nl.kruidvat.customer.app.ui.main.MainTabActivity, o4.m, boolean, z30.a, z30.p, z30.a, z30.a, z30.a, z30.l, z3.t5, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e4.ProductListUiState x(InterfaceC3928t5<e4.ProductListUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final e4.ProductListHeaderUiState y(InterfaceC3928t5<e4.ProductListHeaderUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final e4.ProductListActionsUiState z(InterfaceC3928t5<e4.ProductListActionsUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }
}
