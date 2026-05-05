package na0;

import android.content.Context;
import androidx.view.C1408o;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.controller.WishlistController;
import com.ovolab.asw.consumer2.network.network.ext.OAuthManagerExtKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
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

/* JADX INFO: compiled from: WishlistRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b\u001f\u0010 J(\u0010!\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020-0A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lna0/l0;", "", "Landroid/content/Context;", "context", "Lnl/kruidvat/customer/app/core/KVApp;", "app", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiManager", "Lna0/f;", "cartRepository", "<init>", "(Landroid/content/Context;Lnl/kruidvat/customer/app/core/KVApp;Lcom/ovolab/asw/consumer2/network/network/ApiManager;Lna0/f;)V", "Lkotlin/Function0;", "Ll30/j0;", "customOperations", "m", "(Lz30/a;)V", "t", "()V", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "index", "Lg80/c;", "listId", "", "isSponsored", "Ljd0/g;", "visualization", "u", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Lg80/c;ZLjd0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;ILg80/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "a", "Landroid/content/Context;", "b", "Lnl/kruidvat/customer/app/core/KVApp;", "c", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "d", "Lna0/f;", "Li70/b0;", "Lna0/n0;", "e", "Li70/b0;", "_wishlistState", "Lf70/o0;", "f", "Lf70/o0;", "coroutineScope", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "g", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "requestedFields", "Lf70/b2;", "h", "Lf70/b2;", "refreshJob", "Ljava/util/concurrent/atomic/AtomicInteger;", "i", "Ljava/util/concurrent/atomic/AtomicInteger;", "requestCounter", "Li70/p0;", "j", "Li70/p0;", "l", "()Li70/p0;", "wishlistState", "Lcom/ovolab/asw/consumer2/network/network/controller/WishlistController;", "k", "()Lcom/ovolab/asw/consumer2/network/network/controller/WishlistController;", "wishlistController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final KVApp app;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ApiManager apiManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<WishlistState> _wishlistState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private FieldsRequested requestedFields;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private b2 refreshJob;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final AtomicInteger requestCounter;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p0<WishlistState> wishlistState;

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository$1", f = "WishlistRepository.kt", l = {R.styleable.AppCompatTheme_checkboxStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51939a;

        /* JADX INFO: renamed from: na0.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WishlistRepository.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository$1$1", f = "WishlistRepository.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0795a extends kotlin.coroutines.jvm.internal.m implements z30.p<User, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f51941a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f51942b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l0 f51943c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0795a(l0 l0Var, Continuation<? super C0795a> continuation) {
                super(2, continuation);
                this.f51943c = l0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super l30.j0> continuation) {
                return ((C0795a) create(user, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0795a c0795a = new C0795a(this.f51943c, continuation);
                c0795a.f51942b = obj;
                return c0795a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                User user = (User) this.f51942b;
                q30.b.f();
                if (this.f51941a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                if (user != null) {
                    l0.n(this.f51943c, null, 1, null);
                } else {
                    this.f51943c.s();
                }
                return l30.j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return l0.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f51939a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarA = C1408o.a(l0.this.app.getUser());
                C0795a c0795a = new C0795a(l0.this, null);
                this.f51939a = 1;
                if (i70.i.j(gVarA, c0795a, this) == objF) {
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

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository$refreshWishlist$2", f = "WishlistRepository.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f51945b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f51947d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z30.a<l30.j0> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f51947d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return l0.this.new b(this.f51947d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                r13 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r13.f51945b
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r0 = r13.f51944a
                com.ovolab.asw.consumer2.network.services.FieldsRequested r0 = (com.ovolab.asw.consumer2.network.services.FieldsRequested) r0
                l30.v.b(r14)     // Catch: java.lang.Exception -> L14
                r7 = r13
                goto L68
            L14:
                r0 = move-exception
                r14 = r0
                r7 = r13
                goto La0
            L19:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L21:
                l30.v.b(r14)
                na0.l0 r14 = na0.l0.this
                com.ovolab.asw.consumer2.network.services.FieldsRequested r5 = na0.l0.g(r14)
                na0.l0 r14 = na0.l0.this
                i70.b0 r14 = na0.l0.i(r14)
            L30:
                java.lang.Object r1 = r14.getValue()
                r6 = r1
                na0.n0 r6 = (na0.WishlistState) r6
                r11 = 11
                r12 = 0
                r7 = 0
                r8 = 0
                r9 = 1
                r10 = 0
                na0.n0 r3 = na0.WishlistState.b(r6, r7, r8, r9, r10, r11, r12)
                boolean r1 = r14.d(r1, r3)
                if (r1 == 0) goto Lb1
                na0.l0 r14 = na0.l0.this
                java.util.concurrent.atomic.AtomicInteger r14 = na0.l0.f(r14)
                r14.incrementAndGet()
                na0.l0 r14 = na0.l0.this     // Catch: java.lang.Exception -> L9d
                com.ovolab.asw.consumer2.network.network.controller.WishlistController r3 = na0.l0.h(r14)     // Catch: java.lang.Exception -> L9d
                r13.f51944a = r5     // Catch: java.lang.Exception -> L9d
                r13.f51945b = r2     // Catch: java.lang.Exception -> L9d
                r4 = 0
                r6 = 0
                r8 = 5
                r9 = 0
                r7 = r13
                java.lang.Object r14 = com.ovolab.asw.consumer2.network.network.controller.WishlistController.getWishlist$default(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L9a
                if (r14 != r0) goto L67
                return r0
            L67:
                r0 = r5
            L68:
                na0.l0 r1 = na0.l0.this     // Catch: java.lang.Exception -> L9a
                z30.a<l30.j0> r3 = r7.f51947d     // Catch: java.lang.Exception -> L9a
                com.ovolab.asw.consumer2.network.network.ResponseApi r14 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r14     // Catch: java.lang.Exception -> L9a
                i70.b0 r4 = na0.l0.i(r1)     // Catch: java.lang.Exception -> L9a
                java.util.concurrent.atomic.AtomicInteger r1 = na0.l0.f(r1)     // Catch: java.lang.Exception -> L9a
                int r1 = r1.decrementAndGet()     // Catch: java.lang.Exception -> L9a
                if (r1 == 0) goto L7d
                goto L7e
            L7d:
                r2 = 0
            L7e:
                java.lang.Object r1 = r14.getBody()     // Catch: java.lang.Exception -> L9a
                com.ovolab.asw.consumer2.network.model.wishlist.Wishlist r1 = (com.ovolab.asw.consumer2.network.model.wishlist.Wishlist) r1     // Catch: java.lang.Exception -> L9a
                java.lang.String r5 = r14.getFormattedErrorBody()     // Catch: java.lang.Exception -> L9a
                na0.n0 r6 = new na0.n0     // Catch: java.lang.Exception -> L9a
                r6.<init>(r1, r5, r2, r0)     // Catch: java.lang.Exception -> L9a
                r4.setValue(r6)     // Catch: java.lang.Exception -> L9a
                boolean r14 = r14.isSuccessful()     // Catch: java.lang.Exception -> L9a
                if (r14 == 0) goto Lad
                r3.invoke()     // Catch: java.lang.Exception -> L9a
                goto Lad
            L9a:
                r0 = move-exception
            L9b:
                r14 = r0
                goto La0
            L9d:
                r0 = move-exception
                r7 = r13
                goto L9b
            La0:
                na0.l0 r0 = na0.l0.this
                java.util.concurrent.atomic.AtomicInteger r0 = na0.l0.f(r0)
                r0.decrementAndGet()
                boolean r0 = r14 instanceof java.util.concurrent.CancellationException
                if (r0 != 0) goto Lb0
            Lad:
                l30.j0 r14 = l30.j0.f45804a
                return r14
            Lb0:
                throw r14
            Lb1:
                r7 = r13
                goto L30
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.l0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository", f = "WishlistRepository.kt", l = {103}, m = "removeAll", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f51950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f51951d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f51952e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f51953f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f51954g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f51955h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f51956i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f51957j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f51958k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f51959l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f51960m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f51961n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f51963p;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51961n = obj;
            this.f51963p |= Integer.MIN_VALUE;
            return l0.this.p(this);
        }
    }

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository", f = "WishlistRepository.kt", l = {175}, m = "removeWishlistEntry", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f51966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f51967d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f51968e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f51969f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f51970g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f51971h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f51972i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f51973j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f51975l;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51973j = obj;
            this.f51975l |= Integer.MIN_VALUE;
            return l0.this.q(null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository$startRefreshing$1", f = "WishlistRepository.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51976a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return l0.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f51976a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            l0.n(l0.this, null, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: WishlistRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.WishlistRepository", f = "WishlistRepository.kt", l = {127, 141}, m = "toggleWishlist", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f51978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f51979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f51980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f51981d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f51982e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f51983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f51984g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f51985h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f51986i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f51987j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f51988k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f51989l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f51990m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f51992o;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f51990m = obj;
            this.f51992o |= Integer.MIN_VALUE;
            return l0.this.u(null, null, null, false, null, this);
        }
    }

    public l0(Context context, KVApp app2, ApiManager apiManager, na0.f cartRepository) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(app2, "app");
        kotlin.jvm.internal.s.i(apiManager, "apiManager");
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        this.context = context;
        this.app = app2;
        this.apiManager = apiManager;
        this.cartRepository = cartRepository;
        i70.b0<WishlistState> b0VarA = r0.a(new WishlistState(null, null, false, null, 15, null));
        this._wishlistState = b0VarA;
        o0 o0VarA = f70.p0.a(e1.a().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.requestedFields = FieldsRequested.FULL;
        this.requestCounter = new AtomicInteger(0);
        this.wishlistState = i70.i.b(b0VarA);
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WishlistController k() {
        return this.apiManager.getWishlistController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(z30.a<l30.j0> customOperations) {
        if (OAuthManagerExtKt.isLoggedUser(this.context)) {
            f70.k.d(this.coroutineScope, null, null, new b(customOperations, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void n(l0 l0Var, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = new z30.a() { // from class: na0.h0
                @Override // z30.a
                public final Object invoke() {
                    return l0.o();
                }
            };
        }
        l0Var.m(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(Product product, int i11, g80.c cVar) {
        e90.a.f25306a.a(new v80.f(product, Integer.valueOf(i11 + 1), cVar, null, null, 24, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(Product product, Integer num, g80.c cVar, jd0.g gVar, boolean z11) {
        e90.a.f25306a.a(new v80.b(product, num != null ? Integer.valueOf(num.intValue() + 1) : null, cVar, gVar, Boolean.valueOf(z11)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(Product product, Integer num, g80.c cVar, jd0.g gVar, boolean z11) {
        e90.a.f25306a.a(new v80.f(product, num != null ? Integer.valueOf(num.intValue() + 1) : null, cVar, gVar, Boolean.valueOf(z11)));
        return l30.j0.f45804a;
    }

    public final p0<WishlistState> l() {
        return this.wishlistState;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e7 -> B:12:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(kotlin.coroutines.Continuation<? super l30.j0> r22) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.l0.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(final com.ovolab.asw.consumer2.network.model.product.Product r18, final int r19, final g80.c r20, kotlin.coroutines.Continuation<? super l30.j0> r21) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.l0.q(com.ovolab.asw.consumer2.network.model.product.Product, int, g80.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void s() {
        this._wishlistState.setValue(new WishlistState(null, null, false, null, 15, null));
    }

    public final void t() {
        if (OAuthManagerExtKt.isLoggedUser(this.context)) {
            b2 b2Var = this.refreshJob;
            if (b2Var == null || !(b2Var == null || b2Var.e())) {
                this.refreshJob = f70.k.d(this.coroutineScope, null, null, new e(null), 3, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(final com.ovolab.asw.consumer2.network.model.product.Product r22, final java.lang.Integer r23, final g80.c r24, final boolean r25, final jd0.g r26, kotlin.coroutines.Continuation<? super java.lang.Boolean> r27) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.l0.u(com.ovolab.asw.consumer2.network.model.product.Product, java.lang.Integer, g80.c, boolean, jd0.g, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
