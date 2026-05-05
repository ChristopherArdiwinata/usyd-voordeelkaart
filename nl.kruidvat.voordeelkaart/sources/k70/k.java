package k70;

import com.adyen.threeds2.R;
import f70.g1;
import f70.u0;
import f70.x0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\rj\u0002`\u000eH\u0017¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ&\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0096\u0001¢\u0006\u0004\b \u0010!J,\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\n\u0010\u0015\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010.\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00103\u001a\u00060/j\u0002`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u000b\u00105\u001a\u0002048\u0002X\u0082\u0004¨\u00067"}, d2 = {"Lk70/k;", "Lf70/k0;", "Lf70/x0;", "dispatcher", "", "parallelism", "", "name", "<init>", "(Lf70/k0;ILjava/lang/String;)V", "", "d2", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "c2", "()Ljava/lang/Runnable;", "V1", "(ILjava/lang/String;)Lf70/k0;", "Lp30/h;", "context", "block", "Ll30/j0;", "R1", "(Lp30/h;Ljava/lang/Runnable;)V", "S1", "toString", "()Ljava/lang/String;", "", "timeMillis", "Lf70/n;", "continuation", "D0", "(JLf70/n;)V", "Lf70/g1;", "b1", "(JLjava/lang/Runnable;Lp30/h;)Lf70/g1;", "c", "Lf70/k0;", "d", "I", "e", "Ljava/lang/String;", "Lk70/p;", "f", "Lk70/p;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "g", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends f70.k0 implements x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f43388h = AtomicIntegerFieldUpdater.newUpdater(k.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ x0 f43389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f70.k0 dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p<Runnable> queue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lk70/k$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lk70/k;Ljava/lang/Runnable;)V", "Ll30/j0;", "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th2) {
                    f70.m0.a(p30.i.f60821a, th2);
                }
                Runnable runnableC2 = k.this.c2();
                if (runnableC2 == null) {
                    return;
                }
                try {
                    this.currentTask = runnableC2;
                    i11++;
                    if (i11 >= 16 && i.d(k.this.dispatcher, k.this)) {
                        i.c(k.this.dispatcher, k.this, this);
                        return;
                    }
                } catch (Throwable th3) {
                    Object obj = k.this.workerAllocationLock;
                    k kVar = k.this;
                    synchronized (obj) {
                        k.b2().decrementAndGet(kVar);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(f70.k0 k0Var, int i11, String str) {
        x0 x0Var = k0Var instanceof x0 ? (x0) k0Var : null;
        this.f43389b = x0Var == null ? u0.a() : x0Var;
        this.dispatcher = k0Var;
        this.parallelism = i11;
        this.name = str;
        this.queue = new p<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater b2() {
        return f43388h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable c2() {
        while (true) {
            Runnable runnableE = this.queue.e();
            if (runnableE != null) {
                return runnableE;
            }
            synchronized (this.workerAllocationLock) {
                f43388h.decrementAndGet(this);
                if (this.queue.c() == 0) {
                    return null;
                }
                f43388h.incrementAndGet(this);
            }
        }
    }

    private final boolean d2() {
        synchronized (this.workerAllocationLock) {
            if (f43388h.get(this) >= this.parallelism) {
                return false;
            }
            f43388h.incrementAndGet(this);
            return true;
        }
    }

    @Override // f70.x0
    public void D0(long timeMillis, f70.n<? super l30.j0> continuation) {
        this.f43389b.D0(timeMillis, continuation);
    }

    @Override // f70.k0
    public void R1(p30.h context, Runnable block) {
        Runnable runnableC2;
        this.queue.a(block);
        if (f43388h.get(this) >= this.parallelism || !d2() || (runnableC2 = c2()) == null) {
            return;
        }
        try {
            i.c(this.dispatcher, this, new a(runnableC2));
        } catch (Throwable th2) {
            f43388h.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // f70.k0
    public void S1(p30.h context, Runnable block) {
        Runnable runnableC2;
        this.queue.a(block);
        if (f43388h.get(this) >= this.parallelism || !d2() || (runnableC2 = c2()) == null) {
            return;
        }
        try {
            this.dispatcher.S1(this, new a(runnableC2));
        } catch (Throwable th2) {
            f43388h.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // f70.k0
    public f70.k0 V1(int parallelism, String name) {
        l.a(parallelism);
        return parallelism >= this.parallelism ? l.b(this, name) : super.V1(parallelism, name);
    }

    @Override // f70.x0
    public g1 b1(long timeMillis, Runnable block, p30.h context) {
        return this.f43389b.b1(timeMillis, block, context);
    }

    @Override // f70.k0
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }
}
