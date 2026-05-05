package w9;

import com.adyen.threeds2.R;
import f70.o0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import u9.d0;
import y60.b;
import z30.p;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0017H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\f0)j\b\u0012\u0004\u0012\u00020\f`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00102\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lw9/g;", "Lw9/b;", "Lfa/c;", "driver", "", "fileName", "<init>", "(Lfa/c;Ljava/lang/String;)V", "", "maxNumOfReaders", "maxNumOfWriters", "(Lfa/c;Ljava/lang/String;II)V", "Lw9/l;", "connection", "Lp30/h;", "z", "(Lw9/l;)Lp30/h;", "", "isReadOnly", "", "A", "(Z)Ljava/lang/Void;", "R", "Lkotlin/Function2;", "Lu9/d0;", "Lkotlin/coroutines/Continuation;", "", "block", "g0", "(ZLz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "close", "()V", "a", "Lfa/c;", "Lw9/k;", "b", "Lw9/k;", "readers", "c", "writers", "Ljava/lang/ThreadLocal;", "Landroidx/room/concurrent/ThreadLocal;", "d", "Ljava/lang/ThreadLocal;", "threadLocal", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isClosed", "Ly60/b;", "f", "J", "getTimeout-UwyO8pc$room_runtime_release", "()J", "setTimeout-LRDsOJo$room_runtime_release", "(J)V", "timeout", "isClosed", "()Z", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements w9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final fa.c driver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final k readers;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k writers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<l> threadLocal;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean _isClosed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long timeout;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", l = {R.styleable.AppCompatTheme_tooltipForegroundColor, R.styleable.AppCompatTheme_windowActionBarOverlay, 541, 147}, m = "useConnection")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<R> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f83472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f83473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f83474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f83475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f83476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f83477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f83478g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f83479h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f83481j;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f83479h = obj;
            this.f83481j |= Integer.MIN_VALUE;
            return g.this.g0(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", f = "ConnectionPoolImpl.kt", l = {R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<R> extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<d0, Continuation<? super R>, Object> f83483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f83484c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(p<? super d0, ? super Continuation<? super R>, ? extends Object> pVar, l lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83483b = pVar;
            this.f83484c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f83483b, this.f83484c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super R> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83482a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            p<d0, Continuation<? super R>, Object> pVar = this.f83483b;
            l lVar = this.f83484c;
            this.f83482a = 1;
            Object objInvoke = pVar.invoke(lVar, this);
            return objInvoke == objF ? objF : objInvoke;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", l = {147}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class c<R> extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p<d0, Continuation<? super R>, Object> f83486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0<l> f83487c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(p<? super d0, ? super Continuation<? super R>, ? extends Object> pVar, n0<l> n0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f83486b = pVar;
            this.f83487c = n0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f83486b, this.f83487c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super R> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to w9.g$c<R> for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r3.f83485a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                l30.v.b(r4)
                return r4
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                l30.v.b(r4)
                z30.p<u9.d0, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r3.f83486b
                kotlin.jvm.internal.n0<w9.l> r1 = r3.f83487c
                T r1 = r1.f45123a
                r3.f83485a = r2
                java.lang.Object r4 = r4.invoke(r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: w9.g.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g(final fa.c driver, final String fileName) {
        s.i(driver, "driver");
        s.i(fileName, "fileName");
        this.threadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        b.Companion companion = y60.b.INSTANCE;
        this.timeout = y60.d.C(30, y60.e.SECONDS);
        this.driver = driver;
        k kVar = new k(1, new z30.a() { // from class: w9.e
            @Override // z30.a
            public final Object invoke() {
                return g.k(driver, fileName);
            }
        });
        this.readers = kVar;
        this.writers = kVar;
    }

    private final Void A(boolean isReadOnly) {
        String str = isReadOnly ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append('\n');
        sb2.append('\n');
        sb2.append("Writer pool:");
        sb2.append('\n');
        this.writers.c(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.readers.c(sb2);
        fa.a.b(5, sb2.toString());
        throw new KotlinNothingValueException();
    }

    private final boolean isClosed() {
        return this._isClosed.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fa.b k(fa.c cVar, String str) {
        return cVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fa.b s(fa.c cVar, String str) throws Exception {
        fa.b bVarA = cVar.a(str);
        fa.a.a(bVarA, "PRAGMA query_only = 1");
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fa.b u(fa.c cVar, String str) {
        return cVar.a(str);
    }

    private final p30.h z(l connection) {
        return new w9.a(connection).plus(v9.d.a(this.threadLocal, connection));
    }

    @Override // w9.b, java.lang.AutoCloseable
    public void close() {
        if (this._isClosed.compareAndSet(false, true)) {
            this.readers.b();
            this.writers.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #3 {all -> 0x01a5, blocks: (B:88:0x018e, B:90:0x0194), top: B:117:0x018e }] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [T, w9.l] */
    /* JADX WARN: Type inference failed for: r14v4 */
    @Override // w9.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object g0(boolean r18, z30.p<? super u9.d0, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r19, kotlin.coroutines.Continuation<? super R> r20) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w9.g.g0(boolean, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public g(final fa.c driver, final String fileName, int i11, int i12) {
        s.i(driver, "driver");
        s.i(fileName, "fileName");
        this.threadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        b.Companion companion = y60.b.INSTANCE;
        this.timeout = y60.d.C(30, y60.e.SECONDS);
        if (i11 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i12 > 0) {
            this.driver = driver;
            this.readers = new k(i11, new z30.a() { // from class: w9.c
                @Override // z30.a
                public final Object invoke() {
                    return g.s(driver, fileName);
                }
            });
            this.writers = new k(i12, new z30.a() { // from class: w9.d
                @Override // z30.a
                public final Object invoke() {
                    return g.u(driver, fileName);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
