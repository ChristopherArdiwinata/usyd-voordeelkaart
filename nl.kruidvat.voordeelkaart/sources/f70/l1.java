package f70;

import com.adyen.threeds2.R;
import f70.x0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006D"}, d2 = {"Lf70/l1;", "Lf70/m1;", "Lf70/x0;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "r2", "(Ljava/lang/Runnable;)Z", "o2", "()Ljava/lang/Runnable;", "Ll30/j0;", "q2", "n2", "Lf70/l1$c;", "C2", "(Lf70/l1$c;)Z", "", "now", "delayedTask", "", "z2", "(JLf70/l1$c;)I", "w2", "shutdown", "timeMillis", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "block", "Lf70/g1;", "A2", "(JLjava/lang/Runnable;)Lf70/g1;", "g2", "()J", "Lp30/h;", "context", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "p2", "(Ljava/lang/Runnable;)V", "y2", "(JLf70/l1$c;)V", "x2", "value", "s", "()Z", "B2", "(Z)V", "isCompleted", "v2", "isEmpty", "b2", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "Lf70/l1$d;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "c", "a", "b", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class l1 extends m1 implements x0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27531e = AtomicReferenceFieldUpdater.newUpdater(l1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27532f = AtomicReferenceFieldUpdater.newUpdater(l1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f27533g = AtomicIntegerFieldUpdater.newUpdater(l1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lf70/l1$a;", "Lf70/l1$c;", "", "nanoTime", "Lf70/n;", "Ll30/j0;", "cont", "<init>", "(Lf70/l1;JLf70/n;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Lf70/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final n<l30.j0> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j11, n<? super l30.j0> nVar) {
            super(j11);
            this.cont = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.F(l1.this, l30.j0.f45804a);
        }

        @Override // f70.l1.c
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lf70/l1$b;", "Lf70/l1$c;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "Ll30/j0;", "run", "()V", "", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Runnable block;

        public b(long j11, Runnable runnable) {
            super(j11);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // f70.l1.c
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lf70/l1$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lf70/g1;", "Lk70/q0;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", "h", "(Lf70/l1$c;)I", "now", "", "j", "(J)Z", "Lf70/l1$d;", "delayed", "Lf70/l1;", "eventLoop", "i", "(JLf70/l1$d;Lf70/l1;)I", "Ll30/j0;", "d", "()V", "", "toString", "()Ljava/lang/String;", "a", "J", "_heap", "Ljava/lang/Object;", "b", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "Lk70/p0;", "value", "()Lk70/p0;", "c", "(Lk70/p0;)V", "heap", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class c implements Runnable, Comparable<c>, g1, k70.q0 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        public c(long j11) {
            this.nanoTime = j11;
        }

        @Override // k70.q0
        public k70.p0<?> b() {
            Object obj = this._heap;
            if (obj instanceof k70.p0) {
                return (k70.p0) obj;
            }
            return null;
        }

        @Override // k70.q0
        public void c(k70.p0<?> p0Var) {
            if (this._heap == o1.f27546a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = p0Var;
        }

        @Override // f70.g1
        public final void d() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == o1.f27546a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = o1.f27546a;
                    l30.j0 j0Var = l30.j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // k70.q0
        public int getIndex() {
            return this.index;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            long j11 = this.nanoTime - other.nanoTime;
            if (j11 > 0) {
                return 1;
            }
            return j11 < 0 ? -1 : 0;
        }

        public final int i(long now, d delayed, l1 eventLoop) {
            synchronized (this) {
                if (this._heap == o1.f27546a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        c cVarB = delayed.b();
                        if (eventLoop.s()) {
                            return 1;
                        }
                        if (cVarB == null) {
                            delayed.timeNow = now;
                        } else {
                            long j11 = cVarB.nanoTime;
                            if (j11 - now < 0) {
                                now = j11;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j12 = this.nanoTime;
                        long j13 = delayed.timeNow;
                        if (j12 - j13 < 0) {
                            this.nanoTime = j13;
                        }
                        delayed.a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public final boolean j(long now) {
            return now - this.nanoTime >= 0;
        }

        @Override // k70.q0
        public void setIndex(int i11) {
            this.index = i11;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lf70/l1$d;", "Lk70/p0;", "Lf70/l1$c;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends k70.p0<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public long timeNow;

        public d(long j11) {
            this.timeNow = j11;
        }
    }

    private final void B2(boolean z11) {
        f27533g.set(this, z11 ? 1 : 0);
    }

    private final boolean C2(c task) {
        d dVar = (d) f27532f.get(this);
        return (dVar != null ? dVar.f() : null) == task;
    }

    private final void n2() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27531e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f27531e, this, null, o1.f27547b)) {
                    return;
                }
            } else if (obj instanceof k70.q) {
                ((k70.q) obj).d();
                return;
            } else {
                if (obj == o1.f27547b) {
                    return;
                }
                k70.q qVar = new k70.q(8, true);
                kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f27531e, this, obj, qVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable o2() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27531e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof k70.q) {
                kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                k70.q qVar = (k70.q) obj;
                Object objM = qVar.m();
                if (objM != k70.q.f43415h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f27531e, this, obj, qVar.l());
            } else {
                if (obj == o1.f27547b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f27531e, this, obj, null)) {
                    kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void q2() {
        c cVarI;
        d dVar = (d) f27532f.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        f70.c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarB = dVar.b();
                    if (cVarB != null) {
                        c cVar = cVarB;
                        cVarI = cVar.j(jNanoTime) ? r2(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarI != null);
    }

    private final boolean r2(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27531e;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (s()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f27531e, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof k70.q) {
                kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                k70.q qVar = (k70.q) obj;
                int iA = qVar.a(task);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f27531e, this, obj, qVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == o1.f27547b) {
                    return false;
                }
                k70.q qVar2 = new k70.q(8, true);
                kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar2.a((Runnable) obj);
                qVar2.a(task);
                if (androidx.concurrent.futures.b.a(f27531e, this, obj, qVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s() {
        return f27533g.get(this) == 1;
    }

    private final void w2() {
        c cVarJ;
        f70.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f27532f.get(this);
            if (dVar == null || (cVarJ = dVar.j()) == null) {
                return;
            } else {
                k2(jNanoTime, cVarJ);
            }
        }
    }

    private final int z2(long now, c delayedTask) {
        if (s()) {
            return 1;
        }
        d dVar = (d) f27532f.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(f27532f, this, null, new d(now));
            Object obj = f27532f.get(this);
            kotlin.jvm.internal.s.f(obj);
            dVar = (d) obj;
        }
        return delayedTask.i(now, dVar, this);
    }

    protected final g1 A2(long timeMillis, Runnable block) {
        long jC = o1.c(timeMillis);
        if (jC >= 4611686018427387903L) {
            return n2.f27544a;
        }
        f70.c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, block);
        y2(jNanoTime, bVar);
        return bVar;
    }

    @Override // f70.x0
    public void D0(long timeMillis, n<? super l30.j0> continuation) {
        long jC = o1.c(timeMillis);
        if (jC < 4611686018427387903L) {
            f70.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, continuation);
            y2(jNanoTime, aVar);
            r.a(continuation, aVar);
        }
    }

    @Override // f70.k0
    public final void R1(p30.h context, Runnable block) {
        p2(block);
    }

    @Override // f70.x0
    public g1 b1(long j11, Runnable runnable, p30.h hVar) {
        return x0.a.a(this, j11, runnable, hVar);
    }

    @Override // f70.k1
    protected long b2() {
        c cVarF;
        if (super.b2() == 0) {
            return 0L;
        }
        Object obj = f27531e.get(this);
        if (obj != null) {
            if (!(obj instanceof k70.q)) {
                return obj == o1.f27547b ? Long.MAX_VALUE : 0L;
            }
            if (!((k70.q) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f27532f.get(this);
        if (dVar == null || (cVarF = dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j11 = cVarF.nanoTime;
        f70.c.a();
        return f40.k.g(j11 - System.nanoTime(), 0L);
    }

    @Override // f70.k1
    public long g2() {
        if (h2()) {
            return 0L;
        }
        q2();
        Runnable runnableO2 = o2();
        if (runnableO2 == null) {
            return b2();
        }
        runnableO2.run();
        return 0L;
    }

    public void p2(Runnable task) {
        q2();
        if (r2(task)) {
            l2();
        } else {
            t0.f27563h.p2(task);
        }
    }

    @Override // f70.k1
    public void shutdown() {
        z2.f27578a.c();
        B2(true);
        n2();
        while (g2() <= 0) {
        }
        w2();
    }

    protected boolean v2() {
        if (!f2()) {
            return false;
        }
        d dVar = (d) f27532f.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f27531e.get(this);
        if (obj == null) {
            return true;
        }
        return obj instanceof k70.q ? ((k70.q) obj).j() : obj == o1.f27547b;
    }

    protected final void x2() {
        f27531e.set(this, null);
        f27532f.set(this, null);
    }

    public final void y2(long now, c delayedTask) {
        int iZ2 = z2(now, delayedTask);
        if (iZ2 == 0) {
            if (C2(delayedTask)) {
                l2();
            }
        } else if (iZ2 == 1) {
            k2(now, delayedTask);
        } else if (iZ2 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }
}
