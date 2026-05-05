package bd0;

import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.b;
import i6.j;
import ie0.ProductUiState;
import ie0.Shop4NopProductDetails;
import ie0.Shop4NopProductsDetailsState;
import java.util.List;
import java.util.Map;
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
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.eg;
import kotlin.jg;
import kotlin.lf;
import kotlin.pd;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.model.Shop4NopType;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import w2.b;
import w2.b1;
import w2.x0;
import x5.TextStyle;

/* JADX INFO: compiled from: Shop4NopScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a]\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a³\u0001\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001f²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lbd0/l0;", "uiState", "Lie0/l0;", "shop4NopOnlineProductsUseCase", "Lkotlin/Function1;", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "Ll30/j0;", "onChangeTab", "Lkotlin/Function0;", "onBack", "onClearErrors", "onAccountClick", "s", "(Lbd0/l0;Lie0/l0;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz3/q;I)V", "Lm9/a;", "Lie0/e0;", "onlineProductsItems", "", "", "Lie0/m0;", "details", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onAddProduct", "onRemoveProduct", "onGetDetails", "t", "(Lbd0/l0;Lm9/a;Ljava/util/Map;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz3/q;I)V", "Lie0/n0;", "detailsState", "", "showMacQuantityWarning", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends kotlin.jvm.internal.a implements z30.l<Product, l30.j0> {
        a(Object obj) {
            super(1, obj, ie0.l0.class, "approvePromotionWithFreeProduct", "approvePromotionWithFreeProduct(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lkotlinx/coroutines/Job;", 8);
        }

        public final void a(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.f45098a).g(p02);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            a(product);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.a implements z30.l<Product, l30.j0> {
        b(Object obj) {
            super(1, obj, ie0.l0.class, "declinePromotionWithFreeProduct", "declinePromotionWithFreeProduct(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lkotlinx/coroutines/Job;", 8);
        }

        public final void a(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.f45098a).h(p02);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            a(product);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<Product, l30.j0> {
        c(Object obj) {
            super(1, obj, ie0.l0.class, "getProductDetail", "getProductDetail(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Product product) {
            m(product);
            return l30.j0.f45804a;
        }

        public final void m(Product p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            ((ie0.l0) this.receiver).n(p02);
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.l<x4.f, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<ProductUiState> f10195b;

        d(int i11, List<ProductUiState> list) {
            this.f10194a = i11;
            this.f10195b = list;
        }

        public final void a(x4.f drawBehind) {
            kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
            if (this.f10194a % 2 == 0) {
                long jX = ce0.a.x();
                float fO1 = drawBehind.O1(l6.i.j(1));
                x4.f.i0(drawBehind, jX, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fO1) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            }
            if (this.f10194a < kotlin.collections.u.p(this.f10195b) - 1 || this.f10194a % 2 == 1) {
                long jX2 = ce0.a.x();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
                x4.f.i0(drawBehind, jX2, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), u4.k.d((((long) Float.floatToRawIntBits(drawBehind.O1(l6.i.j(1)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x4.f fVar) {
            a(fVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f10196a;

        e(InterfaceC3848i2<Boolean> interfaceC3848i2) {
            this.f10196a = interfaceC3848i2;
        }

        public final void a() {
            j0.L(this.f10196a, true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<x4.f, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<Shop4NopInStoreTile> f10198b;

        f(int i11, List<Shop4NopInStoreTile> list) {
            this.f10197a = i11;
            this.f10198b = list;
        }

        public final void a(x4.f drawBehind) {
            kotlin.jvm.internal.s.i(drawBehind, "$this$drawBehind");
            if (this.f10197a % 2 == 0) {
                long jX = ce0.a.x();
                float fO1 = drawBehind.O1(l6.i.j(1));
                x4.f.i0(drawBehind, jX, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), u4.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fO1) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            }
            if (this.f10197a < kotlin.collections.u.p(this.f10198b) - 1 || this.f10197a % 2 == 1) {
                long jX2 = ce0.a.x();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.a() >> 32));
                x4.f.i0(drawBehind, jX2, u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.a() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), u4.k.d((((long) Float.floatToRawIntBits(drawBehind.O1(l6.i.j(1)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x4.f fVar) {
            a(fVar);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f10199a;

        public g(List list) {
            this.f10199a = list;
        }

        public final Object a(int i11) {
            this.f10199a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements z30.r<w2.z, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f10200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f10201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Shop4NopUiState f10202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f10203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f10204e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l f10205f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f10206g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f10207h;

        public h(List list, Map map, Shop4NopUiState shop4NopUiState, List list2, z30.l lVar, z30.l lVar2, z30.l lVar3, InterfaceC3848i2 interfaceC3848i2) {
            this.f10200a = list;
            this.f10201b = map;
            this.f10202c = shop4NopUiState;
            this.f10203d = list2;
            this.f10204e = lVar;
            this.f10205f = lVar2;
            this.f10206g = lVar3;
            this.f10207h = interfaceC3848i2;
        }

        public final void a(w2.z zVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = i12 | (interfaceC3901q.X(zVar) ? 4 : 2);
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
                C3804c0.q(-1942245546, i13, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
            }
            ProductUiState productUiState = (ProductUiState) this.f10200a.get(i11);
            interfaceC3901q.Y(1518413345);
            Shop4NopProductDetails shop4NopProductDetails = (Shop4NopProductDetails) this.f10201b.get(productUiState.getProduct().getCode());
            int iC = this.f10202c.c();
            boolean z11 = this.f10202c.getError() != null;
            b.TextBottomSheetItem info = shop4NopProductDetails != null ? shop4NopProductDetails.getInfo() : null;
            b.TextBottomSheetItem label = shop4NopProductDetails != null ? shop4NopProductDetails.getLabel() : null;
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(this.f10203d) | ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new d(i11, this.f10203d);
                interfaceC3901q.w(objE);
            }
            o4.m mVarN = e3.n(s4.k.b(mVarF, (z30.l) objE), l6.i.j(16));
            z30.l lVar = this.f10204e;
            z30.l lVar2 = this.f10205f;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new e(this.f10207h);
                interfaceC3901q.w(objE2);
            }
            m.k(mVarN, productUiState, iC, z11, info, label, lVar, lVar2, (z30.a) objE2, this.f10206g, interfaceC3901q, 100663296, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(w2.z zVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(zVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i implements z30.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f10208a;

        public i(List list) {
            this.f10208a = list;
        }

        public final Object a(int i11) {
            this.f10208a.get(i11);
            return null;
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyGridDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements z30.r<w2.z, Integer, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f10209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f10210b;

        public j(List list, List list2) {
            this.f10209a = list;
            this.f10210b = list2;
        }

        public final void a(w2.z zVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(zVar) ? 4 : 2) | i12;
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
                C3804c0.q(-1942245546, i13, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:576)");
            }
            Shop4NopInStoreTile shop4NopInStoreTile = (Shop4NopInStoreTile) this.f10209a.get(i11);
            interfaceC3901q.Y(1708513683);
            String name = shop4NopInStoreTile.getName();
            if (name == null) {
                name = "";
            }
            String str = name;
            String image = shop4NopInStoreTile.getImage();
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(this.f10210b) | ((((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i13 & 48) == 32);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new f(i11, this.f10210b);
                interfaceC3901q.w(objE);
            }
            bd0.b.b(e3.n(s4.k.b(mVarF, (z30.l) objE), l6.i.j(16)), str, image, interfaceC3901q, 0, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ l30.j0 f(w2.z zVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(zVar, num.intValue(), interfaceC3901q, num2.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Shop4NopScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10211a;

        static {
            int[] iArr = new int[Shop4NopType.values().length];
            try {
                iArr[Shop4NopType.ONLINE_FREE_PRODUCTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shop4NopType.IN_STORE_FREE_PRODUCTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10211a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(List list, Shop4NopUiState shop4NopUiState, w2.z item, InterfaceC3901q interfaceC3901q, int i11) {
        String description;
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(55523319, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Shop4NopScreen.kt:217)");
            }
            if (list.isEmpty()) {
                interfaceC3901q.Y(1818304890);
                description = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_online_products_empty_description, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1818308866);
                interfaceC3901q.R();
                description = shop4NopUiState.getOnlineTab().getDescription();
            }
            if (description == null) {
                interfaceC3901q.Y(533062929);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(533062930);
                String str = description;
                C3423nc.o(str, e3.n(o4.m.INSTANCE, l6.i.j(16)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 0, 131068);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.c B(w2.b0 item) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        return w2.c.a(b1.a(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(Shop4NopUiState shop4NopUiState, w2.z item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1954007712, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Shop4NopScreen.kt:283)");
            }
            String bottomLink = shop4NopUiState.getOnlineTab().getBottomLink();
            if (bottomLink == null) {
                interfaceC3901q.Y(-2142897967);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-2142897966);
                lf.h(bottomLink, e3.n(o4.m.INSTANCE, l6.i.j(16)), new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), true, interfaceC3901q, 3120, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(final Shop4NopUiState shop4NopUiState, x0 LazyVerticalGrid) {
        kotlin.jvm.internal.s.i(LazyVerticalGrid, "$this$LazyVerticalGrid");
        x0.h(LazyVerticalGrid, null, new z30.l() { // from class: bd0.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return j0.E((w2.b0) obj);
            }
        }, null, h4.m.c(1805892192, true, new z30.q() { // from class: bd0.t
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j0.F(shop4NopUiState, (w2.z) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 5, null);
        List<Shop4NopInStoreTile> listF = shop4NopUiState.f();
        LazyVerticalGrid.f(listF.size(), null, null, new i(listF), h4.m.c(-1942245546, true, new j(listF, listF)));
        x0.h(LazyVerticalGrid, null, new z30.l() { // from class: bd0.u
            @Override // z30.l
            public final Object invoke(Object obj) {
                return j0.G((w2.b0) obj);
            }
        }, null, h4.m.c(888293065, true, new z30.q() { // from class: bd0.v
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j0.H(shop4NopUiState, (w2.z) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 5, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.c E(w2.b0 item) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        return w2.c.a(b1.a(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(Shop4NopUiState shop4NopUiState, w2.z item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1805892192, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Shop4NopScreen.kt:313)");
            }
            String description = shop4NopUiState.getInStoreTab().getDescription();
            if (description == null) {
                interfaceC3901q.Y(574022064);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(574022065);
                long jG = l6.x.g(16);
                long jG2 = l6.x.g(20);
                C3423nc.o(description, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.c G(w2.b0 item) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        return w2.c.a(b1.a(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(Shop4NopUiState shop4NopUiState, w2.z item, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(888293065, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Shop4NopScreen.kt:365)");
            }
            String bottomLink = shop4NopUiState.getInStoreTab().getBottomLink();
            if (bottomLink == null) {
                interfaceC3901q.Y(1845273576);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1845273577);
                lf.h(bottomLink, e3.n(o4.m.INSTANCE, l6.i.j(16)), new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null), true, interfaceC3901q, 3120, 0);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(Shop4NopUiState shop4NopUiState, m9.a aVar, Map map, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.l lVar4, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        t(shop4NopUiState, aVar, map, lVar, lVar2, lVar3, aVar2, aVar3, aVar4, lVar4, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(Shop4NopUiState shop4NopUiState, ie0.l0 l0Var, z30.l lVar, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s(shop4NopUiState, l0Var, lVar, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final boolean K(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(z30.a aVar, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1669449599, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous> (Shop4NopScreen.kt:107)");
            }
            jg.b(true, false, true, aVar, null, aVar2, interfaceC3901q, 390, 18);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(Shop4NopUiState shop4NopUiState, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-172086536, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous> (Shop4NopScreen.kt:115)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_warning_max_quantity, interfaceC3901q, 6);
            boolean zK = K(interfaceC3848i2);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: bd0.e0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.O(interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            eg.u(null, strB, zK, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE, interfaceC3901q, 805306368, 505);
            Throwable error = shop4NopUiState.getError();
            eg.u(null, error != null ? error.getMessage() : null, shop4NopUiState.getError() != null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, aVar, interfaceC3901q, 0, 505);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(InterfaceC3848i2 interfaceC3848i2) {
        L(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    public static final void s(final Shop4NopUiState uiState, final ie0.l0 shop4NopOnlineProductsUseCase, final z30.l<? super Shop4NopType, l30.j0> onChangeTab, final z30.a<l30.j0> onBack, final z30.a<l30.j0> onClearErrors, final z30.a<l30.j0> onAccountClick, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(shop4NopOnlineProductsUseCase, "shop4NopOnlineProductsUseCase");
        kotlin.jvm.internal.s.i(onChangeTab, "onChangeTab");
        kotlin.jvm.internal.s.i(onBack, "onBack");
        kotlin.jvm.internal.s.i(onClearErrors, "onClearErrors");
        kotlin.jvm.internal.s.i(onAccountClick, "onAccountClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1467432166);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(uiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(shop4NopOnlineProductsUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onChangeTab) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onBack) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onClearErrors) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onAccountClick) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((74899 & i12) != 74898, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1467432166, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen (Shop4NopScreen.kt:71)");
            }
            m9.a aVarB = m9.b.b(shop4NopOnlineProductsUseCase.l(), null, interfaceC3901qJ, 0, 1);
            Map<String, Shop4NopProductDetails> mapN = u(v8.a.c(shop4NopOnlineProductsUseCase.k(), null, null, null, interfaceC3901qJ, 0, 7)).b().n();
            if (mapN == null) {
                mapN = r0.i();
            }
            boolean zG = interfaceC3901qJ.G(shop4NopOnlineProductsUseCase);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(shop4NopOnlineProductsUseCase);
                interfaceC3901qJ.w(objE);
            }
            z30.l lVar = (z30.l) objE;
            boolean zG2 = interfaceC3901qJ.G(shop4NopOnlineProductsUseCase);
            Object objE2 = interfaceC3901qJ.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new b(shop4NopOnlineProductsUseCase);
                interfaceC3901qJ.w(objE2);
            }
            z30.l lVar2 = (z30.l) objE2;
            boolean zG3 = interfaceC3901qJ.G(shop4NopOnlineProductsUseCase);
            Object objE3 = interfaceC3901qJ.E();
            if (zG3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new c(shop4NopOnlineProductsUseCase);
                interfaceC3901qJ.w(objE3);
            }
            int i13 = (i12 & 14) | (m9.a.f49656f << 3);
            int i14 = i12 << 9;
            t(uiState, aVarB, mapN, lVar, lVar2, onChangeTab, onBack, onClearErrors, onAccountClick, (z30.l) ((g40.g) objE3), interfaceC3901qJ, (i14 & 234881024) | i13 | (458752 & i14) | (3670016 & i14) | (29360128 & i14));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bd0.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.J(uiState, shop4NopOnlineProductsUseCase, onChangeTab, onBack, onClearErrors, onAccountClick, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void t(final Shop4NopUiState shop4NopUiState, final m9.a<ProductUiState> aVar, final Map<String, Shop4NopProductDetails> map, final z30.l<? super Product, l30.j0> lVar, final z30.l<? super Product, l30.j0> lVar2, final z30.l<? super Shop4NopType, l30.j0> lVar3, final z30.a<l30.j0> aVar2, final z30.a<l30.j0> aVar3, final z30.a<l30.j0> aVar4, final z30.l<? super Product, l30.j0> lVar4, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        Map<String, Shop4NopProductDetails> map2;
        z30.l<? super Product, l30.j0> lVar5;
        z30.l<? super Product, l30.j0> lVar6;
        z30.l<? super Product, l30.j0> lVar7;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1139149838);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(shop4NopUiState) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(aVar) : interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            map2 = map;
            i12 |= interfaceC3901qJ.G(map2) ? 256 : 128;
        } else {
            map2 = map;
        }
        if ((i11 & 3072) == 0) {
            lVar5 = lVar;
            i12 |= interfaceC3901qJ.G(lVar5) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            lVar5 = lVar;
        }
        if ((i11 & 24576) == 0) {
            lVar6 = lVar2;
            i12 |= interfaceC3901qJ.G(lVar6) ? 16384 : 8192;
        } else {
            lVar6 = lVar2;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(lVar3) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(aVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(aVar3) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(aVar4) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            lVar7 = lVar4;
            i12 |= interfaceC3901qJ.G(lVar7) ? 536870912 : 268435456;
        } else {
            lVar7 = lVar4;
        }
        if (interfaceC3901qJ.q((306783379 & i12) != 306783378, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1139149838, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen (Shop4NopScreen.kt:102)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            final Map<String, Shop4NopProductDetails> map3 = map2;
            final z30.l<? super Product, l30.j0> lVar8 = lVar5;
            final z30.l<? super Product, l30.j0> lVar9 = lVar6;
            final z30.l<? super Product, l30.j0> lVar10 = lVar7;
            interfaceC3901q2 = interfaceC3901qJ;
            pd.k(null, h4.m.e(1669449599, true, new z30.p() { // from class: bd0.a0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.M(aVar4, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), null, null, null, 0, 0L, 0L, null, false, false, false, null, null, null, null, null, null, h4.m.e(-172086536, true, new z30.q() { // from class: bd0.b0
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return j0.N(shop4NopUiState, aVar3, interfaceC3848i2, (t2.x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), h4.m.e(-811423418, true, new z30.r() { // from class: bd0.c0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return j0.v(shop4NopUiState, aVar, map3, lVar9, lVar8, lVar10, lVar3, interfaceC3848i2, (t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 48, 905969664, 262141);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bd0.d0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.I(shop4NopUiState, aVar, map, lVar, lVar2, lVar3, aVar2, aVar3, aVar4, lVar4, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Shop4NopProductsDetailsState u(InterfaceC3928t5<Shop4NopProductsDetailsState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(final Shop4NopUiState shop4NopUiState, final m9.a aVar, final Map map, final z30.l lVar, final z30.l lVar2, final z30.l lVar3, final z30.l lVar4, final InterfaceC3848i2 interfaceC3848i2, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        String title;
        int i12;
        t2.j jVar;
        char c11;
        FontWeight fontWeight;
        int i13;
        FontWeight fontWeight2;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q2.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-811423418, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopScreen.<anonymous> (Shop4NopScreen.kt:128)");
            }
            m.Companion companion = o4.m.INSTANCE;
            o4.m mVarD = n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            t2.j jVar2 = t2.j.f70622a;
            j.m mVarK = jVar2.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarD);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            Shop4NopType shop4NopType = shop4NopUiState.getShop4NopType();
            int[] iArr = k.f10211a;
            int i14 = iArr[shop4NopType.ordinal()];
            if (i14 == 1) {
                title = shop4NopUiState.getOnlineTab().getTitle();
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                title = shop4NopUiState.getInStoreTab().getTitle();
            }
            if (title == null) {
                interfaceC3901q2.Y(1856500893);
                interfaceC3901q2.R();
                jVar = jVar2;
                i12 = 16;
            } else {
                interfaceC3901q2.Y(1856500894);
                String str = title;
                i12 = 16;
                jVar = jVar2;
                C3423nc.o(str, e3.p(n2.j.d(x3.h(companion, 0.0f, 1, null), ce0.a.f0(), null, 2, null), l6.i.j(16), 0.0f, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q, 48, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            float f11 = i12;
            j.f fVarR = jVar.r(l6.i.j(f11));
            e.c cVarI = companion2.i();
            o4.m mVarN = e3.n(n2.j.d(v2.c(x3.h(companion, 0.0f, 1, null), v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null), ce0.a.f0(), null, 2, null), l6.i.j(f11));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q2, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarN);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB2);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_tab_online, interfaceC3901q2, 6);
            long jG = l6.x.g(i12);
            long jG2 = l6.x.g(24);
            b6.m mVarB = ce0.c.b();
            int i15 = iArr[shop4NopUiState.getShop4NopType().ordinal()];
            if (i15 != 1) {
                c11 = 2;
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fontWeight = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
            } else {
                c11 = 2;
                fontWeight = new FontWeight(700);
            }
            FontWeight fontWeight3 = fontWeight;
            long jU0 = ce0.a.u0();
            j.Companion companion4 = i6.j.INSTANCE;
            TextStyle textStyle = new TextStyle(jU0, jG, fontWeight3, null, null, mVarB, null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, companion4.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null);
            boolean zX = interfaceC3901q2.X(lVar4);
            Object objE = interfaceC3901q2.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: bd0.f0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.w(lVar4);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            C3423nc.o(strB, ee0.l0.l(companion, (z30.a) objE), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4npp_tab_in_stores, interfaceC3901q, 6);
            long jG3 = l6.x.g(i12);
            long jG4 = l6.x.g(24);
            b6.m mVarB2 = ce0.c.b();
            int i16 = iArr[shop4NopUiState.getShop4NopType().ordinal()];
            if (i16 != 1) {
                i13 = 2;
                if (i16 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fontWeight2 = new FontWeight(700);
            } else {
                i13 = 2;
                fontWeight2 = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
            }
            TextStyle textStyle2 = new TextStyle(ce0.a.u0(), jG3, fontWeight2, null, null, mVarB2, null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, companion4.a(), 0, jG4, null, null, null, 0, 0, null, 16613208, null);
            boolean zX2 = interfaceC3901q.X(lVar4);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: bd0.g0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.x(lVar4);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            int i17 = i13;
            C3423nc.o(strB2, ee0.l0.l(companion, (z30.a) objE2), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle2, interfaceC3901q, 0, 0, 131068);
            interfaceC3901q.y();
            int i18 = iArr[shop4NopUiState.getShop4NopType().ordinal()];
            if (i18 == 1) {
                interfaceC3901q.Y(1859526184);
                b.a aVar2 = new b.a(i17);
                boolean zG = interfaceC3901q.G(aVar) | interfaceC3901q.G(shop4NopUiState) | interfaceC3901q.G(map) | interfaceC3901q.X(lVar) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(lVar3);
                Object objE3 = interfaceC3901q.E();
                if (zG || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    z30.l lVar5 = new z30.l() { // from class: bd0.h0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return j0.y(aVar, shop4NopUiState, map, lVar, lVar2, lVar3, interfaceC3848i2, (x0) obj);
                        }
                    };
                    interfaceC3901q.w(lVar5);
                    objE3 = lVar5;
                }
                w2.i.c(aVar2, null, null, null, false, null, null, null, false, null, (z30.l) objE3, interfaceC3901q, 0, 0, 1022);
                interfaceC3901q.R();
                l30.j0 j0Var3 = l30.j0.f45804a;
            } else {
                if (i18 != i17) {
                    interfaceC3901q.Y(-1602581792);
                    interfaceC3901q.R();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901q.Y(1864348699);
                b.a aVar3 = new b.a(i17);
                h3 h3VarE = e3.e(l6.i.j(f11));
                boolean zG2 = interfaceC3901q.G(shop4NopUiState);
                Object objE4 = interfaceC3901q.E();
                if (zG2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.l() { // from class: bd0.i0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return j0.D(shop4NopUiState, (x0) obj);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                w2.i.c(aVar3, null, null, h3VarE, false, null, null, null, false, null, (z30.l) objE4, interfaceC3901q, 3072, 0, 1014);
                interfaceC3901q.R();
                l30.j0 j0Var4 = l30.j0.f45804a;
            }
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
    public static final l30.j0 w(z30.l lVar) {
        lVar.invoke(Shop4NopType.ONLINE_FREE_PRODUCTS);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.l lVar) {
        lVar.invoke(Shop4NopType.IN_STORE_FREE_PRODUCTS);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(m9.a aVar, final Shop4NopUiState shop4NopUiState, Map map, z30.l lVar, z30.l lVar2, z30.l lVar3, InterfaceC3848i2 interfaceC3848i2, x0 LazyVerticalGrid) {
        kotlin.jvm.internal.s.i(LazyVerticalGrid, "$this$LazyVerticalGrid");
        final List listF = aVar.h().f();
        x0.h(LazyVerticalGrid, null, new z30.l() { // from class: bd0.w
            @Override // z30.l
            public final Object invoke(Object obj) {
                return j0.z((w2.b0) obj);
            }
        }, null, h4.m.c(55523319, true, new z30.q() { // from class: bd0.x
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j0.A(listF, shop4NopUiState, (w2.z) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 5, null);
        LazyVerticalGrid.f(listF.size(), null, null, new g(listF), h4.m.c(-1942245546, true, new h(listF, map, shop4NopUiState, listF, lVar, lVar2, lVar3, interfaceC3848i2)));
        x0.h(LazyVerticalGrid, null, new z30.l() { // from class: bd0.y
            @Override // z30.l
            public final Object invoke(Object obj) {
                return j0.B((w2.b0) obj);
            }
        }, null, h4.m.c(1954007712, true, new z30.q() { // from class: bd0.z
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j0.C(shop4NopUiState, (w2.z) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }), 5, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.c z(w2.b0 item) {
        kotlin.jvm.internal.s.i(item, "$this$item");
        return w2.c.a(b1.a(2));
    }
}
