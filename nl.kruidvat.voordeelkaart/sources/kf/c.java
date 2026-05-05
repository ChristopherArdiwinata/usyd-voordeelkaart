package kf;

import com.adyen.checkout.components.core.internal.data.model.StatusRequest;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.threeds2.R;
import f70.k0;
import f70.o0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import sf.b;
import x60.r;
import y60.b;
import y60.w;
import z30.p;

/* JADX INFO: compiled from: StatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001\u001cB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0004H\u0082@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00182\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006,"}, d2 = {"Lkf/c;", "Lkf/h;", "Lkf/i;", "statusService", "", "clientKey", "Ly60/w;", "timeSource", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Lkf/i;Ljava/lang/String;Ly60/w;Lf70/k0;)V", "paymentData", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "h", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly60/v;", "startTime", "", "maxPollingDuration", "", "i", "(Ly60/v;J)Z", "Li70/g;", "b", "(Ljava/lang/String;J)Li70/g;", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "Lkf/i;", "Ljava/lang/String;", "c", "Ly60/w;", "d", "Lf70/k0;", "e", "J", "delay", "Lh70/g;", "f", "Lh70/g;", "refreshFlow", "g", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements kf.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f44437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f44438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f44439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f44440k;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i statusService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String clientKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final w timeSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long delay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final h70.g<String> refreshFlow;

    /* JADX INFO: compiled from: StatusRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository", f = "StatusRepository.kt", l = {107}, m = "fetchStatus-gIAlu-s")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f44447a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f44449c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f44447a = obj;
            this.f44449c |= Integer.MIN_VALUE;
            Object objH = c.this.h(null, this);
            return objH == q30.b.f() ? objH : u.a(objH);
        }
    }

    /* JADX INFO: renamed from: kf.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StatusRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$fetchStatus$2", f = "StatusRepository.kt", l = {109}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "<anonymous>", "(Lf70/o0;)Ll30/u;"}, k = 3, mv = {1, 9, 0})
    static final class C0632c extends m implements p<o0, Continuation<? super u<? extends StatusResponse>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f44451b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f44453d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0632c(String str, Continuation<? super C0632c> continuation) {
            super(2, continuation);
            this.f44453d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0632c c0632c = c.this.new C0632c(this.f44453d, continuation);
            c0632c.f44451b = obj;
            return c0632c;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(o0 o0Var, Continuation<? super u<StatusResponse>> continuation) {
            return ((C0632c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objF = q30.b.f();
            int i11 = this.f44450a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    c cVar = c.this;
                    String str = this.f44453d;
                    u.Companion companion = u.INSTANCE;
                    i iVar = cVar.statusService;
                    String str2 = cVar.clientKey;
                    StatusRequest statusRequest = new StatusRequest(str);
                    this.f44450a = 1;
                    obj = iVar.a(str2, statusRequest, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                objB = u.b((StatusResponse) obj);
            } catch (CancellationException e11) {
                throw e11;
            } catch (Throwable th2) {
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(v.a(th2));
            }
            return u.a(objB);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Continuation<? super u<? extends StatusResponse>> continuation) {
            return invoke2(o0Var, (Continuation<? super u<StatusResponse>>) continuation);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements i70.g<u<? extends StatusResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f44454a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f44455a;

            /* JADX INFO: renamed from: kf.c$d$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$$inlined$filterNot$1$2", f = "StatusRepository.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0633a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f44456a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f44457b;

                public C0633a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f44456a = obj;
                    this.f44457b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f44455a = hVar;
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
                    boolean r0 = r6 instanceof kf.c.d.a.C0633a
                    if (r0 == 0) goto L13
                    r0 = r6
                    kf.c$d$a$a r0 = (kf.c.d.a.C0633a) r0
                    int r1 = r0.f44457b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f44457b = r1
                    goto L18
                L13:
                    kf.c$d$a$a r0 = new kf.c$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f44456a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f44457b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L4e
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f44455a
                    r2 = r5
                    l30.u r2 = (l30.u) r2
                    java.lang.Object r2 = r2.getValue()
                    java.lang.Throwable r2 = l30.u.e(r2)
                    boolean r2 = r2 instanceof java.net.UnknownHostException
                    if (r2 != 0) goto L4e
                    r0.f44457b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4e
                    return r1
                L4e:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kf.c.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(i70.g gVar) {
            this.f44454a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super u<? extends StatusResponse>> hVar, Continuation continuation) {
            Object objCollect = this.f44454a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements i70.g<u<? extends StatusResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f44459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f44460b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f44461a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f44462b;

            /* JADX INFO: renamed from: kf.c$e$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$$inlined$map$1$2", f = "StatusRepository.kt", l = {R.styleable.AppCompatTheme_colorBackgroundFloating, 50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0634a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f44463a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f44464b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f44465c;

                public C0634a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f44463a = obj;
                    this.f44464b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar, c cVar) {
                this.f44461a = hVar;
                this.f44462b = cVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof kf.c.e.a.C0634a
                    if (r0 == 0) goto L13
                    r0 = r8
                    kf.c$e$a$a r0 = (kf.c.e.a.C0634a) r0
                    int r1 = r0.f44464b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f44464b = r1
                    goto L18
                L13:
                    kf.c$e$a$a r0 = new kf.c$e$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f44463a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f44464b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L42
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    l30.v.b(r8)
                    goto L69
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.f44465c
                    i70.h r7 = (i70.h) r7
                    l30.v.b(r8)
                    l30.u r8 = (l30.u) r8
                    java.lang.Object r8 = r8.getValue()
                    goto L59
                L42:
                    l30.v.b(r8)
                    i70.h r8 = r6.f44461a
                    java.lang.String r7 = (java.lang.String) r7
                    kf.c r2 = r6.f44462b
                    r0.f44465c = r8
                    r0.f44464b = r4
                    java.lang.Object r7 = kf.c.c(r2, r7, r0)
                    if (r7 != r1) goto L56
                    goto L68
                L56:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L59:
                    l30.u r8 = l30.u.a(r8)
                    r2 = 0
                    r0.f44465c = r2
                    r0.f44464b = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L69
                L68:
                    return r1
                L69:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: kf.c.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(i70.g gVar, c cVar) {
            this.f44459a = gVar;
            this.f44460b = cVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super u<? extends StatusResponse>> hVar, Continuation continuation) {
            Object objCollect = this.f44459a.collect(new a(hVar, this.f44460b), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Emitters.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$$inlined$transform$1", f = "StatusRepository.kt", l = {36}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Li70/h;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {1, 9, 0})
    public static final class f extends m implements p<i70.h<? super u<? extends StatusResponse>>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f44468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i70.g f44469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f44470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y60.v f44471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f44472f;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h<u<? extends StatusResponse>> f44473a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f44474b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ y60.v f44475c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f44476d;

            /* JADX INFO: renamed from: kf.c$f$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$$inlined$transform$1$1", f = "StatusRepository.kt", l = {39, R.styleable.AppCompatTheme_dialogTheme}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0635a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f44477a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f44478b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f44480d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f44481e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f44482f;

                public C0635a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f44477a = obj;
                    this.f44478b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar, c cVar, y60.v vVar, long j11) {
                this.f44474b = cVar;
                this.f44475c = vVar;
                this.f44476d = j11;
                this.f44473a = hVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:35:0x00f6, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L36;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r10, kotlin.coroutines.Continuation<? super l30.j0> r11) {
                /*
                    Method dump skipped, instruction units count: 259
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: kf.c.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(i70.g gVar, Continuation continuation, c cVar, y60.v vVar, long j11) {
            super(2, continuation);
            this.f44469c = gVar;
            this.f44470d = cVar;
            this.f44471e = vVar;
            this.f44472f = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f44469c, continuation, this.f44470d, this.f44471e, this.f44472f);
            fVar.f44468b = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super u<? extends StatusResponse>> hVar, Continuation<? super j0> continuation) {
            return ((f) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f44467a;
            if (i11 == 0) {
                v.b(obj);
                i70.h hVar = (i70.h) this.f44468b;
                i70.g gVar = this.f44469c;
                a aVar = new a(hVar, this.f44470d, this.f44471e, this.f44472f);
                this.f44467a = 1;
                if (gVar.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StatusRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$4", f = "StatusRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "it", "Ll30/j0;", "<anonymous>", "(Ll30/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends m implements p<u<? extends StatusResponse>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44484b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = c.this.new g(continuation);
            gVar.f44484b = obj;
            return gVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u<? extends StatusResponse> uVar, Continuation<? super j0> continuation) {
            return invoke(uVar.getValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f44483a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Object value = ((u) this.f44484b).getValue();
            c cVar = c.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = cVar.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                String str = "CO." + name;
                sf.b bVarA = companion.a();
                if (u.g(value)) {
                    value = null;
                }
                StatusResponse statusResponse = (StatusResponse) value;
                bVarA.a(aVar, str, "Emitting status: " + (statusResponse != null ? statusResponse.getResultCode() : null), null);
            }
            return j0.f45804a;
        }

        public final Object invoke(Object obj, Continuation<? super j0> continuation) {
            return ((g) create(u.a(obj), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: StatusRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.data.api.DefaultStatusRepository$poll$pollingFlow$1", f = "StatusRepository.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator, R.styleable.AppCompatTheme_imageButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends m implements p<i70.h<? super String>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f44487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f44488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f44489d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, c cVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f44488c = str;
            this.f44489d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f44488c, this.f44489d, continuation);
            hVar.f44487b = obj;
            return hVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super String> hVar, Continuation<? super j0> continuation) {
            return ((h) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (f70.y0.b(r4, r6) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f44486a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.f44487b
                i70.h r1 = (i70.h) r1
                l30.v.b(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                java.lang.Object r1 = r6.f44487b
                i70.h r1 = (i70.h) r1
                l30.v.b(r7)
                goto L46
            L27:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f44487b
                i70.h r7 = (i70.h) r7
            L2e:
                p30.h r1 = r6.getContext()
                boolean r1 = f70.d2.n(r1)
                if (r1 == 0) goto L57
                java.lang.String r1 = r6.f44488c
                r6.f44487b = r7
                r6.f44486a = r3
                java.lang.Object r1 = r7.emit(r1, r6)
                if (r1 != r0) goto L45
                goto L56
            L45:
                r1 = r7
            L46:
                kf.c r7 = r6.f44489d
                long r4 = kf.c.e(r7)
                r6.f44487b = r1
                r6.f44486a = r2
                java.lang.Object r7 = f70.y0.b(r4, r6)
                if (r7 != r0) goto L15
            L56:
                return r0
            L57:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kf.c.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        b.Companion companion = y60.b.INSTANCE;
        y60.e eVar = y60.e.SECONDS;
        f44437h = y60.b.w(y60.d.C(2, eVar));
        f44438i = y60.b.w(y60.d.C(10, eVar));
        f44439j = y60.b.w(y60.d.C(60, eVar));
        f44440k = y60.b.w(y60.d.C(100, y60.e.MILLISECONDS));
    }

    public c(i statusService, String clientKey, w timeSource, k0 coroutineDispatcher) {
        s.i(statusService, "statusService");
        s.i(clientKey, "clientKey");
        s.i(timeSource, "timeSource");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.statusService = statusService;
        this.clientKey = clientKey;
        this.timeSource = timeSource;
        this.coroutineDispatcher = coroutineDispatcher;
        this.refreshFlow = pf.c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r6, kotlin.coroutines.Continuation<? super l30.u<com.adyen.checkout.components.core.internal.data.model.StatusResponse>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kf.c.b
            if (r0 == 0) goto L13
            r0 = r7
            kf.c$b r0 = (kf.c.b) r0
            int r1 = r0.f44449c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44449c = r1
            goto L18
        L13:
            kf.c$b r0 = new kf.c$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f44447a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f44449c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            l30.v.b(r7)
            f70.k0 r7 = r5.coroutineDispatcher
            kf.c$c r2 = new kf.c$c
            r4 = 0
            r2.<init>(r6, r4)
            r0.f44449c = r3
            java.lang.Object r7 = f70.i.g(r7, r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            l30.u r7 = (l30.u) r7
            java.lang.Object r6 = r7.getValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kf.c.h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(y60.v startTime, long maxPollingDuration) {
        long jW = y60.b.w(startTime.a());
        if (jW <= f44439j) {
            this.delay = f44437h;
            return true;
        }
        if (jW > maxPollingDuration) {
            return false;
        }
        this.delay = f44438i;
        return true;
    }

    @Override // kf.h
    public void a(String paymentData) {
        s.i(paymentData, "paymentData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = c.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "refreshStatus", null);
        }
        this.refreshFlow.a(paymentData);
    }

    @Override // kf.h
    public i70.g<u<StatusResponse>> b(String paymentData, long maxPollingDuration) {
        s.i(paymentData, "paymentData");
        y60.v vVarA = this.timeSource.a();
        i(vVarA, maxPollingDuration);
        return i70.i.P(i70.i.F(new f(new d(new e(i70.i.p(i70.i.N(i70.i.F(new h(paymentData, this, null)), i70.i.S(this.refreshFlow)), f44440k), this)), null, this, vVarA, maxPollingDuration)), new g(null));
    }

    public /* synthetic */ c(i iVar, String str, w wVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, str, (i11 & 4) != 0 ? w.a.f90095a : wVar, (i11 & 8) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
