package o8;

import androidx.glance.session.TimeoutCancellationException;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.p0;
import f70.y0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import y60.b;

/* JADX INFO: compiled from: TimerScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0080@¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0080@¢\u0006\u0004\b\n\u0010\t\u001a3\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"T", "Lo8/n;", "timeSource", "Lkotlin/Function2;", "Lo8/p;", "Lkotlin/coroutines/Continuation;", "", "block", "c", "(Lo8/n;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlin/Function1;", "updater", "Ll30/j0;", "b", "(Ljava/util/concurrent/atomic/AtomicReference;Lz30/l;)V", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: TimerScope.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.TimerScopeKt$withTimer$2", f = "TimerScope.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f56982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<p, Continuation<? super T>, Object> f56983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n f56984d;

        /* JADX INFO: renamed from: o8.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimerScope.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1", f = "TimerScope.kt", l = {127}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        static final class C0885a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f56985a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f56986b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<p, Continuation<? super T>, Object> f56987c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n f56988d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ o0 f56989e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ AtomicReference<b2> f56990f;

            /* JADX INFO: renamed from: o8.q$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TimerScope.kt */
            @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0007R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"o8/q$a$a$a", "Lo8/p;", "Lf70/o0;", "Ly60/b;", "time", "Ll30/j0;", "z", "(J)V", "initialTimeout", "i0", "Ljava/util/concurrent/atomic/AtomicReference;", "", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "deadline", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "b1", "()J", "timeLeft", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0886a implements p, o0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final /* synthetic */ o0 f56991a;

                /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
                private final AtomicReference<Long> deadline = new AtomicReference<>(null);

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ n f56993c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ o0 f56994d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ z30.p<p, Continuation<? super T>, Object> f56995e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ AtomicReference<b2> f56996f;

                /* JADX INFO: renamed from: o8.q$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: TimerScope.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "it", "a", "(Ljava/lang/Long;)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0})
                static final class C0887a extends u implements z30.l<Long, Long> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ long f56997b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0887a(long j11) {
                        super(1);
                        this.f56997b = j11;
                    }

                    @Override // z30.l
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Long invoke(Long l11) {
                        if (l11 == null) {
                            throw new IllegalStateException("Start the timer with startTimer before calling addTime");
                        }
                        if (y60.b.N(this.f56997b)) {
                            return Long.valueOf(l11.longValue() + y60.b.w(this.f56997b));
                        }
                        throw new IllegalArgumentException("Cannot call addTime with a negative duration");
                    }
                }

                /* JADX INFO: renamed from: o8.q$a$a$a$b */
                /* JADX INFO: compiled from: TimerScope.kt */
                @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.TimerScopeKt$withTimer$2$1$blockScope$1$startTimer$1", f = "TimerScope.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "invokeSuspend")
                @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
                static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f56998a;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ n f57000c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ o0 f57001d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    final /* synthetic */ z30.p<p, Continuation<? super T>, Object> f57002e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(n nVar, o0 o0Var, z30.p pVar, Continuation continuation) {
                        super(2, continuation);
                        this.f57000c = nVar;
                        this.f57001d = o0Var;
                        this.f57002e = pVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        return C0886a.this.new b(this.f57000c, this.f57001d, this.f57002e, continuation);
                    }

                    @Override // z30.p
                    public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                        return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        long jB1;
                        Object objF = q30.b.f();
                        int i11 = this.f56998a;
                        if (i11 != 0 && i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                        do {
                            Object obj2 = C0886a.this.deadline.get();
                            s.f(obj2);
                            if (((Number) obj2).longValue() <= this.f57000c.a()) {
                                p0.d(this.f57001d, new TimeoutCancellationException("Timed out of executing block.", this.f57002e.hashCode()));
                                return j0.f45804a;
                            }
                            jB1 = C0886a.this.b1();
                            this.f56998a = 1;
                        } while (y0.c(jB1, this) != objF);
                        return objF;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                C0886a(o0 o0Var, n nVar, o0 o0Var2, z30.p<? super p, ? super Continuation<? super T>, ? extends Object> pVar, AtomicReference<b2> atomicReference) {
                    this.f56993c = nVar;
                    this.f56994d = o0Var2;
                    this.f56995e = pVar;
                    this.f56996f = atomicReference;
                    this.f56991a = o0Var;
                }

                @Override // o8.p
                public long b1() {
                    Long l11 = this.deadline.get();
                    if (l11 == null) {
                        return y60.b.INSTANCE.b();
                    }
                    long jLongValue = l11.longValue() - this.f56993c.a();
                    b.Companion companion = y60.b.INSTANCE;
                    return y60.d.D(jLongValue, y60.e.MILLISECONDS);
                }

                @Override // f70.o0
                public p30.h getCoroutineContext() {
                    return this.f56991a.getCoroutineContext();
                }

                @Override // o8.p
                public void i0(long initialTimeout) {
                    if (y60.b.w(initialTimeout) <= 0) {
                        p0.d(this.f56994d, new TimeoutCancellationException("Timed out immediately", this.f56995e.hashCode()));
                        return;
                    }
                    if (y60.b.n(b1(), initialTimeout) < 0) {
                        return;
                    }
                    this.deadline.set(Long.valueOf(this.f56993c.a() + y60.b.w(initialTimeout)));
                    AtomicReference<b2> atomicReference = this.f56996f;
                    o0 o0Var = this.f56994d;
                    b2 andSet = atomicReference.getAndSet(f70.k.d(o0Var, null, null, new b(this.f56993c, o0Var, this.f56995e, null), 3, null));
                    if (andSet != null) {
                        b2.a.a(andSet, null, 1, null);
                    }
                }

                @Override // o8.p
                public void z(long time) {
                    q.b(this.deadline, new C0887a(time));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0885a(z30.p<? super p, ? super Continuation<? super T>, ? extends Object> pVar, n nVar, o0 o0Var, AtomicReference<b2> atomicReference, Continuation<? super C0885a> continuation) {
                super(2, continuation);
                this.f56987c = pVar;
                this.f56988d = nVar;
                this.f56989e = o0Var;
                this.f56990f = atomicReference;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0885a c0885a = new C0885a(this.f56987c, this.f56988d, this.f56989e, this.f56990f, continuation);
                c0885a.f56986b = obj;
                return c0885a;
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
                return ((C0885a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f56985a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    return obj;
                }
                v.b(obj);
                C0886a c0886a = new C0886a((o0) this.f56986b, this.f56988d, this.f56989e, this.f56987c, this.f56990f);
                z30.p<p, Continuation<? super T>, Object> pVar = this.f56987c;
                this.f56985a = 1;
                Object objInvoke = pVar.invoke(c0886a, this);
                return objInvoke == objF ? objF : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super p, ? super Continuation<? super T>, ? extends Object> pVar, n nVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f56983c = pVar;
            this.f56984d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f56983c, this.f56984d, continuation);
            aVar.f56982b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super T> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            AtomicReference atomicReference;
            Object objF = q30.b.f();
            int i11 = this.f56981a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f56982b;
                AtomicReference atomicReference2 = new AtomicReference(null);
                C0885a c0885a = new C0885a(this.f56983c, this.f56984d, o0Var, atomicReference2, null);
                this.f56982b = atomicReference2;
                this.f56981a = 1;
                obj = p0.f(c0885a, this);
                if (obj == objF) {
                    return objF;
                }
                atomicReference = atomicReference2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atomicReference = (AtomicReference) this.f56982b;
                v.b(obj);
            }
            b2 b2Var = (b2) atomicReference.get();
            if (b2Var != null) {
                b2.a.a(b2Var, null, 1, null);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: TimerScope.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.TimerScopeKt", f = "TimerScope.kt", l = {137}, m = "withTimerOrNull")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f57004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f57005c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57004b = obj;
            this.f57005c |= Integer.MIN_VALUE;
            return q.d(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void b(AtomicReference<T> atomicReference, z30.l<? super T, ? extends T> lVar) {
        T t11;
        do {
            t11 = atomicReference.get();
        } while (!androidx.camera.view.i.a(atomicReference, t11, lVar.invoke(t11)));
    }

    public static final <T> Object c(n nVar, z30.p<? super p, ? super Continuation<? super T>, ? extends Object> pVar, Continuation<? super T> continuation) {
        return p0.f(new a(pVar, nVar, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object d(o8.n r4, z30.p<? super o8.p, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) {
        /*
            boolean r0 = r6 instanceof o8.q.b
            if (r0 == 0) goto L13
            r0 = r6
            o8.q$b r0 = (o8.q.b) r0
            int r1 = r0.f57005c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57005c = r1
            goto L18
        L13:
            o8.q$b r0 = new o8.q$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f57004b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f57005c
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.f57003a
            r5 = r4
            z30.p r5 = (z30.p) r5
            l30.v.b(r6)     // Catch: androidx.glance.session.TimeoutCancellationException -> L2e
            return r6
        L2e:
            r4 = move-exception
            goto L47
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            l30.v.b(r6)
            r0.f57003a = r5     // Catch: androidx.glance.session.TimeoutCancellationException -> L2e
            r0.f57005c = r3     // Catch: androidx.glance.session.TimeoutCancellationException -> L2e
            java.lang.Object r4 = c(r4, r5, r0)     // Catch: androidx.glance.session.TimeoutCancellationException -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            return r4
        L47:
            int r6 = r4.getBlock()
            int r5 = r5.hashCode()
            if (r6 != r5) goto L53
            r4 = 0
            return r4
        L53:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.q.d(o8.n, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
