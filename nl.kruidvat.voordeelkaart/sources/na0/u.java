package na0;

import android.content.Context;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import f70.b2;
import f70.e1;
import f70.o0;
import f70.w2;
import i70.p0;
import i70.r0;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: NotifyProductsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0+8\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b(\u0010-R\u0014\u00101\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u00100¨\u00062"}, d2 = {"Lna0/u;", "", "Landroid/content/Context;", "context", "Lnl/kruidvat/customer/app/core/KVApp;", "app", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "<init>", "(Landroid/content/Context;Lnl/kruidvat/customer/app/core/KVApp;Lcom/ovolab/asw/consumer2/network/network/ApiManager;)V", "Ll30/j0;", "h", "()V", "k", "", "productCode", "", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "a", "Landroid/content/Context;", "b", "Lnl/kruidvat/customer/app/core/KVApp;", "c", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "Li70/b0;", "Lna0/z;", "d", "Li70/b0;", "_productInterestsState", "Lf70/o0;", "e", "Lf70/o0;", "coroutineScope", "Lf70/b2;", "f", "Lf70/b2;", "refreshJob", "Ljava/util/concurrent/atomic/AtomicInteger;", "g", "Ljava/util/concurrent/atomic/AtomicInteger;", "requestCounter", "Li70/p0;", "Li70/p0;", "()Li70/p0;", "productInterestsState", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductInterestsController;", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductInterestsController;", "productInterestsController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final KVApp app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ProductInterestsState> _productInterestsState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b2 refreshJob;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AtomicInteger requestCounter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p0<ProductInterestsState> productInterestsState;

    /* JADX INFO: compiled from: NotifyProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.NotifyProductsRepository$1", f = "NotifyProductsRepository.kt", l = {38}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52054a;

        /* JADX INFO: renamed from: na0.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotifyProductsRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.NotifyProductsRepository$1$1", f = "NotifyProductsRepository.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0796a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f52056a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f52057b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f52058c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0796a(u uVar, Continuation<? super C0796a> continuation) {
                super(2, continuation);
                this.f52058c = uVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C0796a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0796a c0796a = new C0796a(this.f52058c, continuation);
                c0796a.f52057b = obj;
                return c0796a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                User user = (User) this.f52057b;
                q30.b.f();
                if (this.f52056a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (user != null) {
                    this.f52058c.k();
                } else {
                    this.f52058c.i();
                }
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52054a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(u.this.app.getUser());
                C0796a c0796a = new C0796a(u.this, null);
                this.f52054a = 1;
                if (i70.i.j(gVarA, c0796a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: NotifyProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.NotifyProductsRepository$refreshProductInterest$1", f = "NotifyProductsRepository.kt", l = {R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52059a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Exception {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f52059a
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                l30.v.b(r11)     // Catch: java.lang.Exception -> L10
                r7 = r10
                goto L56
            L10:
                r0 = move-exception
                r11 = r0
                r7 = r10
                goto L86
            L15:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1d:
                l30.v.b(r11)
                na0.u r11 = na0.u.this
                i70.b0 r11 = na0.u.d(r11)
            L26:
                java.lang.Object r1 = r11.getValue()
                r3 = r1
                na0.z r3 = (na0.ProductInterestsState) r3
                r4 = 0
                na0.z r3 = na0.ProductInterestsState.b(r3, r4, r2, r2, r4)
                boolean r1 = r11.d(r1, r3)
                if (r1 == 0) goto L97
                na0.u r11 = na0.u.this
                java.util.concurrent.atomic.AtomicInteger r11 = na0.u.c(r11)
                r11.incrementAndGet()
                na0.u r11 = na0.u.this     // Catch: java.lang.Exception -> L83
                com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController r3 = na0.u.b(r11)     // Catch: java.lang.Exception -> L83
                r10.f52059a = r2     // Catch: java.lang.Exception -> L83
                r4 = 0
                r5 = 0
                r6 = 0
                r8 = 7
                r9 = 0
                r7 = r10
                java.lang.Object r11 = com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController.getAllProductInterests$default(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L77
                if (r11 != r0) goto L56
                return r0
            L56:
                na0.u r0 = na0.u.this     // Catch: java.lang.Exception -> L77
                com.ovolab.asw.consumer2.network.network.ResponseApi r11 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r11     // Catch: java.lang.Exception -> L77
                i70.b0 r1 = na0.u.d(r0)     // Catch: java.lang.Exception -> L77
                java.util.concurrent.atomic.AtomicInteger r0 = na0.u.c(r0)     // Catch: java.lang.Exception -> L77
                int r0 = r0.decrementAndGet()     // Catch: java.lang.Exception -> L77
                if (r0 == 0) goto L69
                goto L6a
            L69:
                r2 = 0
            L6a:
                java.lang.Object r11 = r11.getBody()     // Catch: java.lang.Exception -> L77
                java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Exception -> L77
                if (r11 != 0) goto L7a
                java.util.List r11 = kotlin.collections.u.n()     // Catch: java.lang.Exception -> L77
                goto L7a
            L77:
                r0 = move-exception
            L78:
                r11 = r0
                goto L86
            L7a:
                na0.z r0 = new na0.z     // Catch: java.lang.Exception -> L77
                r0.<init>(r11, r2)     // Catch: java.lang.Exception -> L77
                r1.setValue(r0)     // Catch: java.lang.Exception -> L77
                goto L93
            L83:
                r0 = move-exception
                r7 = r10
                goto L78
            L86:
                na0.u r0 = na0.u.this
                java.util.concurrent.atomic.AtomicInteger r0 = na0.u.c(r0)
                r0.decrementAndGet()
                boolean r0 = r11 instanceof java.util.concurrent.CancellationException
                if (r0 != 0) goto L96
            L93:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            L96:
                throw r11
            L97:
                r7 = r10
                goto L26
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.u.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: NotifyProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.NotifyProductsRepository", f = "NotifyProductsRepository.kt", l = {R.styleable.AppCompatTheme_panelMenuListWidth}, m = "setProductInterest", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f52061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f52062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f52063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f52064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f52065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f52066f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f52068h;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f52066f = obj;
            this.f52068h |= Integer.MIN_VALUE;
            return u.this.j(null, this);
        }
    }

    /* JADX INFO: compiled from: NotifyProductsRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.NotifyProductsRepository$startRefreshing$1", f = "NotifyProductsRepository.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52069a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return u.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f52069a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            u.this.h();
            return l30.j0.f45804a;
        }
    }

    public u(Context context, KVApp app2, ApiManager apiManager) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        this.context = context;
        this.app = app2;
        this.apiManager = apiManager;
        i70.b0<ProductInterestsState> b0VarA = r0.a(new ProductInterestsState(null, false, 3, null));
        this._productInterestsState = b0VarA;
        o0 o0VarA = f70.p0.a(e1.a().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.requestCounter = new AtomicInteger(0);
        this.productInterestsState = i70.i.b(b0VarA);
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductInterestsController f() {
        return this.apiManager.getProductInterestsController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        if (OAuthManagerExtKt.isLoggedUser(this.context)) {
            f70.k.d(this.coroutineScope, null, null, new b(null), 3, null);
        }
    }

    public final p0<ProductInterestsState> g() {
        return this.productInterestsState;
    }

    public final void i() {
        this._productInterestsState.setValue(new ProductInterestsState(null, false, 3, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof na0.u.c
            if (r0 == 0) goto L14
            r0 = r14
            na0.u$c r0 = (na0.u.c) r0
            int r1 = r0.f52068h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f52068h = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            na0.u$c r0 = new na0.u$c
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f52066f
            java.lang.Object r0 = q30.b.f()
            int r1 = r6.f52068h
            r9 = 0
            r10 = 0
            r11 = 1
            if (r1 == 0) goto L41
            if (r1 != r11) goto L39
            java.lang.Object r13 = r6.f52063c
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            java.lang.Object r13 = r6.f52062b
            na0.u r13 = (na0.u) r13
            java.lang.Object r0 = r6.f52061a
            java.lang.String r0 = (java.lang.String) r0
            l30.v.b(r14)
            goto L8b
        L39:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L41:
            l30.v.b(r14)
            android.content.Context r14 = r12.context
            boolean r14 = com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt.isLoggedUser(r14)
            if (r14 != 0) goto L51
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r13
        L51:
            i70.b0<na0.z> r14 = r12._productInterestsState
        L53:
            java.lang.Object r1 = r14.getValue()
            r2 = r1
            na0.z r2 = (na0.ProductInterestsState) r2
            na0.z r2 = na0.ProductInterestsState.b(r2, r9, r11, r11, r9)
            boolean r1 = r14.d(r1, r2)
            if (r1 == 0) goto L53
            com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController r1 = b(r12)
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r13)
            r6.f52061a = r14
            r6.f52062b = r12
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r6)
            r6.f52063c = r14
            r6.f52064d = r10
            r6.f52065e = r10
            r6.f52068h = r11
            r2 = 0
            r4 = 0
            r5 = 0
            r7 = 13
            r8 = 0
            r3 = r13
            java.lang.Object r14 = com.ovolab.asw.consumer2.network.network.controller.ProductInterestsController.setProductInterests$default(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r14 != r0) goto L8a
            return r0
        L8a:
            r13 = r12
        L8b:
            com.ovolab.asw.consumer2.network.network.ResponseApi r14 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r14
            boolean r14 = r14.isSuccessful()
            if (r14 == 0) goto L98
            r13.h()
            r10 = r11
            goto Lab
        L98:
            i70.b0<na0.z> r13 = r13._productInterestsState
        L9a:
            java.lang.Object r14 = r13.getValue()
            r0 = r14
            na0.z r0 = (na0.ProductInterestsState) r0
            na0.z r0 = na0.ProductInterestsState.b(r0, r9, r10, r11, r9)
            boolean r14 = r13.d(r14, r0)
            if (r14 == 0) goto L9a
        Lab:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r10)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.u.j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k() {
        if (OAuthManagerExtKt.isLoggedUser(this.context)) {
            b2 b2Var = this.refreshJob;
            if (b2Var == null || !(b2Var == null || b2Var.e())) {
                this.refreshJob = f70.k.d(this.coroutineScope, null, null, new d(null), 3, null);
            }
        }
    }
}
