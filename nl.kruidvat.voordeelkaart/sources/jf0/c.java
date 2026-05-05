package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006("}, d2 = {"Ljf0/c;", "Ljf0/o0;", "<init>", "()V", "", "now", "y", "(J)J", "Ll30/j0;", "v", "", "w", "()Z", "B", "Ljf0/m0;", "sink", "z", "(Ljf0/m0;)Ljf0/m0;", "Ljf0/n0;", "source", "A", "(Ljf0/n0;)Ljf0/n0;", "Ljava/io/IOException;", "cause", "p", "(Ljava/io/IOException;)Ljava/io/IOException;", "x", "", "f", "I", "state", "g", "Ljf0/c;", "next", "h", "J", "timeoutAt", "i", "b", "a", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class c extends o0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f41987i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f41988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f41989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f41990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f41991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c f41992n;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private c next;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long timeoutAt;

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010#\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0014\u0010$\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Ljf0/c$a;", "", "<init>", "()V", "Ljf0/c;", "node", "", "timeoutNanos", "", "hasDeadline", "Ll30/j0;", "f", "(Ljf0/c;JZ)V", "g", "(Ljf0/c;)V", "c", "()Ljf0/c;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "d", "()Ljava/util/concurrent/locks/Condition;", "", "TIMEOUT_WRITE_SIZE", "I", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "STATE_CANCELED", "head", "Ljf0/c;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(c node, long timeoutNanos, boolean hasDeadline) {
            if (c.f41992n == null) {
                c.f41992n = new c();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (timeoutNanos != 0 && hasDeadline) {
                node.timeoutAt = Math.min(timeoutNanos, node.c() - jNanoTime) + jNanoTime;
            } else if (timeoutNanos != 0) {
                node.timeoutAt = timeoutNanos + jNanoTime;
            } else {
                if (!hasDeadline) {
                    throw new AssertionError();
                }
                node.timeoutAt = node.c();
            }
            long jY = node.y(jNanoTime);
            c cVar = c.f41992n;
            kotlin.jvm.internal.s.f(cVar);
            while (cVar.next != null) {
                c cVar2 = cVar.next;
                kotlin.jvm.internal.s.f(cVar2);
                if (jY < cVar2.y(jNanoTime)) {
                    break;
                }
                cVar = cVar.next;
                kotlin.jvm.internal.s.f(cVar);
            }
            node.next = cVar.next;
            cVar.next = node;
            if (cVar == c.f41992n) {
                d().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(c node) {
            for (c cVar = c.f41992n; cVar != null; cVar = cVar.next) {
                if (cVar.next == node) {
                    cVar.next = node.next;
                    node.next = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        public final c c() throws InterruptedException {
            c cVar = c.f41992n;
            kotlin.jvm.internal.s.f(cVar);
            c cVar2 = cVar.next;
            if (cVar2 == null) {
                long jNanoTime = System.nanoTime();
                d().await(c.f41990l, TimeUnit.MILLISECONDS);
                c cVar3 = c.f41992n;
                kotlin.jvm.internal.s.f(cVar3);
                if (cVar3.next != null || System.nanoTime() - jNanoTime < c.f41991m) {
                    return null;
                }
                return c.f41992n;
            }
            long jY = cVar2.y(System.nanoTime());
            if (jY > 0) {
                d().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            c cVar4 = c.f41992n;
            kotlin.jvm.internal.s.f(cVar4);
            cVar4.next = cVar2.next;
            cVar2.next = null;
            cVar2.state = 2;
            return cVar2;
        }

        public final Condition d() {
            return c.f41989k;
        }

        public final ReentrantLock e() {
            return c.f41988j;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Ljf0/c$b;", "Ljava/lang/Thread;", "<init>", "()V", "Ll30/j0;", "run", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLockE;
            c cVarC;
            while (true) {
                try {
                    reentrantLockE = c.f41987i.e();
                    reentrantLockE.lock();
                    try {
                        cVarC = c.f41987i.c();
                    } finally {
                        reentrantLockE.unlock();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
                if (cVarC == c.f41992n) {
                    a unused2 = c.f41987i;
                    c.f41992n = null;
                    return;
                } else {
                    l30.j0 j0Var = l30.j0.f45804a;
                    reentrantLockE.unlock();
                    if (cVarC != null) {
                        cVarC.B();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: jf0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jf0/c$c", "Ljf0/m0;", "Ljf0/e;", "source", "", "byteCount", "Ll30/j0;", "c0", "(Ljf0/e;J)V", "flush", "()V", "close", "Ljf0/c;", "e", "()Ljf0/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0594c implements m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f41997b;

        C0594c(m0 m0Var) {
            this.f41997b = m0Var;
        }

        @Override // jf0.m0
        public void c0(e source, long byteCount) throws IOException {
            kotlin.jvm.internal.s.i(source, "source");
            jf0.b.b(source.getSize(), 0L, byteCount);
            while (true) {
                long j11 = 0;
                if (byteCount <= 0) {
                    return;
                }
                j0 j0Var = source.head;
                kotlin.jvm.internal.s.f(j0Var);
                while (true) {
                    if (j11 >= 65536) {
                        break;
                    }
                    j11 += (long) (j0Var.limit - j0Var.pos);
                    if (j11 >= byteCount) {
                        j11 = byteCount;
                        break;
                    } else {
                        j0Var = j0Var.next;
                        kotlin.jvm.internal.s.f(j0Var);
                    }
                }
                c cVar = c.this;
                m0 m0Var = this.f41997b;
                cVar.v();
                try {
                    try {
                        m0Var.c0(source, j11);
                        l30.j0 j0Var2 = l30.j0.f45804a;
                        if (cVar.w()) {
                            throw cVar.p(null);
                        }
                        byteCount -= j11;
                    } catch (IOException e11) {
                        if (!cVar.w()) {
                            throw e11;
                        }
                        throw cVar.p(e11);
                    }
                } catch (Throwable th2) {
                    cVar.w();
                    throw th2;
                }
            }
        }

        @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            c cVar = c.this;
            m0 m0Var = this.f41997b;
            cVar.v();
            try {
                m0Var.close();
                l30.j0 j0Var = l30.j0.f45804a;
                if (cVar.w()) {
                    throw cVar.p(null);
                }
            } catch (IOException e11) {
                if (!cVar.w()) {
                    throw e11;
                }
                throw cVar.p(e11);
            } finally {
                cVar.w();
            }
        }

        @Override // jf0.m0
        /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
        public c o() {
            return c.this;
        }

        @Override // jf0.m0, java.io.Flushable
        public void flush() throws IOException {
            c cVar = c.this;
            m0 m0Var = this.f41997b;
            cVar.v();
            try {
                m0Var.flush();
                l30.j0 j0Var = l30.j0.f45804a;
                if (cVar.w()) {
                    throw cVar.p(null);
                }
            } catch (IOException e11) {
                if (!cVar.w()) {
                    throw e11;
                }
                throw cVar.p(e11);
            } finally {
                cVar.w();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f41997b + ')';
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"jf0/c$d", "Ljf0/n0;", "Ljf0/e;", "sink", "", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ll30/j0;", "close", "()V", "Ljf0/c;", "e", "()Ljf0/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f41999b;

        d(n0 n0Var) {
            this.f41999b = n0Var;
        }

        @Override // jf0.n0
        public long H1(e sink, long byteCount) throws IOException {
            kotlin.jvm.internal.s.i(sink, "sink");
            c cVar = c.this;
            n0 n0Var = this.f41999b;
            cVar.v();
            try {
                long jH1 = n0Var.H1(sink, byteCount);
                if (cVar.w()) {
                    throw cVar.p(null);
                }
                return jH1;
            } catch (IOException e11) {
                if (cVar.w()) {
                    throw cVar.p(e11);
                }
                throw e11;
            } finally {
                cVar.w();
            }
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            c cVar = c.this;
            n0 n0Var = this.f41999b;
            cVar.v();
            try {
                n0Var.close();
                l30.j0 j0Var = l30.j0.f45804a;
                if (cVar.w()) {
                    throw cVar.p(null);
                }
            } catch (IOException e11) {
                if (!cVar.w()) {
                    throw e11;
                }
                throw cVar.p(e11);
            } finally {
                cVar.w();
            }
        }

        @Override // jf0.n0
        /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
        public c o() {
            return c.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f41999b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f41988j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.s.h(conditionNewCondition, "newCondition(...)");
        f41989k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f41990l = millis;
        f41991m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long now) {
        return this.timeoutAt - now;
    }

    public final n0 A(n0 source) {
        kotlin.jvm.internal.s.i(source, "source");
        return new d(source);
    }

    public final IOException p(IOException cause) {
        return x(cause);
    }

    public final void v() {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            ReentrantLock reentrantLock = f41988j;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                f41987i.f(this, timeoutNanos, hasDeadline);
                l30.j0 j0Var = l30.j0.f45804a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean w() {
        ReentrantLock reentrantLock = f41988j;
        reentrantLock.lock();
        try {
            int i11 = this.state;
            this.state = 0;
            if (i11 != 1) {
                return i11 == 2;
            }
            f41987i.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException x(IOException cause) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    public final m0 z(m0 sink) {
        kotlin.jvm.internal.s.i(sink, "sink");
        return new C0594c(sink);
    }

    protected void B() {
    }
}
