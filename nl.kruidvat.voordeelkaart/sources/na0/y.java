package na0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.ProductSearch;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController;
import f70.e1;
import f70.o0;
import f70.p0;
import f70.w2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: PreviousPurchaseRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jd\u0010\u0011\u001a\u001c\u0012\u0006\b\u0001\u0012\u00020\u000f\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u0010\u0018\u00010\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R0\u0010\u001c\u001a\u001c\u0012\u0006\b\u0001\u0012\u00020\u000f\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u0010\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lna0/y;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "", "query", "sort", "", "currentPage", "pageSize", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductSearch;", "Lgk0/y;", "b", "(Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "c", "()V", "a", "Landroid/content/Context;", "Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "Lcom/ovolab/asw/consumer2/network/network/controller/PurchasedProductsController;", "purchasedProductsController", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "carouselPurchasesResponse", "Lf70/o0;", "d", "Lf70/o0;", "coroutineScope", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PurchasedProductsController purchasedProductsController;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ResponseApi<? extends ProductSearch, ? extends gk0.y<? extends ProductSearch>> carouselPurchasesResponse;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: compiled from: PreviousPurchaseRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.PreviousPurchaseRepository", f = "PreviousPurchaseRepository.kt", l = {37}, m = "getPreviousPurchases", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f52118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f52119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f52120f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f52121g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f52123i;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52121g = obj;
            this.f52123i |= Integer.MIN_VALUE;
            return y.this.b(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PreviousPurchaseRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.PreviousPurchaseRepository$resetPreviousPurchases$1", f = "PreviousPurchaseRepository.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52124a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return y.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f52124a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            y.this.carouselPurchasesResponse = null;
            return l30.j0.f45804a;
        }
    }

    public y(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
        this.purchasedProductsController = KVApp.INSTANCE.getApis().getPurchasedProductsController();
        this.coroutineScope = p0.a(w2.b(null, 1, null).plus(e1.b()));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(com.ovolab.asw.consumer2.network.services.FieldsRequested r9, java.lang.String r10, java.lang.String r11, java.lang.Integer r12, java.lang.Integer r13, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch, ? extends gk0.y<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch>>> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof na0.y.a
            if (r0 == 0) goto L14
            r0 = r14
            na0.y$a r0 = (na0.y.a) r0
            int r1 = r0.f52123i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f52123i = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            na0.y$a r0 = new na0.y$a
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r7.f52121g
            java.lang.Object r0 = q30.b.f()
            int r1 = r7.f52123i
            r2 = 1
            if (r1 == 0) goto L4b
            if (r1 != r2) goto L43
            java.lang.Object r9 = r7.f52120f
            na0.y r9 = (na0.y) r9
            java.lang.Object r10 = r7.f52119e
            java.lang.Integer r10 = (java.lang.Integer) r10
            java.lang.Object r10 = r7.f52118d
            java.lang.Integer r10 = (java.lang.Integer) r10
            java.lang.Object r10 = r7.f52117c
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r7.f52116b
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r7.f52115a
            com.ovolab.asw.consumer2.network.services.FieldsRequested r10 = (com.ovolab.asw.consumer2.network.services.FieldsRequested) r10
            l30.v.b(r14)
            goto L98
        L43:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4b:
            l30.v.b(r14)
            android.content.Context r14 = r8.context
            boolean r14 = com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt.isLoggedUser(r14)
            if (r14 != 0) goto L58
            r9 = 0
            return r9
        L58:
            com.ovolab.asw.consumer2.network.network.ResponseApi<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch, ? extends gk0.y<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch>> r14 = r8.carouselPurchasesResponse
            if (r14 == 0) goto L67
            if (r14 == 0) goto L67
            boolean r14 = r14.isSuccessful()
            if (r14 != r2) goto L67
            com.ovolab.asw.consumer2.network.network.ResponseApi<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch, ? extends gk0.y<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch>> r9 = r8.carouselPurchasesResponse
            return r9
        L67:
            com.ovolab.asw.consumer2.network.network.controller.PurchasedProductsController r1 = r8.purchasedProductsController
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r9)
            r7.f52115a = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r10)
            r7.f52116b = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r11)
            r7.f52117c = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r12)
            r7.f52118d = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r13)
            r7.f52119e = r14
            r7.f52120f = r8
            r7.f52123i = r2
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object r14 = r1.search(r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L97
            return r0
        L97:
            r9 = r8
        L98:
            com.ovolab.asw.consumer2.network.network.ResponseApi r14 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r14
            r9.carouselPurchasesResponse = r14
            com.ovolab.asw.consumer2.network.network.ResponseApi<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch, ? extends gk0.y<? extends com.ovolab.asw.consumer2.network.model.product.ProductSearch>> r9 = r8.carouselPurchasesResponse
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.y.b(com.ovolab.asw.consumer2.network.services.FieldsRequested, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c() {
        f70.k.d(this.coroutineScope, null, null, new b(null), 3, null);
    }
}
