package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u0011\u0010*\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\fR\u0011\u0010,\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\f¨\u0006-"}, d2 = {"Lf70/k1;", "Lf70/k0;", "<init>", "()V", "", "unconfined", "", "Z1", "(Z)J", "g2", "()J", "h2", "()Z", "i2", "Lf70/b1;", "task", "Ll30/j0;", "a2", "(Lf70/b1;)V", "c2", "(Z)V", "X1", "", "parallelism", "", "name", "V1", "(ILjava/lang/String;)Lf70/k0;", "shutdown", "b", "J", "useCount", "c", "Z", "shared", "Lkotlin/collections/m;", "d", "Lkotlin/collections/m;", "unconfinedQueue", "b2", "nextTime", "e2", "isUnconfinedLoopActive", "f2", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k1 extends k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private kotlin.collections.m<b1<?>> unconfinedQueue;

    public static /* synthetic */ void Y1(k1 k1Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        k1Var.X1(z11);
    }

    private final long Z1(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void d2(k1 k1Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        k1Var.c2(z11);
    }

    @Override // f70.k0
    public final k0 V1(int parallelism, String name) {
        k70.l.a(parallelism);
        return k70.l.b(this, name);
    }

    public final void X1(boolean unconfined) {
        long jZ1 = this.useCount - Z1(unconfined);
        this.useCount = jZ1;
        if (jZ1 <= 0 && this.shared) {
            shutdown();
        }
    }

    public final void a2(b1<?> task) {
        kotlin.collections.m<b1<?>> mVar = this.unconfinedQueue;
        if (mVar == null) {
            mVar = new kotlin.collections.m<>();
            this.unconfinedQueue = mVar;
        }
        mVar.addLast(task);
    }

    protected long b2() {
        kotlin.collections.m<b1<?>> mVar = this.unconfinedQueue;
        return (mVar == null || mVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void c2(boolean unconfined) {
        this.useCount += Z1(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    public final boolean e2() {
        return this.useCount >= Z1(true);
    }

    public final boolean f2() {
        kotlin.collections.m<b1<?>> mVar = this.unconfinedQueue;
        if (mVar != null) {
            return mVar.isEmpty();
        }
        return true;
    }

    public long g2() {
        return !h2() ? Long.MAX_VALUE : 0L;
    }

    public final boolean h2() {
        b1<?> b1VarR;
        kotlin.collections.m<b1<?>> mVar = this.unconfinedQueue;
        if (mVar == null || (b1VarR = mVar.r()) == null) {
            return false;
        }
        b1VarR.run();
        return true;
    }

    public boolean i2() {
        return false;
    }

    public void shutdown() {
    }
}
