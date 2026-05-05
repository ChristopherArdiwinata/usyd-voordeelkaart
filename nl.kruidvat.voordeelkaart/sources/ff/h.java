package ff;

import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.k0;
import f70.o0;
import ff.g;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;
import of.AnalyticsParams;
import sf.b;
import x60.r;
import y60.b;
import z30.p;

/* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 42\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0016\u0010*\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lff/h;", "Lff/b;", "Lgf/a;", "analyticsRepository", "Lof/b;", "analyticsParams", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Lgf/a;Lof/b;Lf70/k0;)V", "Ll30/j0;", "l", "()V", "m", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "()Z", "", "owner", "Lf70/o0;", "coroutineScope", "d", "(Ljava/lang/Object;Lf70/o0;)V", "Lff/a;", "event", "b", "(Lff/a;)V", "", "a", "()Ljava/lang/String;", "c", "(Ljava/lang/Object;)V", "Lgf/a;", "Lof/b;", "Lf70/k0;", "Lff/g;", "Lff/g;", "checkoutAttemptIdState", "e", "Z", "isInitialized", "f", "Lf70/o0;", "Lf70/b2;", "g", "Lf70/b2;", "timerJob", "h", "Ljava/lang/String;", "ownerReference", "i", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements ff.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f30301j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final gf.a analyticsRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AnalyticsParams analyticsParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private g checkoutAttemptIdState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isInitialized;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private o0 coroutineScope;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b2 timerJob;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String ownerReference;

    /* JADX INFO: renamed from: ff.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lff/h$a;", "", "<init>", "()V", "", "DISPATCH_INTERVAL_MILLIS", "J", "a", "()J", "getDISPATCH_INTERVAL_MILLIS$components_core_release$annotations", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return h.f30301j;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.analytics.DefaultAnalyticsManager$initialize$2", f = "DefaultAnalyticsManager.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f30311b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = h.this.new b(continuation);
            bVar.f30311b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var;
            Throwable th2;
            Object objB;
            g available;
            Object objF = q30.b.f();
            int i11 = this.f30310a;
            try {
                if (i11 == 0) {
                    v.b(obj);
                    o0 o0Var2 = (o0) this.f30311b;
                    h hVar = h.this;
                    try {
                        u.Companion companion = u.INSTANCE;
                        gf.a aVar = hVar.analyticsRepository;
                        this.f30311b = o0Var2;
                        this.f30310a = 1;
                        Object objB2 = aVar.b(this);
                        if (objB2 == objF) {
                            return objF;
                        }
                        o0Var = o0Var2;
                        obj = objB2;
                    } catch (Throwable th3) {
                        o0Var = o0Var2;
                        th2 = th3;
                        u.Companion companion2 = u.INSTANCE;
                        objB = u.b(v.a(th2));
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o0Var = (o0) this.f30311b;
                    try {
                        v.b(obj);
                    } catch (Throwable th4) {
                        th2 = th4;
                        u.Companion companion22 = u.INSTANCE;
                        objB = u.b(v.a(th2));
                    }
                }
                objB = u.b((String) obj);
                h hVar2 = h.this;
                Throwable thE = u.e(objB);
                if (thE == null) {
                    String str = (String) objB;
                    if (str != null) {
                        available = new g.Available(str);
                        hVar2.l();
                    } else {
                        available = g.b.f30298a;
                    }
                    hVar2.checkoutAttemptIdState = available;
                } else {
                    sf.a aVar2 = sf.a.WARN;
                    b.Companion companion3 = sf.b.INSTANCE;
                    if (companion3.a().b(aVar2)) {
                        String name = o0Var.getClass().getName();
                        s.f(name);
                        String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                        if (strC1.length() != 0) {
                            name = r.I0(strC1, "Kt");
                        }
                        companion3.a().a(aVar2, "CO." + name, "Failed to fetch checkoutAttemptId.", thE);
                    }
                    hVar2.checkoutAttemptIdState = g.b.f30298a;
                }
                return j0.f45804a;
            } catch (CancellationException e11) {
                throw e11;
            }
        }
    }

    /* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.analytics.DefaultAnalyticsManager", f = "DefaultAnalyticsManager.kt", l = {R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "sendEvents")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f30314b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30316d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f30314b = obj;
            this.f30316d |= Integer.MIN_VALUE;
            return h.this.k(this);
        }
    }

    /* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.analytics.DefaultAnalyticsManager$startTimer$2", f = "DefaultAnalyticsManager.kt", l = {R.styleable.AppCompatTheme_spinnerStyle, 101}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f30318b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = h.this.new d(continuation);
            dVar.f30318b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r7.k(r6) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0050 -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f30317a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.f30318b
                f70.o0 r1 = (f70.o0) r1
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
                java.lang.Object r1 = r6.f30318b
                f70.o0 r1 = (f70.o0) r1
                l30.v.b(r7)
                goto L46
            L27:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f30318b
                f70.o0 r7 = (f70.o0) r7
            L2e:
                boolean r1 = f70.p0.h(r7)
                if (r1 == 0) goto L53
                ff.h$a r1 = ff.h.INSTANCE
                long r4 = r1.a()
                r6.f30318b = r7
                r6.f30317a = r3
                java.lang.Object r1 = f70.y0.b(r4, r6)
                if (r1 != r0) goto L45
                goto L52
            L45:
                r1 = r7
            L46:
                ff.h r7 = ff.h.this
                r6.f30318b = r1
                r6.f30317a = r2
                java.lang.Object r7 = ff.h.g(r7, r6)
                if (r7 != r0) goto L15
            L52:
                return r0
            L53:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ff.h.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: DefaultAnalyticsManager.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.components.core.internal.analytics.DefaultAnalyticsManager$trackEvent$2", f = "DefaultAnalyticsManager.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeight, R.styleable.AppCompatTheme_listPreferredItemPaddingEnd}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f30321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f30322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f30323d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f30325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f30325f = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = h.this.new e(this.f30325f, continuation);
            eVar.f30323d = obj;
            return eVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ff.h.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        b.Companion companion = y60.b.INSTANCE;
        f30301j = y60.b.w(y60.d.C(10, y60.e.SECONDS));
    }

    public h(gf.a analyticsRepository, AnalyticsParams analyticsParams, k0 coroutineDispatcher) {
        s.i(analyticsRepository, "analyticsRepository");
        s.i(analyticsParams, "analyticsParams");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        this.analyticsRepository = analyticsRepository;
        this.analyticsParams = analyticsParams;
        this.coroutineDispatcher = coroutineDispatcher;
        this.checkoutAttemptIdState = g.c.f30299a;
    }

    private final boolean j() {
        return this.analyticsParams.getLevel().getPriority() <= of.d.INITIAL.getPriority();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(kotlin.coroutines.Continuation<? super l30.j0> r11) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ff.h.k(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        m();
        o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            this.timerJob = o0Var != null ? k.d(o0Var, this.coroutineDispatcher, null, new d(null), 2, null) : null;
            return;
        }
        sf.a aVar = sf.a.WARN;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = h.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Coroutine scope is null.", null);
        }
    }

    private final void m() {
        b2 b2Var = this.timerJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
    }

    @Override // ff.b
    public String a() {
        g gVar = this.checkoutAttemptIdState;
        if (gVar instanceof g.Available) {
            return ((g.Available) gVar).getCheckoutAttemptId();
        }
        if (s.e(gVar, g.b.f30298a)) {
            return "fetch-checkoutAttemptId-failed";
        }
        if (s.e(gVar, g.c.f30299a)) {
            return "checkoutAttemptId-not-fetched";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // ff.b
    public void b(a event) {
        s.i(event, "event");
        if (j()) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = h.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Not allowed to track events, ignoring.", null);
                return;
            }
            return;
        }
        o0 o0Var = this.coroutineScope;
        if (o0Var == null || k.d(o0Var, this.coroutineDispatcher, null, new e(event, null), 2, null) == null) {
            sf.a aVar2 = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = h.class.getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                companion2.a().a(aVar2, "CO." + name2, "Coroutine scope is null. Tracking event failed.", null);
            }
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // ff.b
    public void c(Object owner) {
        s.i(owner, "owner");
        if (!s.e(this.ownerReference, kotlin.jvm.internal.o0.c(owner.getClass()).t())) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = h.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Clear called by not the original owner, ignoring.", null);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.DEBUG;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = h.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "Clearing analytics manager", null);
        }
        this.coroutineScope = null;
        this.checkoutAttemptIdState = g.c.f30299a;
        this.ownerReference = null;
        this.isInitialized = false;
        m();
        this.timerJob = null;
    }

    @Override // ff.b
    public void d(Object owner, o0 coroutineScope) {
        s.i(owner, "owner");
        s.i(coroutineScope, "coroutineScope");
        if (!this.isInitialized) {
            this.isInitialized = true;
            this.ownerReference = kotlin.jvm.internal.o0.c(owner.getClass()).t();
            this.coroutineScope = coroutineScope;
            k.d(coroutineScope, this.coroutineDispatcher, null, new b(null), 2, null);
            return;
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = h.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Already initialized, ignoring.", null);
        }
    }

    public /* synthetic */ h(gf.a aVar, AnalyticsParams analyticsParams, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, analyticsParams, (i11 & 4) != 0 ? sf.e.f69090a.b() : k0Var);
    }
}
