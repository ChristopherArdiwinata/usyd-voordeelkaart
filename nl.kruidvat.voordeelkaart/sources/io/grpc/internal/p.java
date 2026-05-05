package io.grpc.internal;

import c30.y;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ChannelTracer.java */
/* JADX INFO: loaded from: classes5.dex */
final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Logger f39370f = Logger.getLogger(c30.d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39371a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c30.c0 f39372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<c30.y> f39373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f39374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39375e;

    /* JADX INFO: compiled from: ChannelTracer.java */
    class a extends ArrayDeque<c30.y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39376a;

        a(int i11) {
            this.f39376a = i11;
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(c30.y yVar) {
            if (size() == this.f39376a) {
                removeFirst();
            }
            p.a(p.this);
            return super.add(yVar);
        }
    }

    /* JADX INFO: compiled from: ChannelTracer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39378a;

        static {
            int[] iArr = new int[y.b.values().length];
            f39378a = iArr;
            try {
                iArr[y.b.CT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39378a[y.b.CT_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    p(c30.c0 c0Var, int i11, long j11, String str) {
        ct.o.o(str, OTUXParamsKeys.OT_UX_DESCRIPTION);
        this.f39372b = (c30.c0) ct.o.o(c0Var, "logId");
        if (i11 > 0) {
            this.f39373c = new a(i11);
        } else {
            this.f39373c = null;
        }
        this.f39374d = j11;
        e(new y.a().b(str + " created").c(y.b.CT_INFO).e(j11).a());
    }

    static /* synthetic */ int a(p pVar) {
        int i11 = pVar.f39375e;
        pVar.f39375e = i11 + 1;
        return i11;
    }

    static void d(c30.c0 c0Var, Level level, String str) {
        Logger logger = f39370f;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + c0Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    c30.c0 b() {
        return this.f39372b;
    }

    boolean c() {
        boolean z11;
        synchronized (this.f39371a) {
            z11 = this.f39373c != null;
        }
        return z11;
    }

    void e(c30.y yVar) {
        int i11 = b.f39378a[yVar.f12259b.ordinal()];
        Level level = i11 != 1 ? i11 != 2 ? Level.FINEST : Level.FINER : Level.FINE;
        f(yVar);
        d(this.f39372b, level, yVar.f12258a);
    }

    void f(c30.y yVar) {
        synchronized (this.f39371a) {
            try {
                Collection<c30.y> collection = this.f39373c;
                if (collection != null) {
                    collection.add(yVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
