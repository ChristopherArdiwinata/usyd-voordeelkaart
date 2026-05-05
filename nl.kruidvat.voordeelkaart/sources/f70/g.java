package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lf70/g;", "T", "Lf70/a;", "Lp30/h;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lf70/k1;", "eventLoop", "<init>", "(Lp30/h;Ljava/lang/Thread;Lf70/k1;)V", "", "state", "Ll30/j0;", "q", "(Ljava/lang/Object;)V", "g1", "()Ljava/lang/Object;", "d", "Ljava/lang/Thread;", "e", "Lf70/k1;", "", "m0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class g<T> extends a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k1 eventLoop;

    public g(p30.h hVar, Thread thread, k1 k1Var) {
        super(hVar, true, true);
        this.blockedThread = thread;
        this.eventLoop = k1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T g1() throws Throwable {
        c.a();
        try {
            k1 k1Var = this.eventLoop;
            if (k1Var != null) {
                k1.d2(k1Var, false, 1, null);
            }
            while (true) {
                try {
                    k1 k1Var2 = this.eventLoop;
                    long jG2 = k1Var2 != null ? k1Var2.g2() : Long.MAX_VALUE;
                    if (s()) {
                        break;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jG2);
                    if (Thread.interrupted()) {
                        w(new InterruptedException());
                    }
                } catch (Throwable th2) {
                    k1 k1Var3 = this.eventLoop;
                    if (k1Var3 != null) {
                        k1.Y1(k1Var3, false, 1, null);
                    }
                    throw th2;
                }
            }
            k1 k1Var4 = this.eventLoop;
            if (k1Var4 != null) {
                k1.Y1(k1Var4, false, 1, null);
            }
            c.a();
            T t11 = (T) h2.h(c0());
            c0 c0Var = t11 instanceof c0 ? (c0) t11 : null;
            if (c0Var == null) {
                return t11;
            }
            throw c0Var.cause;
        } catch (Throwable th3) {
            c.a();
            throw th3;
        }
    }

    @Override // f70.g2
    protected boolean m0() {
        return true;
    }

    @Override // f70.g2
    protected void q(Object state) {
        if (kotlin.jvm.internal.s.e(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        c.a();
        LockSupport.unpark(thread);
    }
}
