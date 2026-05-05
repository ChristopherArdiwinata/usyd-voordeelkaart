package androidx.glance.session;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.adyen.threeds2.R;
import f70.a0;
import f70.b2;
import f70.e1;
import f70.e2;
import f70.k0;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;
import o8.TimeoutOptions;
import o8.e;
import o8.g;
import o8.h;
import o8.j;
import o8.k;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: SessionWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001,B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u000b\u001a\u00020\n8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010*\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b)\u0010\u001d\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lo8/h;", "sessionManager", "Lo8/o;", "timeouts", "Lf70/k0;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lo8/h;Lo8/o;Lf70/k0;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Landroidx/work/WorkerParameters;", "h", "Lo8/h;", "i", "Lo8/o;", "j", "Lf70/k0;", "q", "()Lf70/k0;", "getCoroutineContext$annotations", "()V", "", "k", "Ljava/lang/String;", "key", "Lf70/b2;", "l", "Lf70/b2;", "getEffectJob$glance_release", "()Lf70/b2;", "x", "(Lf70/b2;)V", "getEffectJob$glance_release$annotations", "effectJob", "m", "a", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SessionWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f7548n = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final WorkerParameters params;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final h sessionManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TimeoutOptions timeouts;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private b2 effectJob;

    /* JADX INFO: compiled from: SessionWorker.kt */
    @f(c = "androidx.glance.session.SessionWorker", f = "SessionWorker.kt", l = {R.styleable.AppCompatTheme_selectableItemBackgroundBorderless}, m = "doWork")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f7555a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7557c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7555a = obj;
            this.f7557c |= Integer.MIN_VALUE;
            return SessionWorker.this.p(this);
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @f(c = "androidx.glance.session.SessionWorker$doWork$2", f = "SessionWorker.kt", l = {R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/p;", "Landroidx/work/c$a;", "<anonymous>", "(Lo8/p;)Landroidx/work/c$a;"}, k = 3, mv = {1, 8, 0})
    static final class c extends m implements p<o8.p, Continuation<? super c.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7559b;

        /* JADX INFO: compiled from: SessionWorker.kt */
        @f(c = "androidx.glance.session.SessionWorker$doWork$2$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
        static final class a extends m implements l<Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7561a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o8.p f7562b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ SessionWorker f7563c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o8.p pVar, SessionWorker sessionWorker, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f7562b = pVar;
                this.f7563c = sessionWorker;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new a(this.f7562b, this.f7563c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f7561a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f7562b.i0(this.f7563c.timeouts.getIdleTimeout());
                return j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super j0> continuation) {
                return ((a) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: SessionWorker.kt */
        @f(c = "androidx.glance.session.SessionWorker$doWork$2$2", f = "SessionWorker.kt", l = {106, R.styleable.AppCompatTheme_windowFixedWidthMajor, 143, 143}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/work/c$a;", "<anonymous>", "()Landroidx/work/c$a;"}, k = 3, mv = {1, 8, 0})
        static final class b extends m implements l<Continuation<? super c.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f7564a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f7565b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ SessionWorker f7566c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ o8.p f7567d;

            /* JADX INFO: compiled from: SessionWorker.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lf70/b2;", "a", "()Lf70/b2;"}, k = 3, mv = {1, 8, 0})
            static final class a extends u implements z30.a<b2> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ SessionWorker f7568b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(SessionWorker sessionWorker) {
                    super(0);
                    this.f7568b = sessionWorker;
                }

                @Override // z30.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final b2 invoke() {
                    a0 a0VarB = e2.b(null, 1, null);
                    this.f7568b.x(a0VarB);
                    return a0VarB;
                }
            }

            /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SessionWorker.kt */
            @f(c = "androidx.glance.session.SessionWorker$doWork$2$2$2", f = "SessionWorker.kt", l = {144}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
            static final class C0090b extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f7569a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ SessionWorker f7570b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ g f7571c;

                /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$b$a */
                /* JADX INFO: compiled from: SessionWorker.kt */
                @f(c = "androidx.glance.session.SessionWorker$doWork$2$2$2$1", f = "SessionWorker.kt", l = {145}, m = "invokeSuspend")
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Ll30/j0;", "<anonymous>", "(Lo8/k;)V"}, k = 3, mv = {1, 8, 0})
                static final class a extends m implements p<k, Continuation<? super j0>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f7572a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private /* synthetic */ Object f7573b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ g f7574c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    a(g gVar, Continuation<? super a> continuation) {
                        super(2, continuation);
                        this.f7574c = gVar;
                    }

                    @Override // z30.p
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(k kVar, Continuation<? super j0> continuation) {
                        return ((a) create(kVar, continuation)).invokeSuspend(j0.f45804a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                        a aVar = new a(this.f7574c, continuation);
                        aVar.f7573b = obj;
                        return aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        Object objF = q30.b.f();
                        int i11 = this.f7572a;
                        if (i11 == 0) {
                            v.b(obj);
                            k kVar = (k) this.f7573b;
                            String key = this.f7574c.getKey();
                            this.f7572a = 1;
                            if (kVar.b(key, this) == objF) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0090b(SessionWorker sessionWorker, g gVar, Continuation<? super C0090b> continuation) {
                    super(2, continuation);
                    this.f7570b = sessionWorker;
                    this.f7571c = gVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0090b(this.f7570b, this.f7571c, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0090b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f7569a;
                    if (i11 == 0) {
                        v.b(obj);
                        h hVar = this.f7570b.sessionManager;
                        a aVar = new a(this.f7571c, null);
                        this.f7569a = 1;
                        if (hVar.a(aVar, this) == objF) {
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

            /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SessionWorker.kt */
            @f(c = "androidx.glance.session.SessionWorker$doWork$2$2$session$1", f = "SessionWorker.kt", l = {}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo8/k;", "Lo8/g;", "<anonymous>", "(Lo8/k;)Lo8/g;"}, k = 3, mv = {1, 8, 0})
            static final class C0091c extends m implements p<k, Continuation<? super g>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f7575a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f7576b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ SessionWorker f7577c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0091c(SessionWorker sessionWorker, Continuation<? super C0091c> continuation) {
                    super(2, continuation);
                    this.f7577c = sessionWorker;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(k kVar, Continuation<? super g> continuation) {
                    return ((C0091c) create(kVar, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0091c c0091c = new C0091c(this.f7577c, continuation);
                    c0091c.f7576b = obj;
                    return c0091c;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f7575a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    return ((k) this.f7576b).c(this.f7577c.key);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(SessionWorker sessionWorker, o8.p pVar, Continuation<? super b> continuation) {
                super(1, continuation);
                this.f7566c = sessionWorker;
                this.f7567d = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Continuation<?> continuation) {
                return new b(this.f7566c, this.f7567d, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
            
                if (f70.i.g(r14, r0, r13) != r1) goto L38;
             */
            /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 262
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super c.a> continuation) {
                return ((b) create(continuation)).invokeSuspend(j0.f45804a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(o8.p pVar, Continuation<? super c.a> continuation) {
            return ((c) create(pVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = SessionWorker.this.new c(continuation);
            cVar.f7559b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f7558a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            o8.p pVar = (o8.p) this.f7559b;
            Context contextB = SessionWorker.this.b();
            a aVar = new a(pVar, SessionWorker.this, null);
            b bVar = new b(SessionWorker.this, pVar, null);
            this.f7558a = 1;
            Object objA = e.a(contextB, aVar, bVar, this);
            return objA == objF ? objF : objA;
        }
    }

    public /* synthetic */ SessionWorker(Context context, WorkerParameters workerParameters, h hVar, TimeoutOptions timeoutOptions, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workerParameters, (i11 & 4) != 0 ? j.a() : hVar, (i11 & 8) != 0 ? new TimeoutOptions(0L, 0L, 0L, null, 15, null) : timeoutOptions, (i11 & 16) != 0 ? e1.c() : k0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(kotlin.coroutines.Continuation<? super androidx.work.c.a> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.glance.session.SessionWorker.b
            if (r0 == 0) goto L13
            r0 = r6
            androidx.glance.session.SessionWorker$b r0 = (androidx.glance.session.SessionWorker.b) r0
            int r1 = r0.f7557c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7557c = r1
            goto L18
        L13:
            androidx.glance.session.SessionWorker$b r0 = new androidx.glance.session.SessionWorker$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f7555a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f7557c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            l30.v.b(r6)
            o8.o r6 = r5.timeouts
            o8.n r6 = r6.getTimeSource()
            androidx.glance.session.SessionWorker$c r2 = new androidx.glance.session.SessionWorker$c
            r4 = 0
            r2.<init>(r4)
            r0.f7557c = r3
            java.lang.Object r6 = o8.q.d(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            androidx.work.c$a r6 = (androidx.work.c.a) r6
            if (r6 != 0) goto L60
            androidx.work.b$a r6 = new androidx.work.b$a
            r6.<init>()
            java.lang.String r0 = "TIMEOUT_EXIT_REASON"
            androidx.work.b$a r6 = r6.e(r0, r3)
            androidx.work.b r6 = r6.a()
            androidx.work.c$a r6 = androidx.work.c.a.d(r6)
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    /* JADX INFO: renamed from: q, reason: from getter */
    public k0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final void x(b2 b2Var) {
        this.effectJob = b2Var;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters, h hVar, TimeoutOptions timeoutOptions, k0 k0Var) {
        super(context, workerParameters);
        this.params = workerParameters;
        this.sessionManager = hVar;
        this.timeouts = timeoutOptions;
        this.coroutineContext = k0Var;
        String strD = f().d(hVar.b());
        if (strD == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.key = strD;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, j.a(), null, null, 24, null);
    }
}
