package tb;

import app.cash.paykit.core.utils.ThreadPurpose;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SingleThreadManagerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, d2 = {"Ltb/d;", "Ltb/c;", "Lub/b;", "logger", "<init>", "(Lub/b;)V", "Lapp/cash/paykit/core/utils/ThreadPurpose;", "purpose", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Thread;", "c", "(Lapp/cash/paykit/core/utils/ThreadPurpose;Ljava/lang/Runnable;)Ljava/lang/Thread;", "Ll30/j0;", "a", "(Lapp/cash/paykit/core/utils/ThreadPurpose;)V", "b", "()V", "Lub/b;", "", "Ljava/util/Map;", "threads", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ub.b logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<ThreadPurpose, Thread> threads;

    public d(ub.b logger) {
        s.i(logger, "logger");
        this.logger = logger;
        this.threads = new LinkedHashMap();
    }

    @Override // tb.c
    public void a(ThreadPurpose purpose) {
        s.i(purpose, "purpose");
        try {
            try {
                Thread thread = this.threads.get(purpose);
                if (thread != null) {
                    thread.interrupt();
                }
            } catch (Exception e11) {
                this.logger.a("SingleThreadManager", "Failed to interrupt thread: " + purpose.name(), e11);
            }
        } finally {
            this.threads.put(purpose, null);
        }
    }

    @Override // tb.c
    public void b() {
        Iterator<T> it = this.threads.keySet().iterator();
        while (it.hasNext()) {
            a((ThreadPurpose) it.next());
        }
    }

    @Override // tb.c
    public Thread c(ThreadPurpose purpose, Runnable runnable) {
        s.i(purpose, "purpose");
        s.i(runnable, "runnable");
        a(purpose);
        Thread thread = new Thread(runnable, purpose.name());
        this.threads.put(purpose, thread);
        return thread;
    }
}
