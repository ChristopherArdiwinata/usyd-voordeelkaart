package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import f70.b2;
import f70.e1;
import f70.l0;
import f70.w2;
import i70.r0;
import ie0.i0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l4.SnapshotStateMap;
import l9.x0;
import na0.f;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.model.Shop4NopType;
import tj0.DefinitionParameters;

/* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010.R#\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020201008\u0006¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b4\u00105R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010:R\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010B0<8\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b=\u0010@R\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lie0/l0;", "", "Lna0/f;", "cartRepository", "Lna0/l0;", "wishlistRepository", "Lna0/r;", "marketplaceRepository", "Lna0/u;", "notifyProductsRepository", "Lna0/k;", "configurationsRepository", "Lnl/kruidvat/customer/app/core/c;", "urlManager", "<init>", "(Lna0/f;Lna0/l0;Lna0/r;Lna0/u;Lna0/k;Lnl/kruidvat/customer/app/core/c;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Ll30/j0;", "n", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "Lf70/b2;", "g", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lf70/b2;", "h", "a", "Lna0/f;", "b", "Lna0/k;", "c", "Lnl/kruidvat/customer/app/core/c;", "Lf70/a0;", "d", "Lf70/a0;", "job", "Lf70/o0;", "e", "Lf70/o0;", "coroutineScope", "Lna0/f0;", "f", "Ll30/m;", "o", "()Lna0/f0;", "shop4NopRepository", "Lie0/i0;", "Lie0/i0;", "productUseCase", "Li70/g;", "Ll9/n0;", "Lie0/e0;", "Li70/g;", "l", "()Li70/g;", "freeProductsPagingData", "Li70/b0;", "Lie0/n0;", "i", "Li70/b0;", "_freeProductsDetails", "Li70/p0;", "j", "Li70/p0;", "k", "()Li70/p0;", "freeProductsDetails", "", "_error", "error", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "m", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final na0.k configurationsRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final nl.kruidvat.customer.app.core.c urlManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f70.a0 job;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l30.m shop4NopRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i0 productUseCase;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final i70.g<l9.n0<ProductUiState>> freeProductsPagingData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Shop4NopProductsDetailsState> _freeProductsDetails;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<Shop4NopProductsDetailsState> freeProductsDetails;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<String> _error;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<String> error;

    /* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.Shop4NopOnlineProductsUseCase$approvePromotionWithFreeProduct$1", f = "Shop4NopOnlineProductsUseCase.kt", l = {133, 135, 137}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f38248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f38249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f38250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Product f38251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l0 f38252h;

        /* JADX INFO: renamed from: ie0.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.Shop4NopOnlineProductsUseCase$approvePromotionWithFreeProduct$1$1$1", f = "Shop4NopOnlineProductsUseCase.kt", l = {138}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Lna0/f$c;", "", "<anonymous>", "(Lf70/o0;)Lna0/f$c;"}, k = 3, mv = {2, 2, 0})
        static final class C0545a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super f.c<? extends Object>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f38253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l0 f38254b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Product f38255c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0545a(l0 l0Var, Product product, Continuation<? super C0545a> continuation) {
                super(2, continuation);
                this.f38254b = l0Var;
                this.f38255c = product;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new C0545a(this.f38254b, this.f38255c, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super f.c<? extends Object>> continuation) {
                return ((C0545a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f38253a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                na0.f fVar = this.f38254b.cartRepository;
                Product product = this.f38255c;
                this.f38253a = 1;
                Object objY = fVar.Y(product, this);
                return objY == objF ? objF : objY;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Product product, l0 l0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38251g = product;
            this.f38252h = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38251g, this.f38252h, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.l0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.Shop4NopOnlineProductsUseCase$declinePromotionWithFreeProduct$1", f = "Shop4NopOnlineProductsUseCase.kt", l = {156, 158}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f38257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f38258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f38259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f38260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Product f38261f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l0 f38262g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Product product, l0 l0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38261f = product;
            this.f38262g = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f38261f, this.f38262g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b3, code lost:
        
            if (r5.Y(r4, r11) == r0) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f38260e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L36
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r11.f38257b
                com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
                java.lang.Object r0 = r11.f38256a
                java.lang.String r0 = (java.lang.String) r0
                l30.v.b(r12)
                goto Lb6
            L1b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L23:
                int r1 = r11.f38259d
                java.lang.Object r3 = r11.f38258c
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r4 = r11.f38257b
                com.ovolab.asw.consumer2.network.model.product.Product r4 = (com.ovolab.asw.consumer2.network.model.product.Product) r4
                java.lang.Object r5 = r11.f38256a
                ie0.l0 r5 = (ie0.l0) r5
                l30.v.b(r12)
                r7 = r11
                goto L90
            L36:
                l30.v.b(r12)
                com.ovolab.asw.consumer2.network.model.product.Product r12 = r11.f38261f
                com.ovolab.asw.consumer2.network.model.product.TopPromotion r12 = r12.getTopPromotion()
                r1 = 0
                if (r12 == 0) goto L4f
                java.lang.Boolean r12 = r12.getShop4Nop()
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r3)
                boolean r12 = kotlin.jvm.internal.s.e(r12, r4)
                goto L50
            L4f:
                r12 = r1
            L50:
                if (r12 == 0) goto Lb6
                com.ovolab.asw.consumer2.network.model.product.Product r12 = r11.f38261f
                com.ovolab.asw.consumer2.network.model.product.TopPromotion r12 = r12.getTopPromotion()
                if (r12 == 0) goto Lb6
                java.lang.Integer r12 = r12.getCode()
                if (r12 == 0) goto Lb6
                int r12 = r12.intValue()
                java.lang.String r5 = java.lang.String.valueOf(r12)
                if (r5 == 0) goto Lb6
                ie0.l0 r12 = r11.f38262g
                com.ovolab.asw.consumer2.network.model.product.Product r10 = r11.f38261f
                na0.f r4 = ie0.l0.c(r12)
                r11.f38256a = r12
                r11.f38257b = r10
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.l.a(r5)
                r11.f38258c = r6
                r11.f38259d = r1
                r11.f38260e = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r11
                java.lang.Object r3 = na0.f.B(r4, r5, r6, r7, r8, r9)
                if (r3 != r0) goto L8b
                goto Lb5
            L8b:
                r4 = r5
                r5 = r12
                r12 = r3
                r3 = r4
                r4 = r10
            L90:
                com.ovolab.asw.consumer2.network.network.ResponseApi r12 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r12
                boolean r6 = r12.isSuccessful()
                if (r6 == 0) goto Lb7
                na0.f r5 = ie0.l0.c(r5)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.l.a(r3)
                r7.f38256a = r3
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.l.a(r12)
                r7.f38257b = r12
                r12 = 0
                r7.f38258c = r12
                r7.f38259d = r1
                r7.f38260e = r2
                java.lang.Object r12 = r5.Y(r4, r11)
                if (r12 != r0) goto Lb7
            Lb5:
                return r0
            Lb6:
                r7 = r11
            Lb7:
                l30.j0 r12 = l30.j0.f45804a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.l0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Shop4NopOnlineProductsUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.Shop4NopOnlineProductsUseCase$getProductDetail$1$1", f = "Shop4NopOnlineProductsUseCase.kt", l = {105}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38263a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f38265c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38265c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return l0.this.new c(this.f38265c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Product product;
            Object value;
            Shop4NopProductsDetailsState shop4NopProductsDetailsState;
            SnapshotStateMap<String, Shop4NopProductDetails> snapshotStateMapB;
            Object objF = q30.b.f();
            int i11 = this.f38263a;
            if (i11 == 0) {
                l30.v.b(obj);
                ProductController productControllerM = l0.this.m();
                String str = this.f38265c;
                FieldsRequested fieldsRequested = FieldsRequested.FULL;
                this.f38263a = 1;
                obj = productControllerM.getProductDetail(str, fieldsRequested, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            if (!((ResponseApi) obj).isSuccessful()) {
                obj = null;
            }
            ResponseApi responseApi = (ResponseApi) obj;
            if (responseApi != null && (product = (Product) responseApi.getBody()) != null) {
                l0 l0Var = l0.this;
                String str2 = this.f38265c;
                i70.b0 b0Var = l0Var._freeProductsDetails;
                do {
                    value = b0Var.getValue();
                    shop4NopProductsDetailsState = (Shop4NopProductsDetailsState) value;
                    snapshotStateMapB = shop4NopProductsDetailsState.b();
                    i0.Companion companion = i0.INSTANCE;
                    snapshotStateMapB.put(str2, new Shop4NopProductDetails(companion.k(product), companion.l(product)));
                } while (!b0Var.d(value, shop4NopProductsDetailsState.a(snapshotStateMapB)));
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"ie0/l0$d", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends p30.a implements f70.l0 {
        public d(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            lk0.a.INSTANCE.c(exception);
            ou.h.a(com.google.firebase.c.f18974a).e(exception);
        }
    }

    public l0(na0.f cartRepository, na0.l0 wishlistRepository, na0.r marketplaceRepository, na0.u notifyProductsRepository, na0.k configurationsRepository, nl.kruidvat.customer.app.core.c urlManager) {
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        kotlin.jvm.internal.s.i(wishlistRepository, "wishlistRepository");
        kotlin.jvm.internal.s.i(marketplaceRepository, "marketplaceRepository");
        kotlin.jvm.internal.s.i(notifyProductsRepository, "notifyProductsRepository");
        kotlin.jvm.internal.s.i(configurationsRepository, "configurationsRepository");
        kotlin.jvm.internal.s.i(urlManager, "urlManager");
        this.cartRepository = cartRepository;
        this.configurationsRepository = configurationsRepository;
        this.urlManager = urlManager;
        f70.a0 a0VarB = w2.b(null, 1, null);
        this.job = a0VarB;
        f70.o0 o0VarA = f70.p0.a(e1.a().plus(a0VarB).plus(new d(f70.l0.INSTANCE)));
        this.coroutineScope = o0VarA;
        this.shop4NopRepository = bk0.b.e(na0.f0.class, null, new z30.a() { // from class: ie0.j0
            @Override // z30.a
            public final Object invoke() {
                return l0.p();
            }
        }, 2, null);
        i0 i0Var = new i0(nl.kruidvat.customer.app.core.b.a(), o0VarA, cartRepository, wishlistRepository, marketplaceRepository, notifyProductsRepository, configurationsRepository, urlManager, da0.e.SHOP_4_NOP);
        this.productUseCase = i0Var;
        this.freeProductsPagingData = i0Var.j(l9.d.a(new l9.l0(new l9.m0(100, 10, false, 100, 0, 0, 48, null), 0, new z30.a() { // from class: ie0.k0
            @Override // z30.a
            public final Object invoke() {
                return l0.i(this.f38230a);
            }
        }).a(), o0VarA));
        i70.b0<Shop4NopProductsDetailsState> b0VarA = r0.a(new Shop4NopProductsDetailsState(null, 1, null));
        this._freeProductsDetails = b0VarA;
        this.freeProductsDetails = i70.i.b(b0VarA);
        i70.b0<String> b0VarA2 = r0.a(null);
        this._error = b0VarA2;
        this.error = i70.i.b(b0VarA2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 i(l0 l0Var) {
        return l0Var.o().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductController m() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    private final na0.f0 o() {
        return (na0.f0) this.shop4NopRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefinitionParameters p() {
        return new DefinitionParameters(null, null, 3, null).a(Shop4NopType.ONLINE_FREE_PRODUCTS);
    }

    public final b2 g(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        return f70.k.d(this.coroutineScope, e1.b(), null, new a(product, this, null), 2, null);
    }

    public final b2 h(Product product) {
        kotlin.jvm.internal.s.i(product, "product");
        return f70.k.d(this.coroutineScope, e1.b(), null, new b(product, this, null), 2, null);
    }

    public final i70.p0<String> j() {
        return this.error;
    }

    public final i70.p0<Shop4NopProductsDetailsState> k() {
        return this.freeProductsDetails;
    }

    public final i70.g<l9.n0<ProductUiState>> l() {
        return this.freeProductsPagingData;
    }

    public final void n(Product product) {
        String code;
        kotlin.jvm.internal.s.i(product, "product");
        if (this._freeProductsDetails.getValue().b().containsKey(product.getCode()) || (code = product.getCode()) == null) {
            return;
        }
        f70.k.d(this.coroutineScope, e1.b(), null, new c(code, null), 2, null);
    }
}
