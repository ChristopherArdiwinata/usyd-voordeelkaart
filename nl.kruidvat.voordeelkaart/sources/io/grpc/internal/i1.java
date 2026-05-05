package io.grpc.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ManagedChannelOrphanWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
final class i1 extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReferenceQueue<i1> f39226c = new ReferenceQueue<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<a, a> f39227d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f39228e = Logger.getLogger(i1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f39229b;

    /* JADX INFO: compiled from: ManagedChannelOrphanWrapper.java */
    static final class a extends WeakReference<i1> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final boolean f39230f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final RuntimeException f39231g = e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReferenceQueue<i1> f39232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ConcurrentMap<a, a> f39233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f39234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Reference<RuntimeException> f39235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicBoolean f39236e;

        a(i1 i1Var, c30.g0 g0Var, ReferenceQueue<i1> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
            super(i1Var, referenceQueue);
            this.f39236e = new AtomicBoolean();
            this.f39235d = new SoftReference(f39230f ? new RuntimeException("ManagedChannel allocation site") : f39231g);
            this.f39234c = g0Var.toString();
            this.f39232a = referenceQueue;
            this.f39233b = concurrentMap;
            concurrentMap.put(this, this);
            b(referenceQueue);
        }

        static int b(ReferenceQueue<i1> referenceQueue) {
            int i11 = 0;
            while (true) {
                a aVar = (a) referenceQueue.poll();
                if (aVar == null) {
                    return i11;
                }
                RuntimeException runtimeException = aVar.f39235d.get();
                aVar.c();
                if (!aVar.f39236e.get()) {
                    i11++;
                    Level level = Level.SEVERE;
                    if (i1.f39228e.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(i1.f39228e.getName());
                        logRecord.setParameters(new Object[]{aVar.f39234c});
                        logRecord.setThrown(runtimeException);
                        i1.f39228e.log(logRecord);
                    }
                }
            }
        }

        private void c() {
            super.clear();
            this.f39233b.remove(this);
            this.f39235d.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            if (this.f39236e.getAndSet(true)) {
                return;
            }
            clear();
        }

        private static RuntimeException e() {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            return runtimeException;
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            c();
            b(this.f39232a);
        }
    }

    i1(c30.g0 g0Var) {
        this(g0Var, f39226c, f39227d);
    }

    @Override // io.grpc.internal.m0, c30.g0
    public c30.g0 l() {
        this.f39229b.d();
        return super.l();
    }

    i1(c30.g0 g0Var, ReferenceQueue<i1> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
        super(g0Var);
        this.f39229b = new a(this, g0Var, referenceQueue, concurrentMap);
    }
}
