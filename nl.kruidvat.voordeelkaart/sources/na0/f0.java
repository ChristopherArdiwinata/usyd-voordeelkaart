package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import id0.PlpProductUiModel;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import l9.PagingState;
import l9.x0;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.model.Shop4NopType;

/* JADX INFO: compiled from: Shop4NopRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u00060\u000eR\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lna0/f0;", "", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "type", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "<init>", "(Lnl/kruidvat/customer/app/model/Shop4NopType;Lnl/kruidvat/customer/utils/n;)V", "", "pageIndex", "pageSize", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "h", "(Ljava/lang/Integer;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lna0/f0$a;", "d", "()Lna0/f0$a;", "a", "Lnl/kruidvat/customer/utils/n;", "Lna0/d0;", "b", "Lna0/d0;", "searchParams", "", "c", "Ll30/m;", "f", "()Z", "isOffline", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "e", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.utils.n connectivityHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SearchParams searchParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m isOffline;

    /* JADX INFO: compiled from: Shop4NopRepository.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lna0/f0$a;", "Ll9/x0;", "", "Lid0/p;", "<init>", "(Lna0/f0;)V", "Ll9/x0$a;", "params", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "searchResponse", "Ll9/x0$b$b;", "k", "(Ll9/x0$a;Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;)Ll9/x0$b$b;", "Ll9/y0;", "state", "l", "(Ll9/y0;)Ljava/lang/Integer;", "Ll9/x0$b;", "h", "(Ll9/x0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a extends x0<Integer, PlpProductUiModel> {

        /* JADX INFO: renamed from: na0.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0794a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                TopPromotion topPromotion = ((Product) t11).getTopPromotion();
                Double pointsForRedemption = topPromotion != null ? topPromotion.getPointsForRedemption() : null;
                TopPromotion topPromotion2 = ((Product) t12).getTopPromotion();
                return o30.a.e(pointsForRedemption, topPromotion2 != null ? topPromotion2.getPointsForRedemption() : null);
            }
        }

        /* JADX INFO: compiled from: Shop4NopRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.Shop4NopRepository$Shop4NopSearchPagingSource", f = "Shop4NopRepository.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "load", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f51845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f51846b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f51848d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f51846b = obj;
                this.f51848d |= Integer.MIN_VALUE;
                return a.this.h(null, this);
            }
        }

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r13
          0x0017: PHI (r13v14 java.lang.Integer) = (r13v2 java.lang.Integer), (r13v4 java.lang.Integer) binds: [B:9:0x0015, B:16:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final l9.x0.b.C0692b<java.lang.Integer, id0.PlpProductUiModel> k(l9.x0.a<java.lang.Integer> r13, com.ovolab.asw.consumer2.network.model.product.ProductSearch r14) {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.f0.a.k(l9.x0$a, com.ovolab.asw.consumer2.network.model.product.ProductSearch):l9.x0$b$b");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // l9.x0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(l9.x0.a<java.lang.Integer> r6, kotlin.coroutines.Continuation<? super l9.x0.b<java.lang.Integer, id0.PlpProductUiModel>> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof na0.f0.a.b
                if (r0 == 0) goto L13
                r0 = r7
                na0.f0$a$b r0 = (na0.f0.a.b) r0
                int r1 = r0.f51848d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f51848d = r1
                goto L18
            L13:
                na0.f0$a$b r0 = new na0.f0$a$b
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f51846b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f51848d
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r6 = r0.f51845a
                l9.x0$a r6 = (l9.x0.a) r6
                l30.v.b(r7)
                goto L4f
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                l30.v.b(r7)
                na0.f0 r7 = na0.f0.this
                java.lang.Object r2 = r6.a()
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r4 = r6.getLoadSize()
                r0.f51845a = r6
                r0.f51848d = r3
                java.lang.Object r7 = na0.f0.c(r7, r2, r4, r0)
                if (r7 != r1) goto L4f
                return r1
            L4f:
                com.ovolab.asw.consumer2.network.model.product.ProductSearch r7 = (com.ovolab.asw.consumer2.network.model.product.ProductSearch) r7
                l9.x0$b$b r6 = r5.k(r6, r7)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.f0.a.h(l9.x0$a, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // l9.x0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer e(PagingState<Integer, PlpProductUiModel> state) {
            kotlin.jvm.internal.s.i(state, "state");
            return 0;
        }
    }

    /* JADX INFO: compiled from: Shop4NopRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51849a;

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
            f51849a = iArr;
        }
    }

    /* JADX INFO: compiled from: Shop4NopRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.Shop4NopRepository", f = "Shop4NopRepository.kt", l = {39}, m = "loadProductSearch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f51851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f51852c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f51854e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51852c = obj;
            this.f51854e |= Integer.MIN_VALUE;
            return f0.this.h(null, 0, this);
        }
    }

    public f0(Shop4NopType type, nl.kruidvat.customer.utils.n connectivityHandler) {
        String str;
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(connectivityHandler, "connectivityHandler");
        this.connectivityHandler = connectivityHandler;
        int i11 = b.f51849a[type.ordinal()];
        if (i11 == 1) {
            str = ":displayOnly:false";
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = ":displayOnly:true";
        }
        this.searchParams = new SearchParams(null, null, "::isShop4NopItem:true:stockLevel:inStock" + str, null, 11, null);
        this.isOffline = l30.n.b(new z30.a() { // from class: na0.e0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(f0.g(this.f51683a));
            }
        });
    }

    private final ProductController e() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f() {
        return ((Boolean) this.isOffline.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(f0 f0Var) {
        return kotlin.jvm.internal.s.e(f0Var.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.Integer r13, int r14, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.model.product.ProductSearch> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof na0.f0.c
            if (r0 == 0) goto L14
            r0 = r15
            na0.f0$c r0 = (na0.f0.c) r0
            int r1 = r0.f51854e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f51854e = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            na0.f0$c r0 = new na0.f0$c
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r9.f51852c
            java.lang.Object r0 = q30.b.f()
            int r1 = r9.f51854e
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r13 = r9.f51850a
            java.lang.Integer r13 = (java.lang.Integer) r13
            l30.v.b(r15)
            goto L77
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            l30.v.b(r15)
            com.ovolab.asw.consumer2.network.network.controller.ProductController r1 = r12.e()
            na0.d0 r15 = r12.searchParams
            java.lang.String r15 = r15.getCategoryCode()
            com.ovolab.asw.consumer2.network.services.FieldsRequested r3 = com.ovolab.asw.consumer2.network.services.FieldsRequested.FULL
            na0.d0 r4 = r12.searchParams
            java.lang.String r4 = r4.getQuery()
            na0.d0 r5 = r12.searchParams
            com.ovolab.asw.consumer2.network.model.SortType r5 = r5.getSorting()
            if (r5 == 0) goto L5a
            java.lang.String r5 = r5.getCode()
        L58:
            r7 = r5
            goto L5c
        L5a:
            r5 = 0
            goto L58
        L5c:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.b.d(r14)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r13)
            r9.f51850a = r5
            r9.f51851b = r14
            r9.f51854e = r2
            r8 = 0
            r10 = 64
            r11 = 0
            r5 = r13
            r2 = r15
            java.lang.Object r15 = com.ovolab.asw.consumer2.network.network.controller.ProductController.search$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r15 != r0) goto L77
            return r0
        L77:
            com.ovolab.asw.consumer2.network.network.ResponseApi r15 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r15
            java.lang.Object r13 = r15.getBody()
            com.ovolab.asw.consumer2.network.model.product.ProductSearch r13 = (com.ovolab.asw.consumer2.network.model.product.ProductSearch) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.f0.h(java.lang.Integer, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final a d() {
        return new a();
    }
}
