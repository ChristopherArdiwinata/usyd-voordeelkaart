package af0;

import af0.i;
import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import ve0.f0;
import ve0.r;
import ve0.v;
import ve0.z;

/* JADX INFO: compiled from: ExchangeFinder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010(J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00107R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00109R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Laf0/d;", "", "Laf0/g;", "connectionPool", "Lve0/a;", "address", "Laf0/e;", "call", "Lve0/r;", "eventListener", "<init>", "(Laf0/g;Lve0/a;Laf0/e;Lve0/r;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "", "connectionRetryEnabled", "doExtensiveHealthChecks", "Laf0/f;", "c", "(IIIIZZ)Laf0/f;", "b", "(IIIIZ)Laf0/f;", "Lve0/f0;", "f", "()Lve0/f0;", "Lve0/z;", "client", "Lbf0/g;", "chain", "Lbf0/d;", "a", "(Lve0/z;Lbf0/g;)Lbf0/d;", "Ljava/io/IOException;", "e", "Ll30/j0;", "h", "(Ljava/io/IOException;)V", "()Z", "Lve0/v;", "url", "g", "(Lve0/v;)Z", "Laf0/g;", "Lve0/a;", "d", "()Lve0/a;", "Laf0/e;", "Lve0/r;", "Laf0/i$b;", "Laf0/i$b;", "routeSelection", "Laf0/i;", "Laf0/i;", "routeSelector", "I", "refusedStreamCount", "connectionShutdownCount", "i", "otherFailureCount", "j", "Lve0/f0;", "nextRouteToTry", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ve0.a address;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e call;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private i.b routeSelection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private i routeSelector;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int refusedStreamCount;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int connectionShutdownCount;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int otherFailureCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private f0 nextRouteToTry;

    public d(g connectionPool, ve0.a address, e call, r eventListener) {
        s.i(connectionPool, "connectionPool");
        s.i(address, "address");
        s.i(call, "call");
        s.i(eventListener, "eventListener");
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final af0.f b(int r13, int r14, int r15, int r16, boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af0.d.b(int, int, int, int, boolean):af0.f");
    }

    private final f c(int connectTimeout, int readTimeout, int writeTimeout, int pingIntervalMillis, boolean connectionRetryEnabled, boolean doExtensiveHealthChecks) throws IOException {
        while (true) {
            f fVarB = b(connectTimeout, readTimeout, writeTimeout, pingIntervalMillis, connectionRetryEnabled);
            boolean z11 = connectionRetryEnabled;
            int i11 = pingIntervalMillis;
            int i12 = writeTimeout;
            int i13 = readTimeout;
            int i14 = connectTimeout;
            if (fVarB.v(doExtensiveHealthChecks)) {
                return fVarB;
            }
            fVarB.z();
            if (this.nextRouteToTry == null) {
                i.b bVar = this.routeSelection;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    i iVar = this.routeSelector;
                    if (!(iVar != null ? iVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            connectTimeout = i14;
            readTimeout = i13;
            writeTimeout = i12;
            pingIntervalMillis = i11;
            connectionRetryEnabled = z11;
        }
    }

    private final f0 f() {
        f connection;
        if (this.refusedStreamCount > 1 || this.connectionShutdownCount > 1 || this.otherFailureCount > 0 || (connection = this.call.getConnection()) == null) {
            return null;
        }
        synchronized (connection) {
            if (connection.getRouteFailureCount() != 0) {
                return null;
            }
            if (we0.d.j(connection.getRoute().getAddress().getUrl(), this.address.getUrl())) {
                return connection.getRoute();
            }
            return null;
        }
    }

    public final bf0.d a(z client, bf0.g chain) {
        s.i(client, "client");
        s.i(chain, "chain");
        try {
        } catch (IOException e11) {
            e = e11;
        } catch (RouteException e12) {
            e = e12;
        }
        try {
            return c(chain.getConnectTimeoutMillis(), chain.getReadTimeoutMillis(), chain.getWriteTimeoutMillis(), client.getPingIntervalMillis(), client.getRetryOnConnectionFailure(), !s.e(chain.j().getMethod(), "GET")).x(client, chain);
        } catch (IOException e13) {
            e = e13;
            IOException iOException = e;
            h(iOException);
            throw new RouteException(iOException);
        } catch (RouteException e14) {
            e = e14;
            RouteException routeException = e;
            h(routeException.getLastConnectException());
            throw routeException;
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ve0.a getAddress() {
        return this.address;
    }

    public final boolean e() {
        i iVar;
        if (this.refusedStreamCount == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
            return false;
        }
        if (this.nextRouteToTry != null) {
            return true;
        }
        f0 f0VarF = f();
        if (f0VarF != null) {
            this.nextRouteToTry = f0VarF;
            return true;
        }
        i.b bVar = this.routeSelection;
        if ((bVar == null || !bVar.b()) && (iVar = this.routeSelector) != null) {
            return iVar.a();
        }
        return true;
    }

    public final boolean g(v url) {
        s.i(url, "url");
        v url2 = this.address.getUrl();
        return url.getPort() == url2.getPort() && s.e(url.getHost(), url2.getHost());
    }

    public final void h(IOException e11) {
        s.i(e11, "e");
        this.nextRouteToTry = null;
        if ((e11 instanceof StreamResetException) && ((StreamResetException) e11).errorCode == df0.a.REFUSED_STREAM) {
            this.refusedStreamCount++;
        } else if (e11 instanceof ConnectionShutdownException) {
            this.connectionShutdownCount++;
        } else {
            this.otherFailureCount++;
        }
    }
}
