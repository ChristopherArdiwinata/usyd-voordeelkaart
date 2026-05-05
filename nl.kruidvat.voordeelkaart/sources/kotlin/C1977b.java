package kotlin;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import d90.b;
import f70.o0;
import gb0.t1;
import h5.h0;
import h5.t0;
import he0.WishListUiState;
import i2.t2;
import ib0.CartSuperDealProduct;
import ib0.IncentiveMessageUiModel;
import ib0.KVCartUiModel;
import ib0.KVOfflineOrderEntryUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import ie0.ProductUiState;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2444s1;
import kotlin.C2188a0;
import kotlin.C2220l;
import kotlin.C2416l1;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2492f0;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C2517a3;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.fe;
import kotlin.l9;
import l30.j0;
import l30.v;
import n2.g2;
import n5.g;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.utils.ConnectionUiState;
import o4.m;
import q30.b;
import t2.a4;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.x3;
import t2.y;
import u5.i0;
import v2.r0;
import v2.z0;
import v4.r1;

/* JADX INFO: renamed from: fb0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÅ\u0003\u0010.\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u00152\u001e\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00112\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00112\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00112\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00130\u00112\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u00152\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0007¢\u0006\u0004\b.\u0010/¨\u00069²\u0006\f\u00101\u001a\u0002008\nX\u008a\u0084\u0002²\u0006\f\u00102\u001a\u00020\u00178\nX\u008a\u0084\u0002²\u0006\u0010\u00103\u001a\u0004\u0018\u00010\u00178\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\u0004\u0018\u00010\u00178\n@\nX\u008a\u008e\u0002²\u0006\f\u00106\u001a\u0002058\nX\u008a\u0084\u0002²\u0006\u000e\u00107\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0002058\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lfb0/g5;", "cartType", "Lfb0/y5;", "uiState", "", "Lie0/e0;", "previousPurchases", "Lhe0/c;", "wishListUiState", "", "showToolbar", "Lt2/h3;", "innerPadding", "Lv2/z0;", "lazyListState", "Lkotlin/Function1;", "Lib0/i;", "Ll30/j0;", "onDeleteOfflineEntry", "Lkotlin/Function2;", "Lib0/j;", "", "onDeleteOnlineEntry", "Lkotlin/Function3;", "onQuantitySelected", "Lkotlin/Function0;", "onRestoreEntry", "", "onShowQuantityDialog", "Lib0/h;", "onCheck", "onMarketplaceInfoClick", "onAddToWishlist", "onAddSuperDealProductToCart", "onMissingPromotionClick", "onGoToCheckout", "onOpenSearch", "onSearchByScan", "onFastlaneInfoClick", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onProductClick", "onShowProductRemoveModal", "onSearch", "onRefresh", "b", "(Lo4/m;Lfb0/g5;Lfb0/y5;Ljava/util/List;Lhe0/c;ZLt2/h3;Lv2/z0;Lz30/l;Lz30/p;Lz30/q;Lz30/a;Lz30/l;Lz30/p;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz3/q;IIII)V", "Lnl/kruidvat/customer/utils/m;", "connectionState", "firstItemScroll", "shippingBannerHeight", "offlineBannerHeight", "Ll6/i;", "offlineBannerAnimator", "isTalkbackEnabled", "freeShippingAnimator", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1977b {

    /* JADX INFO: renamed from: fb0.b$a */
    /* JADX INFO: compiled from: CartComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartComposableKt$CartComposable$1$1", f = "CartComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28395b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(EnumC2024g5 enumC2024g5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28395b = enumC2024g5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28395b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f28394a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f28395b == EnumC2024g5.ONLINE) {
                d80.a.f23479a.e(new b.CartPage(null, null, null, null, 15, null));
            } else {
                d80.a.f23479a.e(new b.OfflineShoppingList(null, null, null, null, 15, null));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0405b implements z30.l<l6.s, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f28396a;

        C0405b(InterfaceC3848i2<Integer> interfaceC3848i2) {
            this.f28396a = interfaceC3848i2;
        }

        public final void a(long j11) {
            int i11;
            if (C1977b.h(this.f28396a) != null || (i11 = (int) (j11 & 4294967295L)) <= 0) {
                return;
            }
            C1977b.i(this.f28396a, Integer.valueOf(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(l6.s sVar) {
            a(sVar.getPackedValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$c */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f28397a;

        c(C2491f c2491f) {
            this.f28397a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f28397a.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$d */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f28398a = new d();

        d() {
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11 / 2);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.b$e */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f28399a = new e();

        e() {
        }

        public final Integer a(int i11) {
            return Integer.valueOf(i11 * 4);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.b$f */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.q<InterfaceC2223m, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28400a;

        /* JADX INFO: renamed from: fb0.b$f$a */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.a<j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.a<j0> f28401a;

            a(z30.a<j0> aVar) {
                this.f28401a = aVar;
            }

            public final void a() {
                this.f28401a.invoke();
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ j0 invoke() {
                a();
                return j0.f45804a;
            }
        }

        f(z30.a<j0> aVar) {
            this.f28400a = aVar;
        }

        public final void a(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
            kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3804c0.m()) {
                C3804c0.q(341964306, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartComposable.<anonymous>.<anonymous>.<anonymous> (CartComposable.kt:359)");
            }
            float f11 = 16;
            o4.m mVarR = e3.r(o4.m.INSTANCE, l6.i.j(f11), 0.0f, l6.i.j(f11), l6.i.j(f11), 2, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.entry_item_deleted, interfaceC3901q, 6);
            boolean zX = interfaceC3901q.X(this.f28400a);
            z30.a<j0> aVar = this.f28400a;
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(aVar);
                interfaceC3901q.w(objE);
            }
            t1.d(mVarR, strB, (z30.a) objE, interfaceC3901q, 6, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC2223m interfaceC2223m, InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC2223m, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$h */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CartUiState f28404a;

        h(CartUiState cartUiState) {
            this.f28404a = cartUiState;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            constrainAs.o(companion.a());
            constrainAs.q(this.f28404a.getIsLoading() ? C2492f0.INSTANCE.c() : C2492f0.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$i */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h3 f28405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f28406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f28407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<l6.i> f28408d;

        i(h3 h3Var, boolean z11, InterfaceC3848i2<Integer> interfaceC3848i2, InterfaceC3928t5<l6.i> interfaceC3928t5) {
            this.f28405a = h3Var;
            this.f28406b = z11;
            this.f28407c = interfaceC3848i2;
            this.f28408d = interfaceC3928t5;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), this.f28405a.getTop(), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.q(this.f28406b ? C2492f0.INSTANCE.c() : C2492f0.INSTANCE.a());
            if (C1977b.h(this.f28407c) != null) {
                constrainAs.o(InterfaceC2506t.INSTANCE.g(C1977b.j(this.f28408d)));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$j */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class j implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f28410b;

        j(boolean z11, C2491f c2491f) {
            this.f28409a = z11;
            this.f28410b = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f28409a ? this.f28410b.getBottom() : constrainAs.getParent().getTop(), l6.i.j(8), 0.0f, 4, null);
            float f11 = 16;
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), l6.i.j(f11), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), l6.i.j(f11), 0.0f, 4, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$l */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.l<l6.s, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f28412a;

        l(InterfaceC3848i2<Integer> interfaceC3848i2) {
            this.f28412a = interfaceC3848i2;
        }

        public final void a(long j11) {
            int i11;
            if (C1977b.f(this.f28412a) != null || (i11 = (int) (j11 & 4294967295L)) <= 0) {
                return;
            }
            C1977b.g(this.f28412a, Integer.valueOf(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(l6.s sVar) {
            a(sVar.getPackedValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$m */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f28413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<l6.i> f28414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Integer> f28415c;

        m(C2491f c2491f, InterfaceC3928t5<l6.i> interfaceC3928t5, InterfaceC3848i2<Integer> interfaceC3848i2) {
            this.f28413a = c2491f;
            this.f28414b = interfaceC3928t5;
            this.f28415c = interfaceC3848i2;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            float f11 = 0;
            InterfaceC2509w.b(constrainAs.getTop(), this.f28413a.getBottom(), l6.i.i(C1977b.e(this.f28414b), l6.i.j(f11)) > 0 ? l6.i.j(16) : l6.i.j(f11), 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.r(companion.a());
            if (C1977b.f(this.f28415c) != null) {
                constrainAs.o(companion.g(C1977b.e(this.f28414b)));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$n */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ z30.l<Product, j0> A;
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, j0> B;
        final /* synthetic */ z30.l<String, j0> C;
        final /* synthetic */ C2491f D;
        final /* synthetic */ C2491f E;
        final /* synthetic */ List<ProductUiState> F;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CartUiState f28416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2498l f28417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2491f f28418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2491f f28419d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2491f f28420e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z0 f28421f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ WishListUiState f28422g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28423h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f28424i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOfflineOrderEntryUiModel, j0> f28425j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, j0> f28426k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.q<KVOnlineOrderEntryUiModel, Integer, Integer, j0> f28427l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z30.l<String, j0> f28428m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ z30.p<Boolean, ib0.h, j0> f28429n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, j0> f28430o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z30.l<KVOnlineOrderEntryUiModel, j0> f28431p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.p<String, String, j0> f28432q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.l<String, j0> f28433r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28434x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f28435y;

        /* JADX INFO: renamed from: fb0.b$n$a */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<C2489e, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2491f f28436a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2491f f28437b;

            a(C2491f c2491f, C2491f c2491f2) {
                this.f28436a = c2491f;
                this.f28437b = c2491f2;
            }

            public final void a(C2489e constrainAs) {
                kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
                InterfaceC2509w.b(constrainAs.getTop(), this.f28436a.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC2509w.b(constrainAs.getBottom(), this.f28437b.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
                constrainAs.r(companion.a());
                constrainAs.o(companion.a());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
                a(c2489e);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: fb0.b$n$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0406b implements z30.l<KVOfflineOrderEntryUiModel, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.l<KVOfflineOrderEntryUiModel, j0> f28438a;

            /* JADX WARN: Multi-variable type inference failed */
            C0406b(z30.l<? super KVOfflineOrderEntryUiModel, j0> lVar) {
                this.f28438a = lVar;
            }

            public final void a(KVOfflineOrderEntryUiModel it) {
                kotlin.jvm.internal.s.i(it, "it");
                this.f28438a.invoke(it);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(KVOfflineOrderEntryUiModel kVOfflineOrderEntryUiModel) {
                a(kVOfflineOrderEntryUiModel);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: fb0.b$n$c */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class c implements z30.p<KVOnlineOrderEntryUiModel, Integer, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z30.p<KVOnlineOrderEntryUiModel, Integer, j0> f28439a;

            /* JADX WARN: Multi-variable type inference failed */
            c(z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, j0> pVar) {
                this.f28439a = pVar;
            }

            public final void a(KVOnlineOrderEntryUiModel entry, int i11) {
                kotlin.jvm.internal.s.i(entry, "entry");
                this.f28439a.invoke(entry, Integer.valueOf(i11));
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ j0 invoke(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, Integer num) {
                a(kVOnlineOrderEntryUiModel, num.intValue());
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: fb0.b$n$d */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class d implements z30.l<C2489e, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2491f f28440a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2491f f28441b;

            d(C2491f c2491f, C2491f c2491f2) {
                this.f28440a = c2491f;
                this.f28441b = c2491f2;
            }

            public final void a(C2489e constrainAs) {
                kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
                InterfaceC2509w.b(constrainAs.getTop(), this.f28440a.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC2509w.b(constrainAs.getBottom(), this.f28441b.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
                constrainAs.r(companion.a());
                constrainAs.o(companion.c());
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
                a(c2489e);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: fb0.b$n$e */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class e implements z30.l<r0, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ EnumC2024g5 f28442a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CartUiState f28443b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<ProductUiState> f28444c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f28445d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ z30.p<String, String, j0> f28446e;

            /* JADX INFO: renamed from: fb0.b$n$e$a */
            /* JADX INFO: compiled from: CartComposable.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a implements z30.q<v2.f, InterfaceC3901q, Integer, j0> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ EnumC2024g5 f28447a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ CartUiState f28448b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ List<ProductUiState> f28449c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ boolean f28450d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ z30.p<String, String, j0> f28451e;

                /* JADX INFO: renamed from: fb0.b$n$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CartComposable.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0407a implements z30.a<j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.p<String, String, j0> f28452a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ CartUiState f28453b;

                    /* JADX WARN: Multi-variable type inference failed */
                    C0407a(z30.p<? super String, ? super String, j0> pVar, CartUiState cartUiState) {
                        this.f28452a = pVar;
                        this.f28453b = cartUiState;
                    }

                    public final void a() {
                        z30.p<String, String, j0> pVar = this.f28452a;
                        String product = this.f28453b.getSuperDealProduct().getComponent().getProduct();
                        if (product == null) {
                            product = "";
                        }
                        String quantity = this.f28453b.getSuperDealProduct().getComponent().getQuantity();
                        pVar.invoke(product, quantity != null ? quantity : "");
                    }

                    @Override // z30.a
                    public /* bridge */ /* synthetic */ j0 invoke() {
                        a();
                        return j0.f45804a;
                    }
                }

                /* JADX INFO: renamed from: fb0.b$n$e$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CartComposable.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0408b implements z30.l<String, j0> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ z30.p<String, String, j0> f28454a;

                    /* JADX WARN: Multi-variable type inference failed */
                    C0408b(z30.p<? super String, ? super String, j0> pVar) {
                        this.f28454a = pVar;
                    }

                    public final void a(String it) {
                        kotlin.jvm.internal.s.i(it, "it");
                        this.f28454a.invoke(it, "1");
                    }

                    @Override // z30.l
                    public /* bridge */ /* synthetic */ j0 invoke(String str) {
                        a(str);
                        return j0.f45804a;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                a(EnumC2024g5 enumC2024g5, CartUiState cartUiState, List<ProductUiState> list, boolean z11, z30.p<? super String, ? super String, j0> pVar) {
                    this.f28447a = enumC2024g5;
                    this.f28448b = cartUiState;
                    this.f28449c = list;
                    this.f28450d = z11;
                    this.f28451e = pVar;
                }

                public final void a(v2.f item, InterfaceC3901q interfaceC3901q, int i11) {
                    int i12;
                    z30.p<String, String, j0> pVar;
                    InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
                    kotlin.jvm.internal.s.i(item, "$this$item");
                    if (!interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
                        interfaceC3901q2.N();
                        return;
                    }
                    if (C3804c0.m()) {
                        C3804c0.q(638159313, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CartComposable.kt:274)");
                    }
                    m.Companion companion = o4.m.INSTANCE;
                    o4.m mVarH = x3.h(companion, 0.0f, 1, null);
                    EnumC2024g5 enumC2024g5 = this.f28447a;
                    CartUiState cartUiState = this.f28448b;
                    List<ProductUiState> list = this.f28449c;
                    boolean z11 = this.f28450d;
                    z30.p<String, String, j0> pVar2 = this.f28451e;
                    InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q2, 0);
                    int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                    o4.m mVarE = o4.k.e(interfaceC3901q2, mVarH);
                    g.Companion companion2 = n5.g.INSTANCE;
                    z30.a<n5.g> aVarB = companion2.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
                    C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                    C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                    C3970z5.g(interfaceC3901qC, companion2.a());
                    C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                    t2.j0 j0Var = t2.j0.f70646a;
                    e7.b(e3.r(companion, 0.0f, l6.i.j(60), 0.0f, 0.0f, 13, null), enumC2024g5, interfaceC3901q2, 6, 0);
                    CartSuperDealProduct superDealProduct = cartUiState.getSuperDealProduct();
                    Product product = superDealProduct != null ? superDealProduct.getProduct() : null;
                    if (product == null) {
                        interfaceC3901q2.Y(1281332538);
                        interfaceC3901q2.R();
                        i12 = 6;
                        pVar = pVar2;
                    } else {
                        interfaceC3901q2.Y(1281332539);
                        if (z11) {
                            i12 = 6;
                            pVar = pVar2;
                            interfaceC3901q2.Y(1804287921);
                        } else {
                            interfaceC3901q2.Y(1817066369);
                            float f11 = 16;
                            o4.m mVarH2 = x3.h(e3.r(companion, l6.i.j(f11), l6.i.j(64), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
                            boolean zX = interfaceC3901q2.X(pVar2) | interfaceC3901q2.G(cartUiState);
                            Object objE = interfaceC3901q2.E();
                            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                                objE = new C0407a(pVar2, cartUiState);
                                interfaceC3901q2.w(objE);
                            }
                            z30.a aVar = (z30.a) objE;
                            pVar = pVar2;
                            i12 = 6;
                            p8.d(mVarH2, product, aVar, interfaceC3901q2, 0, 0);
                        }
                        interfaceC3901q2.R();
                        interfaceC3901q2.R();
                    }
                    Object objE2 = interfaceC3901q2.E();
                    InterfaceC3901q.Companion companion3 = InterfaceC3901q.INSTANCE;
                    if (objE2 == companion3.a()) {
                        Boolean bool = (Boolean) KVApp.INSTANCE.get().E(aa0.a.IsCartBuyAgainEnabled);
                        objE2 = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                        interfaceC3901q2.w(objE2);
                    }
                    boolean zBooleanValue = ((Boolean) objE2).booleanValue();
                    if (list == null) {
                        interfaceC3901q2.Y(1282552760);
                    } else {
                        interfaceC3901q2.Y(1282552761);
                        if (zBooleanValue) {
                            z30.p<String, String, j0> pVar3 = pVar;
                            int i13 = i12;
                            o4.m mVarR = e3.r(companion, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null);
                            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_previous_purchases_title, interfaceC3901q2, i13);
                            boolean zX2 = interfaceC3901q2.X(pVar3);
                            Object objE3 = interfaceC3901q2.E();
                            if (zX2 || objE3 == companion3.a()) {
                                objE3 = new C0408b(pVar3);
                                interfaceC3901q2.w(objE3);
                            }
                            i12 = i13;
                            C2055k4.i(mVarR, list, strB, (z30.l) objE3, interfaceC3901q2, 6, 0);
                            interfaceC3901q2 = interfaceC3901q2;
                        }
                    }
                    interfaceC3901q2.R();
                    a4.a(x3.i(companion, l6.i.j(16)), interfaceC3901q2, i12);
                    interfaceC3901q2.y();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                }

                @Override // z30.q
                public /* bridge */ /* synthetic */ j0 invoke(v2.f fVar, InterfaceC3901q interfaceC3901q, Integer num) {
                    a(fVar, interfaceC3901q, num.intValue());
                    return j0.f45804a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            e(EnumC2024g5 enumC2024g5, CartUiState cartUiState, List<ProductUiState> list, boolean z11, z30.p<? super String, ? super String, j0> pVar) {
                this.f28442a = enumC2024g5;
                this.f28443b = cartUiState;
                this.f28444c = list;
                this.f28445d = z11;
                this.f28446e = pVar;
            }

            public final void a(r0 LazyColumn) {
                kotlin.jvm.internal.s.i(LazyColumn, "$this$LazyColumn");
                r0.g(LazyColumn, null, null, h4.m.c(638159313, true, new a(this.f28442a, this.f28443b, this.f28444c, this.f28445d, this.f28446e)), 3, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(r0 r0Var) {
                a(r0Var);
                return j0.f45804a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        n(CartUiState cartUiState, C2498l c2498l, C2491f c2491f, C2491f c2491f2, C2491f c2491f3, z0 z0Var, WishListUiState wishListUiState, EnumC2024g5 enumC2024g5, boolean z11, z30.l<? super KVOfflineOrderEntryUiModel, j0> lVar, z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, j0> pVar, z30.q<? super KVOnlineOrderEntryUiModel, ? super Integer, ? super Integer, j0> qVar, z30.l<? super String, j0> lVar2, z30.p<? super Boolean, ? super ib0.h, j0> pVar2, z30.l<? super KVOnlineOrderEntryUiModel, j0> lVar3, z30.l<? super KVOnlineOrderEntryUiModel, j0> lVar4, z30.p<? super String, ? super String, j0> pVar3, z30.l<? super String, j0> lVar5, z30.a<j0> aVar, z30.a<j0> aVar2, z30.l<? super Product, j0> lVar6, z30.p<? super KVOnlineOrderEntryUiModel, ? super Integer, j0> pVar4, z30.l<? super String, j0> lVar7, C2491f c2491f4, C2491f c2491f5, List<ProductUiState> list) {
            this.f28416a = cartUiState;
            this.f28417b = c2498l;
            this.f28418c = c2491f;
            this.f28419d = c2491f2;
            this.f28420e = c2491f3;
            this.f28421f = z0Var;
            this.f28422g = wishListUiState;
            this.f28423h = enumC2024g5;
            this.f28424i = z11;
            this.f28425j = lVar;
            this.f28426k = pVar;
            this.f28427l = qVar;
            this.f28428m = lVar2;
            this.f28429n = pVar2;
            this.f28430o = lVar3;
            this.f28431p = lVar4;
            this.f28432q = pVar3;
            this.f28433r = lVar5;
            this.f28434x = aVar;
            this.f28435y = aVar2;
            this.A = lVar6;
            this.B = pVar4;
            this.C = lVar7;
            this.D = c2491f4;
            this.E = c2491f5;
            this.F = list;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1083247914, i11, -1, "nl.kruidvat.customer.app.ui.cart.CartComposable.<anonymous>.<anonymous>.<anonymous> (CartComposable.kt:225)");
            }
            KVCartUiModel cartState = this.f28416a.getCartState();
            if (cartState == null || cartState.B()) {
                interfaceC3901q.Y(-1343628985);
                C2498l c2498l = this.f28417b;
                m.Companion companion = o4.m.INSTANCE;
                C2491f c2491f = this.D;
                boolean zX = interfaceC3901q.X(this.E) | interfaceC3901q.X(this.f28420e);
                C2491f c2491f2 = this.E;
                C2491f c2491f3 = this.f28420e;
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new d(c2491f2, c2491f3);
                    interfaceC3901q.w(objE);
                }
                o4.m mVarE = c2498l.e(companion, c2491f, (z30.l) objE);
                boolean zD = interfaceC3901q.d(this.f28423h.ordinal()) | interfaceC3901q.G(this.f28416a) | interfaceC3901q.b(this.f28424i) | interfaceC3901q.X(this.f28432q) | interfaceC3901q.G(this.F);
                EnumC2024g5 enumC2024g5 = this.f28423h;
                CartUiState cartUiState = this.f28416a;
                List<ProductUiState> list = this.F;
                boolean z11 = this.f28424i;
                z30.p<String, String, j0> pVar = this.f28432q;
                Object objE2 = interfaceC3901q.E();
                if (zD || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new e(enumC2024g5, cartUiState, list, z11, pVar);
                    interfaceC3901q.w(objE2);
                }
                v2.e.d(mVarE, null, null, false, null, null, null, false, null, (z30.l) objE2, interfaceC3901q, 0, 510);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1345515738);
                C2498l c2498l2 = this.f28417b;
                m.Companion companion2 = o4.m.INSTANCE;
                C2491f c2491f4 = this.f28418c;
                boolean zX2 = interfaceC3901q.X(this.f28419d) | interfaceC3901q.X(this.f28420e);
                C2491f c2491f5 = this.f28419d;
                C2491f c2491f6 = this.f28420e;
                Object objE3 = interfaceC3901q.E();
                if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new a(c2491f5, c2491f6);
                    interfaceC3901q.w(objE3);
                }
                o4.m mVarE2 = c2498l2.e(companion2, c2491f4, (z30.l) objE3);
                z0 z0Var = this.f28421f;
                CartUiState cartUiState2 = this.f28416a;
                WishListUiState wishListUiState = this.f28422g;
                EnumC2024g5 enumC2024g52 = this.f28423h;
                boolean z12 = this.f28424i;
                boolean zX3 = interfaceC3901q.X(this.f28425j);
                z30.l<KVOfflineOrderEntryUiModel, j0> lVar = this.f28425j;
                Object objE4 = interfaceC3901q.E();
                if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new C0406b(lVar);
                    interfaceC3901q.w(objE4);
                }
                z30.l lVar2 = (z30.l) objE4;
                boolean zX4 = interfaceC3901q.X(this.f28426k);
                z30.p<KVOnlineOrderEntryUiModel, Integer, j0> pVar2 = this.f28426k;
                Object objE5 = interfaceC3901q.E();
                if (zX4 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new c(pVar2);
                    interfaceC3901q.w(objE5);
                }
                C1990c3.o(mVarE2, false, z0Var, cartUiState2, null, wishListUiState, enumC2024g52, false, z12, lVar2, (z30.p) objE5, this.f28427l, this.f28428m, this.f28429n, this.f28430o, this.f28431p, this.f28432q, this.f28433r, this.f28434x, this.f28435y, this.A, null, this.B, this.C, interfaceC3901q, 0, 0, 0, 2097298);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$o */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class o implements z30.l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f28455a;

        o(boolean z11) {
            this.f28455a = z11;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
            constrainAs.q(this.f28455a ? C2492f0.INSTANCE.a() : C2492f0.INSTANCE.c());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$p */
    /* JADX INFO: compiled from: CartComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.cart.CartComposableKt$CartComposable$2$1$9$1", f = "CartComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CartUiState f28457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f28458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f28459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f28460e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(CartUiState cartUiState, Context context, String str, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f28457b = cartUiState;
            this.f28458c = context;
            this.f28459d = str;
            this.f28460e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new p(this.f28457b, this.f28458c, this.f28459d, this.f28460e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((p) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f28456a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f28457b.getShowRestorePopup() && C1977b.k(this.f28460e)) {
                nl.kruidvat.customer.utils.o.a(this.f28458c, this.f28459d);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$q */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class q implements z30.a<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z0 f28461a;

        q(z0 z0Var) {
            this.f28461a = z0Var;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f28461a.y());
        }
    }

    /* JADX INFO: renamed from: fb0.b$r */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class r implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f28462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f28463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f28464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f28465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f28466e;

        /* JADX INFO: renamed from: fb0.b$r$a */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f28467b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f28468c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f28469d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f28467b = c2512z;
                this.f28468c = list;
                this.f28469d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f28467b.h(aVar, this.f28468c, this.f28469d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public r(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f28462a = interfaceC3848i2;
            this.f28463b = c2512z;
            this.f28464c = c2502p;
            this.f28465d = i11;
            this.f28466e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f28462a.getValue();
            long jI = this.f28463b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f28464c, list, linkedHashMap, this.f28465d);
            this.f28466e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f28463b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: renamed from: fb0.b$s */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class s extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f28470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f28471c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f28470b = interfaceC3848i2;
            this.f28471c = c2502p;
        }

        public final void a() {
            this.f28470b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f28471c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$t */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class t extends kotlin.jvm.internal.u implements z30.l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f28472b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C2512z c2512z) {
            super(1);
            this.f28472b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f28472b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.b$u */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class u extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {
        final /* synthetic */ z30.p A;
        final /* synthetic */ z30.l B;
        final /* synthetic */ z30.l C;
        final /* synthetic */ z30.p D;
        final /* synthetic */ z30.l E;
        final /* synthetic */ z30.a F;
        final /* synthetic */ z30.l H;
        final /* synthetic */ z30.p L;
        final /* synthetic */ z30.l M;
        final /* synthetic */ List N;
        final /* synthetic */ z30.a Q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f28473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f28474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f28475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f28476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ h3 f28477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.a f28478g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a f28479h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.a f28480i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ CartUiState f28481j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f28482k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ z30.a f28483l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Context f28484m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f28485n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z0 f28486o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ WishListUiState f28487p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l f28488q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z30.p f28489r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ z30.q f28490x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ z30.l f28491y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, h3 h3Var, z30.a aVar2, z30.a aVar3, z30.a aVar4, CartUiState cartUiState, EnumC2024g5 enumC2024g5, z30.a aVar5, Context context, String str, z0 z0Var, WishListUiState wishListUiState, z30.l lVar, z30.p pVar, z30.q qVar, z30.l lVar2, z30.p pVar2, z30.l lVar3, z30.l lVar4, z30.p pVar3, z30.l lVar5, z30.a aVar6, z30.l lVar6, z30.p pVar4, z30.l lVar7, List list, z30.a aVar7) {
            super(2);
            this.f28473b = interfaceC3848i2;
            this.f28474c = c2498l;
            this.f28475d = aVar;
            this.f28476e = z11;
            this.f28477f = h3Var;
            this.f28478g = aVar2;
            this.f28479h = aVar3;
            this.f28480i = aVar4;
            this.f28481j = cartUiState;
            this.f28482k = enumC2024g5;
            this.f28483l = aVar5;
            this.f28484m = context;
            this.f28485n = str;
            this.f28486o = z0Var;
            this.f28487p = wishListUiState;
            this.f28488q = lVar;
            this.f28489r = pVar;
            this.f28490x = qVar;
            this.f28491y = lVar2;
            this.A = pVar2;
            this.B = lVar3;
            this.C = lVar4;
            this.D = pVar3;
            this.E = lVar5;
            this.F = aVar6;
            this.H = lVar6;
            this.L = pVar4;
            this.M = lVar7;
            this.N = list;
            this.Q = aVar7;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            float fJ;
            InterfaceC3848i2 interfaceC3848i2;
            z30.a aVar;
            int i12;
            float fJ2;
            InterfaceC3848i2 interfaceC3848i22;
            List<IncentiveMessageUiModel> listI;
            EnumC2024g5 enumC2024g5;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            InterfaceC3848i2 interfaceC3848i23 = this.f28473b;
            j0 j0Var = j0.f45804a;
            interfaceC3848i23.setValue(j0Var);
            int helpersHashCode = this.f28474c.getHelpersHashCode();
            this.f28474c.d();
            C2498l c2498l = this.f28474c;
            interfaceC3901q.Y(-892692628);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            C2491f c2491fD = bVarG.d();
            C2491f c2491fE = bVarG.e();
            C2491f c2491fF = bVarG.f();
            C2491f c2491fG = bVarG.g();
            C2491f c2491fH = bVarG.h();
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3837g5.e(new q(this.f28486o));
                interfaceC3901q.w(objE);
            }
            InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e(null, null, 2, null);
                interfaceC3901q.w(objE2);
            }
            InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(null, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i25 = (InterfaceC3848i2) objE3;
            if (C1977b.d(interfaceC3928t5) > 0 || !this.f28476e) {
                interfaceC3901q.Y(-582978868);
                interfaceC3901q.R();
                fJ = l6.i.j(0);
            } else {
                interfaceC3901q.Y(-582977742);
                Integer numH = C1977b.h(interfaceC3848i25);
                fJ = ee0.o.a(numH != null ? numH.intValue() : 0, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            InterfaceC3928t5<l6.i> interfaceC3928t5D = i2.e.d(fJ, null, "banner animator", null, interfaceC3901q, 384, 10);
            InterfaceC3848i2<Boolean> interfaceC3848i2D = k00.d.d(null, interfaceC3901q, 0, 1);
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                interfaceC3848i2 = interfaceC3848i25;
                objE4 = new C0405b(interfaceC3848i2);
                interfaceC3901q.w(objE4);
            } else {
                interfaceC3848i2 = interfaceC3848i25;
            }
            o4.m mVarA = C2416l1.a(companion2, (z30.l) objE4);
            boolean zB = interfaceC3901q.b(this.f28476e) | interfaceC3901q.X(this.f28477f) | interfaceC3901q.X(interfaceC3928t5D);
            Object objE5 = interfaceC3901q.E();
            if (zB || objE5 == companion.a()) {
                objE5 = new i(this.f28477f, this.f28476e, interfaceC3848i2, interfaceC3928t5D);
                interfaceC3901q.w(objE5);
            }
            l9.e(c2498l.e(mVarA, c2491fA, (z30.l) objE5), this.f28478g, interfaceC3901q, 0, 0);
            boolean zB2 = interfaceC3901q.b(this.f28476e) | interfaceC3901q.X(c2491fA);
            Object objE6 = interfaceC3901q.E();
            if (zB2 || objE6 == companion.a()) {
                objE6 = new j(this.f28476e, c2491fA);
                interfaceC3901q.w(objE6);
            }
            o4.m mVarH = x3.h(c2498l.e(companion2, c2491fD, (z30.l) objE6), 0.0f, 1, null);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_products, interfaceC3901q, 6);
            if (this.f28476e) {
                interfaceC3901q.Y(-890750634);
                Object objE7 = interfaceC3901q.E();
                if (objE7 == companion.a()) {
                    objE7 = k.f28411a;
                    interfaceC3901q.w(objE7);
                }
                aVar = (z30.a) objE7;
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-582923880);
                interfaceC3901q.R();
                aVar = this.f28479h;
            }
            fe.p(mVarH, null, false, false, false, 0L, strB, false, this.f28480i, aVar, null, null, null, interfaceC3901q, 384, 0, 7354);
            if (C1977b.d(interfaceC3928t5) > 0 || (listI = this.f28481j.i()) == null || listI.isEmpty() || (enumC2024g5 = this.f28482k) == EnumC2024g5.OFFLINE || enumC2024g5 == EnumC2024g5.OFFLINE_MIXED) {
                i12 = 0;
                interfaceC3901q.Y(-582910964);
                interfaceC3901q.R();
                fJ2 = l6.i.j(0);
            } else {
                interfaceC3901q.Y(-582909806);
                Integer numF = C1977b.f(interfaceC3848i24);
                i12 = 0;
                fJ2 = ee0.o.a(numF != null ? numF.intValue() : 0, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            InterfaceC3928t5<l6.i> interfaceC3928t5D2 = i2.e.d(fJ2, null, "banner animator", null, interfaceC3901q, 384, 10);
            Object objE8 = interfaceC3901q.E();
            if (objE8 == companion.a()) {
                interfaceC3848i22 = interfaceC3848i24;
                objE8 = new l(interfaceC3848i22);
                interfaceC3901q.w(objE8);
            } else {
                interfaceC3848i22 = interfaceC3848i24;
            }
            o4.m mVarA2 = C2416l1.a(companion2, (z30.l) objE8);
            boolean zX = interfaceC3901q.X(c2491fD) | interfaceC3901q.X(interfaceC3928t5D2);
            Object objE9 = interfaceC3901q.E();
            if (zX || objE9 == companion.a()) {
                objE9 = new m(c2491fD, interfaceC3928t5D2, interfaceC3848i22);
                interfaceC3901q.w(objE9);
            }
            o4.m mVarH2 = x3.h(c2498l.e(mVarA2, c2491fH, (z30.l) objE9), 0.0f, 1, null);
            List<IncentiveMessageUiModel> listI2 = this.f28481j.i();
            if (listI2 == null) {
                listI2 = kotlin.collections.u.n();
            }
            C2011f0.d(mVarH2, listI2, interfaceC3901q, i12, i12);
            C3881n0.c(g2.c().d(null), h4.m.e(1083247914, true, new n(this.f28481j, c2498l, c2491fB, c2491fH, c2491fC, this.f28486o, this.f28487p, this.f28482k, this.f28476e, this.f28488q, this.f28489r, this.f28490x, this.f28491y, this.A, this.B, this.C, this.D, this.E, this.f28483l, this.F, this.H, this.L, this.M, c2491fE, c2491fD, this.N), interfaceC3901q, 54), interfaceC3901q, C3877m3.f91614i | 48);
            o4.m mVarD = n2.j.d(companion2, ce0.a.c(), null, 2, null);
            boolean zB3 = interfaceC3901q.b(this.f28476e);
            Object objE10 = interfaceC3901q.E();
            if (zB3 || objE10 == companion.a()) {
                objE10 = new o(this.f28476e);
                interfaceC3901q.w(objE10);
            }
            o4.m mVarE = c2498l.e(mVarD, c2491fC, (z30.l) objE10);
            KVCartUiModel cartState = this.f28481j.getCartState();
            String totalDiscountsValue = cartState != null ? cartState.getTotalDiscountsValue() : null;
            if (totalDiscountsValue == null) {
                totalDiscountsValue = "";
            }
            KVCartUiModel cartState2 = this.f28481j.getCartState();
            String subTotalFormattedValue = cartState2 != null ? cartState2.getSubTotalFormattedValue() : null;
            String str = subTotalFormattedValue != null ? subTotalFormattedValue : "";
            KVCartUiModel cartState3 = this.f28481j.getCartState();
            boolean z11 = (cartState3 == null || cartState3.getIsCheckoutBlocked()) ? false : true;
            KVCartUiModel cartState4 = this.f28481j.getCartState();
            nb0.f.f(mVarE, this.f28482k, totalDiscountsValue, str, cartState4 != null ? cartState4.getCheckoutBlockedText() : null, z11, false, this.f28483l, interfaceC3901q, 0, 64);
            Boolean boolValueOf = Boolean.valueOf(this.f28481j.getShowRestorePopup());
            boolean zG = interfaceC3901q.G(this.f28481j) | interfaceC3901q.X(interfaceC3848i2D) | interfaceC3901q.G(this.f28484m) | interfaceC3901q.X(this.f28485n);
            Object objE11 = interfaceC3901q.E();
            if (zG || objE11 == companion.a()) {
                objE11 = new p(this.f28481j, this.f28484m, this.f28485n, interfaceC3848i2D, null);
                interfaceC3901q.w(objE11);
            }
            C3833g1.f(boolValueOf, (z30.p) objE11, interfaceC3901q, 0);
            boolean zX2 = interfaceC3901q.X(c2491fC);
            Object objE12 = interfaceC3901q.E();
            if (zX2 || objE12 == companion.a()) {
                objE12 = new c(c2491fC);
                interfaceC3901q.w(objE12);
            }
            o4.m mVarE2 = c2498l.e(companion2, c2491fG, (z30.l) objE12);
            t2 t2VarL = i2.l.l(300, 0, null, 6, null);
            Object objE13 = interfaceC3901q.E();
            if (objE13 == companion.a()) {
                objE13 = d.f28398a;
                interfaceC3901q.w(objE13);
            }
            AbstractC2194c0 abstractC2194c0E = C2188a0.E(t2VarL, (z30.l) objE13);
            t2 t2VarL2 = i2.l.l(600, 0, null, 6, null);
            Object objE14 = interfaceC3901q.E();
            if (objE14 == companion.a()) {
                objE14 = e.f28399a;
                interfaceC3901q.w(objE14);
            }
            C2220l.f(this.f28481j.getShowRestorePopup(), mVarE2, abstractC2194c0E, C2188a0.J(t2VarL2, (z30.l) objE14), null, h4.m.e(341964306, true, new f(this.Q), interfaceC3901q, 54), interfaceC3901q, 196608, 16);
            Object objE15 = interfaceC3901q.E();
            if (objE15 == companion.a()) {
                objE15 = g.f28402a;
                interfaceC3901q.w(objE15);
            }
            o4.m mVarC = t0.c(companion2, j0Var, (PointerInputEventHandler) objE15);
            boolean zG2 = interfaceC3901q.G(this.f28481j);
            Object objE16 = interfaceC3901q.E();
            if (zG2 || objE16 == companion.a()) {
                objE16 = new h(this.f28481j);
                interfaceC3901q.w(objE16);
            }
            o4.m mVarD2 = n2.j.d(c2498l.e(mVarC, c2491fF, (z30.l) objE16), r1.n(ce0.a.c(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q, mVarD2);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE3, companion3.e());
            y yVar = y.f70889a;
            C3042h7.b(null, 0L, 0.0f, 0.0f, interfaceC3901q, 0, 15);
            interfaceC3901q.y();
            interfaceC3901q.R();
            if (this.f28474c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f28475d, interfaceC3901q, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(o4.m r41, final kotlin.EnumC2024g5 r42, final kotlin.CartUiState r43, java.util.List<ie0.ProductUiState> r44, final he0.WishListUiState r45, boolean r46, final t2.h3 r47, final v2.z0 r48, final z30.l<? super ib0.KVOfflineOrderEntryUiModel, l30.j0> r49, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r50, final z30.q<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, ? super java.lang.Integer, l30.j0> r51, final z30.a<l30.j0> r52, final z30.l<? super java.lang.String, l30.j0> r53, final z30.p<? super java.lang.Boolean, ? super ib0.h, l30.j0> r54, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r55, final z30.l<? super ib0.KVOnlineOrderEntryUiModel, l30.j0> r56, final z30.p<? super java.lang.String, ? super java.lang.String, l30.j0> r57, final z30.l<? super java.lang.String, l30.j0> r58, final z30.a<l30.j0> r59, final z30.a<l30.j0> r60, final z30.a<l30.j0> r61, final z30.a<l30.j0> r62, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r63, final z30.p<? super ib0.KVOnlineOrderEntryUiModel, ? super java.lang.Integer, l30.j0> r64, final z30.l<? super java.lang.String, l30.j0> r65, final z30.a<l30.j0> r66, kotlin.InterfaceC3901q r67, final int r68, final int r69, final int r70, final int r71) {
        /*
            Method dump skipped, instruction units count: 1621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1977b.b(o4.m, fb0.g5, fb0.y5, java.util.List, he0.c, boolean, t2.h3, v2.z0, z30.l, z30.p, z30.q, z30.a, z30.l, z30.p, z30.l, z30.l, z30.p, z30.l, z30.a, z30.a, z30.a, z30.a, z30.l, z30.p, z30.l, z30.a, z3.q, int, int, int, int):void");
    }

    private static final ConnectionUiState c(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(InterfaceC3928t5<Integer> interfaceC3928t5) {
        return interfaceC3928t5.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(InterfaceC3928t5<l6.i> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer h(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(InterfaceC3928t5<l6.i> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, EnumC2024g5 enumC2024g5, CartUiState cartUiState, List list, WishListUiState wishListUiState, boolean z11, h3 h3Var, z0 z0Var, z30.l lVar, z30.p pVar, z30.q qVar, z30.a aVar, z30.l lVar2, z30.p pVar2, z30.l lVar3, z30.l lVar4, z30.p pVar3, z30.l lVar5, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar6, z30.p pVar4, z30.l lVar7, z30.a aVar6, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        b(mVar, enumC2024g5, cartUiState, list, wishListUiState, z11, h3Var, z0Var, lVar, pVar, qVar, aVar, lVar2, pVar2, lVar3, lVar4, pVar3, lVar5, aVar2, aVar3, aVar4, aVar5, lVar6, pVar4, lVar7, aVar6, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: renamed from: fb0.b$k */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f28411a = new k();

        k() {
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }

    /* JADX INFO: renamed from: fb0.b$g */
    /* JADX INFO: compiled from: CartComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f28402a = new g();

        g() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            Object objK = C2517a3.k(h0Var, null, null, null, a.f28403a, continuation, 7, null);
            return objK == q30.b.f() ? objK : j0.f45804a;
        }

        /* JADX INFO: renamed from: fb0.b$g$a */
        /* JADX INFO: compiled from: CartComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<u4.e, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f28403a = new a();

            a() {
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(u4.e eVar) {
                a(eVar.getPackedValue());
                return j0.f45804a;
            }

            public final void a(long j11) {
            }
        }
    }
}
