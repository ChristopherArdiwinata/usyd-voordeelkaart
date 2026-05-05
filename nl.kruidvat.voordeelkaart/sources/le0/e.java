package le0;

import android.app.Application;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.ComponentController;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.configuration.CriteoConfiguration;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.w2;
import i70.g;
import i70.h;
import i70.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.utils.ConnectionUiState;
import nl.kruidvat.customer.utils.n;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: CriteoUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lle0/e;", "", "Landroid/app/Application;", "application", "Lcom/ovolab/criteo/ASWCriteo;", "aswCriteo", "Lnl/kruidvat/customer/utils/n;", "connectivityHandler", "<init>", "(Landroid/app/Application;Lcom/ovolab/criteo/ASWCriteo;Lnl/kruidvat/customer/utils/n;)V", "", "l", "()Z", "Ll30/j0;", "k", "()V", "Lcom/ovolab/criteo/model/CriteoDeliveryResponse;", "criteoDeliverResponse", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "j", "(Lcom/ovolab/criteo/model/CriteoDeliveryResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/app/Application;", "b", "Lcom/ovolab/criteo/ASWCriteo;", "c", "Lnl/kruidvat/customer/utils/n;", "Lf70/o0;", "d", "Lf70/o0;", "coroutineScope", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "e", "Lcom/ovolab/asw/consumer2/network/network/controller/ComponentController;", "componentController", "Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "i", "()Lcom/ovolab/asw/consumer2/network/network/controller/ProductController;", "productController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ASWCriteo aswCriteo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n connectivityHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ComponentController componentController;

    /* JADX INFO: compiled from: CriteoUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase$4", f = "CriteoUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState$Result;", "<unused var>", "Lnl/kruidvat/customer/utils/m;", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState$Result;Lnl/kruidvat/customer/utils/m;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements q<UserState.Result, ConnectionUiState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f48111a;

        a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(UserState.Result result, ConnectionUiState connectionUiState, Continuation<? super j0> continuation) {
            return e.this.new a(continuation).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f48111a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e.this.k();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CriteoUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase", f = "CriteoUseCase.kt", l = {163}, m = "getProductsDetails", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f48114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f48115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f48116d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f48118f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f48116d = obj;
            this.f48118f |= Integer.MIN_VALUE;
            return e.this.j(null, this);
        }
    }

    /* JADX INFO: compiled from: CriteoUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase$initCriteo$1", f = "CriteoUseCase.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle, R.styleable.AppCompatTheme_windowActionBar}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f48119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f48120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f48121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f48122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f48123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f48124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f48125g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f48126h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f48127i;

        /* JADX INFO: compiled from: CriteoUseCase.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase$initCriteo$1$2", f = "CriteoUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "isStarted", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<Boolean, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f48129a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f48130b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f48131c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f48132d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f48133e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f48134f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f48135g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f48136h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, String str, String str2, String str3, boolean z11, String str4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f48131c = eVar;
                this.f48132d = str;
                this.f48133e = str2;
                this.f48134f = str3;
                this.f48135g = z11;
                this.f48136h = str4;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f48131c, this.f48132d, this.f48133e, this.f48134f, this.f48135g, this.f48136h, continuation);
                aVar.f48130b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super j0> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                boolean z11 = this.f48130b;
                q30.b.f();
                if (this.f48129a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                if (!z11) {
                    return j0.f45804a;
                }
                boolean zF = pe0.b.f61408a.f(pe0.c.Criteo);
                this.f48131c.aswCriteo.init(this.f48131c.application, new CriteoConfiguration(this.f48132d, KVUtils.e(), zF, false, this.f48133e, this.f48134f, this.f48135g, this.f48136h, aa0.f.f1293a.e(), 8, null));
                lk0.a.INSTANCE.a("Criteo init with permission: " + zF, new Object[0]);
                return j0.f45804a;
            }

            public final Object invoke(boolean z11, Continuation<? super j0> continuation) {
                return ((a) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return e.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:80:0x01d9, code lost:
        
            if (i70.i.j(r12, r3, r13) != r0) goto L83;
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01dc  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 491
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: le0.e.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements g<ConnectionUiState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f48137a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f48138a;

            /* JADX INFO: renamed from: le0.e$d$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase$special$$inlined$filter$1$2", f = "CriteoUseCase.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0703a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f48139a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f48140b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f48141c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f48142d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f48144f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f48145g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f48146h;

                public C0703a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f48139a = obj;
                    this.f48140b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.f48138a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof le0.e.d.a.C0703a
                    if (r0 == 0) goto L13
                    r0 = r7
                    le0.e$d$a$a r0 = (le0.e.d.a.C0703a) r0
                    int r1 = r0.f48140b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f48140b = r1
                    goto L18
                L13:
                    le0.e$d$a$a r0 = new le0.e$d$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f48139a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f48140b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r6 = r0.f48145g
                    i70.h r6 = (i70.h) r6
                    java.lang.Object r6 = r0.f48142d
                    le0.e$d$a$a r6 = (le0.e.d.a.C0703a) r6
                    l30.v.b(r7)
                    goto L71
                L31:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L39:
                    l30.v.b(r7)
                    i70.h r7 = r5.f48138a
                    r2 = r6
                    nl.kruidvat.customer.utils.m r2 = (nl.kruidvat.customer.utils.ConnectionUiState) r2
                    java.lang.String r2 = r2.getConnectionState()
                    java.lang.String r4 = "CONNECTED"
                    boolean r2 = kotlin.jvm.internal.s.e(r2, r4)
                    if (r2 == 0) goto L71
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f48141c = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f48142d = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f48144f = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r7)
                    r0.f48145g = r2
                    r2 = 0
                    r0.f48146h = r2
                    r0.f48140b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L71
                    return r1
                L71:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: le0.e.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(g gVar) {
            this.f48137a = gVar;
        }

        @Override // i70.g
        public Object collect(h<? super ConnectionUiState> hVar, Continuation continuation) {
            Object objCollect = this.f48137a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: le0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0704e implements g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f48147a;

        /* JADX INFO: renamed from: le0.e$e$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f48148a;

            /* JADX INFO: renamed from: le0.e$e$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.criteo.CriteoUseCase$special$$inlined$filterIsInstance$1$2", f = "CriteoUseCase.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0705a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f48149a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f48150b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f48151c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f48152d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f48154f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                Object f48155g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f48156h;

                public C0705a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f48149a = obj;
                    this.f48150b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.f48148a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof le0.e.C0704e.a.C0705a
                    if (r0 == 0) goto L13
                    r0 = r6
                    le0.e$e$a$a r0 = (le0.e.C0704e.a.C0705a) r0
                    int r1 = r0.f48150b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f48150b = r1
                    goto L18
                L13:
                    le0.e$e$a$a r0 = new le0.e$e$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f48149a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f48150b
                    r3 = 1
                    if (r2 == 0) goto L39
                    if (r2 != r3) goto L31
                    java.lang.Object r5 = r0.f48155g
                    i70.h r5 = (i70.h) r5
                    java.lang.Object r5 = r0.f48152d
                    le0.e$e$a$a r5 = (le0.e.C0704e.a.C0705a) r5
                    l30.v.b(r6)
                    goto L66
                L31:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L39:
                    l30.v.b(r6)
                    i70.h r6 = r4.f48148a
                    boolean r2 = r5 instanceof com.ovolab.asw.consumer2.UserState.Result
                    if (r2 == 0) goto L66
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                    r0.f48151c = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                    r0.f48152d = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                    r0.f48154f = r2
                    java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                    r0.f48155g = r2
                    r2 = 0
                    r0.f48156h = r2
                    r0.f48150b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L66
                    return r1
                L66:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: le0.e.C0704e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0704e(g gVar) {
            this.f48147a = gVar;
        }

        @Override // i70.g
        public Object collect(h<? super Object> hVar, Continuation continuation) {
            Object objCollect = this.f48147a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    public e(Application application, ASWCriteo aswCriteo, n connectivityHandler) {
        s.i(application, "application");
        s.i(aswCriteo, "aswCriteo");
        s.i(connectivityHandler, "connectivityHandler");
        this.application = application;
        this.aswCriteo = aswCriteo;
        this.connectivityHandler = connectivityHandler;
        o0 o0VarA = p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.componentController = KVApp.INSTANCE.getApis().getComponentController();
        i.K(i.m(i.r(new C0704e(UserRepository.INSTANCE.getUserState()), new p() { // from class: le0.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(e.c((UserState.Result) obj, (UserState.Result) obj2));
            }
        }), i.r(new d(connectivityHandler.d()), new p() { // from class: le0.d
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(e.d((ConnectionUiState) obj, (ConnectionUiState) obj2));
            }
        }), new a(null)), o0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(UserState.Result old, UserState.Result result) {
        s.i(old, "old");
        s.i(result, "new");
        User user = old.getUser();
        String customerId = user != null ? user.getCustomerId() : null;
        User user2 = result.getUser();
        return s.e(customerId, user2 != null ? user2.getCustomerId() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(ConnectionUiState old, ConnectionUiState connectionUiState) {
        s.i(old, "old");
        s.i(connectionUiState, "new");
        return s.e(old.getConnectionState(), connectionUiState.getConnectionState());
    }

    private final ProductController i() {
        return KVApp.INSTANCE.getApis().getProductController();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(com.ovolab.criteo.model.CriteoDeliveryResponse r14, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.asw.consumer2.network.model.product.Product>> r15) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: le0.e.j(com.ovolab.criteo.model.CriteoDeliveryResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k() {
        if (s.e(this.connectivityHandler.d().getValue().getConnectionState(), "DISCONNECTED")) {
            return;
        }
        k.d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    public final boolean l() {
        return this.aswCriteo.isInitialized();
    }
}
