package af0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ve0.b0;
import ve0.d0;
import ve0.p;
import ve0.r;
import ve0.v;
import ve0.z;

/* JADX INFO: compiled from: RealCall.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013*\u0001W\u0018\u00002\u00020\u0001:\u0002FJB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\"H\u0000¢\u0006\u0004\b)\u0010$J\u001d\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J;\u0010:\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u00107\u001a\u0002002\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b:\u0010;J\u001b\u0010<\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b<\u0010\u0010J\u0011\u0010>\u001a\u0004\u0018\u00010=H\u0000¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\n¢\u0006\u0004\b@\u0010\fJ\u0017\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020\u0006H\u0000¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0006¢\u0006\u0004\bD\u0010!J\u000f\u0010E\u001a\u00020\u0018H\u0000¢\u0006\u0004\bE\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010M\u001a\u0004\bN\u0010!R\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u001a\u0010V\u001a\u00020R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010S\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010aR(\u00104\u001a\u0004\u0018\u0001032\b\u0010c\u001a\u0004\u0018\u0001038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010d\u001a\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010MR(\u0010k\u001a\u0004\u0018\u0001002\b\u0010c\u001a\u0004\u0018\u0001008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010MR\u0016\u0010m\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010MR\u0016\u0010n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR\u0016\u0010o\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0018\u00107\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR$\u0010r\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010d\u001a\u0004\bp\u0010f\"\u0004\bq\u00106¨\u0006s"}, d2 = {"Laf0/e;", "Lve0/e;", "Lve0/z;", "client", "Lve0/b0;", "originalRequest", "", "forWebSocket", "<init>", "(Lve0/z;Lve0/b0;Z)V", "Ll30/j0;", "e", "()V", "Ljava/io/IOException;", "E", "d", "(Ljava/io/IOException;)Ljava/io/IOException;", "cause", "C", "Lve0/v;", "url", "Lve0/a;", "j", "(Lve0/v;)Lve0/a;", "", m20.a.f49006c, "()Ljava/lang/String;", "i", "()Laf0/e;", "f", "()Lve0/b0;", "cancel", "g", "()Z", "Lve0/d0;", "h", "()Lve0/d0;", "Lve0/f;", "responseCallback", "I", "(Lve0/f;)V", "s", "request", "newExchangeFinder", "k", "(Lve0/b0;Z)V", "Lbf0/g;", "chain", "Laf0/c;", "t", "(Lbf0/g;)Laf0/c;", "Laf0/f;", "connection", "c", "(Laf0/f;)V", "exchange", "requestDone", "responseDone", "u", "(Laf0/c;ZZLjava/io/IOException;)Ljava/io/IOException;", "v", "Ljava/net/Socket;", "x", "()Ljava/net/Socket;", "B", "closeExchange", "l", "(Z)V", "y", "w", "a", "Lve0/z;", "m", "()Lve0/z;", "b", "Lve0/b0;", "r", "Z", "p", "Laf0/g;", "Laf0/g;", "connectionPool", "Lve0/r;", "Lve0/r;", "o", "()Lve0/r;", "eventListener", "af0/e$c", "Laf0/e$c;", "timeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executed", "", "Ljava/lang/Object;", "callStackTrace", "Laf0/d;", "Laf0/d;", "exchangeFinder", "<set-?>", "Laf0/f;", "n", "()Laf0/f;", "timeoutEarlyExit", "Laf0/c;", "q", "()Laf0/c;", "interceptorScopedExchange", "requestBodyOpen", "responseBodyOpen", "expectMoreExchanges", "canceled", "getConnectionToCancel", "z", "connectionToCancel", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements ve0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0 originalRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean forWebSocket;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c timeout;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean executed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Object callStackTrace;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private d exchangeFinder;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private f connection;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean timeoutEarlyExit;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private af0.c interceptorScopedExchange;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean requestBodyOpen;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean responseBodyOpen;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean expectMoreExchanges;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private volatile af0.c exchange;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private volatile f connectionToCancel;

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, d2 = {"Laf0/e$a;", "Ljava/lang/Runnable;", "Lve0/f;", "responseCallback", "<init>", "(Laf0/e;Lve0/f;)V", "Laf0/e;", "other", "Ll30/j0;", "e", "(Laf0/e$a;)V", "Ljava/util/concurrent/ExecutorService;", "executorService", "a", "(Ljava/util/concurrent/ExecutorService;)V", "run", "()V", "Lve0/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "<set-?>", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "()Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "", "d", "()Ljava/lang/String;", "host", "()Laf0/e;", "call", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ve0.f responseCallback;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private volatile AtomicInteger callsPerHost;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f2148c;

        public a(e eVar, ve0.f responseCallback) {
            s.i(responseCallback, "responseCallback");
            this.f2148c = eVar;
            this.responseCallback = responseCallback;
            this.callsPerHost = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            s.i(executorService, "executorService");
            p dispatcher = this.f2148c.getClient().getDispatcher();
            if (we0.d.f84115h && Thread.holdsLock(dispatcher)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + dispatcher);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e11) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e11);
                    this.f2148c.v(interruptedIOException);
                    this.responseCallback.c(this.f2148c, interruptedIOException);
                    this.f2148c.getClient().getDispatcher().f(this);
                }
            } catch (Throwable th2) {
                this.f2148c.getClient().getDispatcher().f(this);
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e getF2148c() {
            return this.f2148c;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        public final String d() {
            return this.f2148c.r().getUrl().getHost();
        }

        public final void e(a other) {
            s.i(other, "other");
            this.callsPerHost = other.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            Throwable th2;
            IOException e11;
            z client;
            String str = "OkHttp " + this.f2148c.w();
            e eVar = this.f2148c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.timeout.v();
                try {
                    try {
                        z11 = true;
                        try {
                            this.responseCallback.d(eVar, eVar.s());
                            client = eVar.getClient();
                        } catch (IOException e12) {
                            e11 = e12;
                            if (z11) {
                                ef0.h.INSTANCE.g().j("Callback failure for " + eVar.D(), 4, e11);
                            } else {
                                this.responseCallback.c(eVar, e11);
                            }
                            client = eVar.getClient();
                        } catch (Throwable th3) {
                            th2 = th3;
                            eVar.cancel();
                            if (!z11) {
                                IOException iOException = new IOException("canceled due to " + th2);
                                l30.g.a(iOException, th2);
                                this.responseCallback.c(eVar, iOException);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        eVar.getClient().getDispatcher().f(this);
                        throw th4;
                    }
                } catch (IOException e13) {
                    z11 = false;
                    e11 = e13;
                } catch (Throwable th5) {
                    z11 = false;
                    th2 = th5;
                }
                client.getDispatcher().f(this);
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Laf0/e$b;", "Ljava/lang/ref/WeakReference;", "Laf0/e;", "referent", "", "callStackTrace", "<init>", "(Laf0/e;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Object callStackTrace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            s.i(referent, "referent");
            this.callStackTrace = obj;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"af0/e$c", "Ljf0/c;", "Ll30/j0;", "B", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends jf0.c {
        c() {
        }

        @Override // jf0.c
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z client, b0 originalRequest, boolean z11) {
        s.i(client, "client");
        s.i(originalRequest, "originalRequest");
        this.client = client;
        this.originalRequest = originalRequest;
        this.forWebSocket = z11;
        this.connectionPool = client.getConnectionPool().getDelegate();
        this.eventListener = client.getEventListenerFactory().a(this);
        c cVar = new c();
        cVar.g(client.getCallTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = cVar;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
    }

    private final <E extends IOException> E C(E cause) {
        if (this.timeoutEarlyExit || !this.timeout.w()) {
            return cause;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String D() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getCanceled() ? "canceled " : "");
        sb2.append(this.forWebSocket ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(w());
        return sb2.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <E extends IOException> E d(E e11) {
        Socket socketX;
        boolean z11 = we0.d.f84115h;
        if (z11 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        f fVar = this.connection;
        if (fVar != null) {
            if (z11 && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketX = x();
            }
            if (this.connection == null) {
                if (socketX != null) {
                    we0.d.n(socketX);
                }
                this.eventListener.k(this, fVar);
            } else if (socketX != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        E e12 = (E) C(e11);
        if (e11 == null) {
            this.eventListener.c(this);
            return e12;
        }
        r rVar = this.eventListener;
        s.f(e12);
        rVar.d(this, e12);
        return e12;
    }

    private final void e() {
        this.callStackTrace = ef0.h.INSTANCE.g().h("response.body().close()");
        this.eventListener.e(this);
    }

    private final ve0.a j(v url) {
        SSLSocketFactory sSLSocketFactoryG;
        HostnameVerifier hostnameVerifier;
        ve0.g certificatePinner;
        if (url.getIsHttps()) {
            sSLSocketFactoryG = this.client.G();
            hostnameVerifier = this.client.getHostnameVerifier();
            certificatePinner = this.client.getCertificatePinner();
        } else {
            sSLSocketFactoryG = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new ve0.a(url.getHost(), url.getPort(), this.client.getDns(), this.client.getSocketFactory(), sSLSocketFactoryG, hostnameVerifier, certificatePinner, this.client.getProxyAuthenticator(), this.client.getProxy(), this.client.y(), this.client.m(), this.client.getProxySelector());
    }

    public final void B() {
        if (this.timeoutEarlyExit) {
            throw new IllegalStateException("Check failed.");
        }
        this.timeoutEarlyExit = true;
        this.timeout.w();
    }

    @Override // ve0.e
    public void I(ve0.f responseCallback) {
        s.i(responseCallback, "responseCallback");
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        e();
        this.client.getDispatcher().a(new a(this, responseCallback));
    }

    public final void c(f connection) {
        s.i(connection, "connection");
        if (!we0.d.f84115h || Thread.holdsLock(connection)) {
            if (this.connection != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.connection = connection;
            connection.o().add(new b(this, this.callStackTrace));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    @Override // ve0.e
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        af0.c cVar = this.exchange;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.connectionToCancel;
        if (fVar != null) {
            fVar.e();
        }
        this.eventListener.f(this);
    }

    @Override // ve0.e
    /* JADX INFO: renamed from: f, reason: from getter */
    public b0 getOriginalRequest() {
        return this.originalRequest;
    }

    @Override // ve0.e
    /* JADX INFO: renamed from: g, reason: from getter */
    public boolean getCanceled() {
        return this.canceled;
    }

    @Override // ve0.e
    public d0 h() {
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.timeout.v();
        e();
        try {
            this.client.getDispatcher().b(this);
            return s();
        } finally {
            this.client.getDispatcher().g(this);
        }
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.client, this.originalRequest, this.forWebSocket);
    }

    public final void k(b0 request, boolean newExchangeFinder) {
        s.i(request, "request");
        if (this.interceptorScopedExchange != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.responseBodyOpen) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            j0 j0Var = j0.f45804a;
        }
        if (newExchangeFinder) {
            this.exchangeFinder = new d(this.connectionPool, j(request.getUrl()), this, this.eventListener);
        }
    }

    public final void l(boolean closeExchange) {
        af0.c cVar;
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            j0 j0Var = j0.f45804a;
        }
        if (closeExchange && (cVar = this.exchange) != null) {
            cVar.d();
        }
        this.interceptorScopedExchange = null;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final z getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final f getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final r getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final af0.c getInterceptorScopedExchange() {
        return this.interceptorScopedExchange;
    }

    public final b0 r() {
        return this.originalRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ve0.d0 s() throws java.io.IOException {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            ve0.z r0 = r10.client
            java.util.List r0 = r0.v()
            kotlin.collections.u.D(r2, r0)
            bf0.j r0 = new bf0.j
            ve0.z r1 = r10.client
            r0.<init>(r1)
            r2.add(r0)
            bf0.a r0 = new bf0.a
            ve0.z r1 = r10.client
            ve0.n r1 = r1.getCookieJar()
            r0.<init>(r1)
            r2.add(r0)
            ye0.a r0 = new ye0.a
            ve0.z r1 = r10.client
            r1.e()
            r9 = 0
            r0.<init>(r9)
            r2.add(r0)
            af0.a r0 = af0.a.f2095a
            r2.add(r0)
            boolean r0 = r10.forWebSocket
            if (r0 != 0) goto L46
            ve0.z r0 = r10.client
            java.util.List r0 = r0.w()
            kotlin.collections.u.D(r2, r0)
        L46:
            bf0.b r0 = new bf0.b
            boolean r1 = r10.forWebSocket
            r0.<init>(r1)
            r2.add(r0)
            bf0.g r0 = new bf0.g
            ve0.b0 r5 = r10.originalRequest
            ve0.z r1 = r10.client
            int r6 = r1.getConnectTimeoutMillis()
            ve0.z r1 = r10.client
            int r7 = r1.getReadTimeoutMillis()
            ve0.z r1 = r10.client
            int r8 = r1.getWriteTimeoutMillis()
            r3 = 0
            r4 = 0
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r2 = 0
            ve0.b0 r3 = r1.originalRequest     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            ve0.d0 r0 = r0.a(r3)     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            boolean r3 = r10.getCanceled()     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            if (r3 != 0) goto L7d
            r10.v(r9)
            return r0
        L7d:
            we0.d.m(r0)     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            java.lang.String r3 = "Canceled"
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
            throw r0     // Catch: java.lang.Throwable -> L88 java.io.IOException -> L8a
        L88:
            r0 = move-exception
            goto L96
        L8a:
            r0 = move-exception
            r2 = 1
            java.io.IOException r0 = r10.v(r0)     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            kotlin.jvm.internal.s.g(r0, r3)     // Catch: java.lang.Throwable -> L88
            throw r0     // Catch: java.lang.Throwable -> L88
        L96:
            if (r2 != 0) goto L9b
            r10.v(r9)
        L9b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: af0.e.s():ve0.d0");
    }

    public final af0.c t(bf0.g chain) throws IOException {
        s.i(chain, "chain");
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            if (this.responseBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            j0 j0Var = j0.f45804a;
        }
        d dVar = this.exchangeFinder;
        s.f(dVar);
        af0.c cVar = new af0.c(this, this.eventListener, dVar, dVar.a(this.client, chain));
        this.interceptorScopedExchange = cVar;
        this.exchange = cVar;
        synchronized (this) {
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
        }
        if (this.canceled) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public final <E extends IOException> E u(af0.c exchange, boolean requestDone, boolean responseDone, E e11) {
        boolean z11;
        boolean z12;
        s.i(exchange, "exchange");
        if (s.e(exchange, this.exchange)) {
            synchronized (this) {
                z11 = false;
                if (requestDone) {
                    try {
                        if (!this.requestBodyOpen) {
                            if (responseDone || !this.responseBodyOpen) {
                                z12 = false;
                            }
                            j0 j0Var = j0.f45804a;
                        }
                        if (requestDone) {
                            this.requestBodyOpen = false;
                        }
                        if (responseDone) {
                            this.responseBodyOpen = false;
                        }
                        boolean z13 = this.requestBodyOpen;
                        boolean z14 = (z13 || this.responseBodyOpen) ? false : true;
                        if (!z13 && !this.responseBodyOpen && !this.expectMoreExchanges) {
                            z11 = true;
                        }
                        z12 = z11;
                        z11 = z14;
                        j0 j0Var2 = j0.f45804a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (responseDone) {
                    }
                    z12 = false;
                    j0 j0Var22 = j0.f45804a;
                }
            }
            if (z11) {
                this.exchange = null;
                f fVar = this.connection;
                if (fVar != null) {
                    fVar.t();
                }
            }
            if (z12) {
                return (E) d(e11);
            }
        }
        return e11;
    }

    public final IOException v(IOException e11) {
        boolean z11;
        synchronized (this) {
            try {
                z11 = false;
                if (this.expectMoreExchanges) {
                    this.expectMoreExchanges = false;
                    if (!this.requestBodyOpen && !this.responseBodyOpen) {
                        z11 = true;
                    }
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11 ? d(e11) : e11;
    }

    public final String w() {
        return this.originalRequest.getUrl().r();
    }

    public final Socket x() {
        f fVar = this.connection;
        s.f(fVar);
        if (we0.d.f84115h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List<Reference<e>> listO = fVar.o();
        Iterator<Reference<e>> it = listO.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (s.e(it.next().get(), this)) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listO.remove(i11);
        this.connection = null;
        if (listO.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.connectionPool.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }

    public final boolean y() {
        d dVar = this.exchangeFinder;
        s.f(dVar);
        return dVar.e();
    }

    public final void z(f fVar) {
        this.connectionToCancel = fVar;
    }
}
