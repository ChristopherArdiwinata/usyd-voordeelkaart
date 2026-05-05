package o8;

import com.adyen.threeds2.R;
import f70.c3;
import f70.n;
import f70.o0;
import kotlin.C3824f;
import kotlin.InterfaceC3959y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import p30.h;

/* JADX INFO: compiled from: InteractiveFrameClock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 42\u00020\u0001:\u0001\u001dB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fJ*\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001eR\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010!R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lo8/f;", "Lz3/y1;", "Lf70/o0;", "scope", "", "baselineHz", "interactiveHz", "", "interactiveTimeoutMs", "Lkotlin/Function0;", "nanoTime", "<init>", "(Lf70/o0;IIJLz30/a;)V", "Ll30/j0;", "m", "()V", "now", "n", "(J)V", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "R", "Lkotlin/Function1;", "onFrame", "c1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lf70/o0;", "b", "I", "c", "d", "J", "e", "Lz30/a;", "Lz3/f;", "f", "Lz3/f;", "frameClock", "", "g", "Ljava/lang/Object;", "lock", "h", "currentHz", "i", "lastFrame", "Lf70/n;", "j", "Lf70/n;", "interactiveCoroutine", "k", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements InterfaceC3959y1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f56862l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int baselineHz;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int interactiveHz;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long interactiveTimeoutMs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.a<Long> nanoTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C3824f frameClock;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int currentHz;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long lastFrame;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private f70.n<? super j0> interactiveCoroutine;

    /* JADX INFO: compiled from: InteractiveFrameClock.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<Long> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f56873b = new a();

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX INFO: compiled from: InteractiveFrameClock.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class c extends u implements z30.a<j0> {
        c() {
            super(0);
        }

        public final void a() {
            f.this.m();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: InteractiveFrameClock.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.InteractiveFrameClock$onNewAwaiters$2", f = "InteractiveFrameClock.kt", l = {R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f56876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m0 f56877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f56878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f56879e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m0 m0Var, m0 m0Var2, f fVar, long j11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f56876b = m0Var;
            this.f56877c = m0Var2;
            this.f56878d = fVar;
            this.f56879e = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f56876b, this.f56877c, this.f56878d, this.f56879e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (f70.i3.a(r8) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        
            if (f70.y0.b((r6 - r4) / 1000000, r8) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r8.f56875a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r9)
                goto L4c
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1a:
                l30.v.b(r9)
                goto L36
            L1e:
                l30.v.b(r9)
                kotlin.jvm.internal.m0 r9 = r8.f56876b
                long r4 = r9.f45122a
                kotlin.jvm.internal.m0 r9 = r8.f56877c
                long r6 = r9.f45122a
                int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r9 < 0) goto L3e
                r8.f56875a = r3
                java.lang.Object r9 = f70.i3.a(r8)
                if (r9 != r0) goto L36
                goto L4b
            L36:
                o8.f r9 = r8.f56878d
                long r0 = r8.f56879e
                o8.f.i(r9, r0)
                goto L5f
            L3e:
                long r6 = r6 - r4
                r3 = 1000000(0xf4240, double:4.940656E-318)
                long r6 = r6 / r3
                r8.f56875a = r2
                java.lang.Object r9 = f70.y0.b(r6, r8)
                if (r9 != r0) goto L4c
            L4b:
                return r0
            L4c:
                o8.f r9 = r8.f56878d
                z30.a r0 = o8.f.d(r9)
                java.lang.Object r0 = r0.invoke()
                java.lang.Number r0 = (java.lang.Number) r0
                long r0 = r0.longValue()
                o8.f.i(r9, r0)
            L5f:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.f.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: InteractiveFrameClock.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.InteractiveFrameClock$startInteractive$2", f = "InteractiveFrameClock.kt", l = {137}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f56881b;

        /* JADX INFO: compiled from: InteractiveFrameClock.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends u implements z30.l<Throwable, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f56883b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(1);
                this.f56883b = fVar;
            }

            public final void a(Throwable th2) {
                Object obj = this.f56883b.lock;
                f fVar = this.f56883b;
                synchronized (obj) {
                    fVar.currentHz = fVar.baselineHz;
                    fVar.interactiveCoroutine = null;
                    j0 j0Var = j0.f45804a;
                }
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
                a(th2);
                return j0.f45804a;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f56881b;
            if (i11 == 0) {
                v.b(obj);
                f.this.p();
                f fVar = f.this;
                this.f56880a = fVar;
                this.f56881b = 1;
                f70.p pVar = new f70.p(q30.b.c(this), 1);
                pVar.B();
                synchronized (fVar.lock) {
                    fVar.currentHz = fVar.interactiveHz;
                    fVar.interactiveCoroutine = pVar;
                    j0 j0Var = j0.f45804a;
                }
                pVar.v(new a(fVar));
                Object objU = pVar.u();
                if (objU == q30.b.f()) {
                    kotlin.coroutines.jvm.internal.h.c(this);
                }
                if (objU == objF) {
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

    public f(o0 o0Var, int i11, int i12, long j11, z30.a<Long> aVar) {
        this.scope = o0Var;
        this.baselineHz = i11;
        this.interactiveHz = i12;
        this.interactiveTimeoutMs = j11;
        this.nanoTime = aVar;
        this.frameClock = new C3824f(new c());
        this.lock = new Object();
        this.currentHz = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        long jLongValue = this.nanoTime.invoke().longValue();
        m0 m0Var = new m0();
        m0 m0Var2 = new m0();
        synchronized (this.lock) {
            m0Var.f45122a = jLongValue - this.lastFrame;
            m0Var2.f45122a = 1000000000 / ((long) this.currentHz);
            j0 j0Var = j0.f45804a;
        }
        f70.k.d(this.scope, null, null, new d(m0Var, m0Var2, this, jLongValue, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(long now) {
        this.frameClock.h(now);
        synchronized (this.lock) {
            this.lastFrame = now;
            j0 j0Var = j0.f45804a;
        }
    }

    @Override // kotlin.InterfaceC3959y1
    public <R> Object c1(z30.l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        return this.frameClock.c1(lVar, continuation);
    }

    @Override // p30.h
    public <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) InterfaceC3959y1.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> cVar) {
        return (E) InterfaceC3959y1.a.b(this, cVar);
    }

    @Override // p30.h
    public p30.h minusKey(h.c<?> cVar) {
        return InterfaceC3959y1.a.c(this, cVar);
    }

    public final Object o(Continuation<? super j0> continuation) {
        return c3.e(this.interactiveTimeoutMs, new e(null), continuation);
    }

    public final void p() {
        synchronized (this.lock) {
            f70.n<? super j0> nVar = this.interactiveCoroutine;
            if (nVar != null) {
                n.a.a(nVar, null, 1, null);
            }
        }
    }

    @Override // p30.h
    public p30.h plus(p30.h hVar) {
        return InterfaceC3959y1.a.d(this, hVar);
    }

    public /* synthetic */ f(o0 o0Var, int i11, int i12, long j11, z30.a aVar, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(o0Var, (i13 & 2) != 0 ? 5 : i11, (i13 & 4) != 0 ? 20 : i12, (i13 & 8) != 0 ? 5000L : j11, (i13 & 16) != 0 ? a.f56873b : aVar);
    }
}
