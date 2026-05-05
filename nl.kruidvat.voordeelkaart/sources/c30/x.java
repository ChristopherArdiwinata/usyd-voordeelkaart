package c30;

import java.security.cert.Certificate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: InternalChannelz.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f12247f = Logger.getLogger(x.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final x f12248g = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentNavigableMap<Long, b0<Object>> f12249a = new ConcurrentSkipListMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentNavigableMap<Long, b0<Object>> f12250b = new ConcurrentSkipListMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<Long, b0<Object>> f12251c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentMap<Long, b0<Object>> f12252d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentMap<Long, Object> f12253e = new ConcurrentHashMap();

    /* JADX INFO: compiled from: InternalChannelz.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f12254a;

        public b(c cVar) {
            this.f12254a = (c) ct.o.n(cVar);
        }
    }

    /* JADX INFO: compiled from: InternalChannelz.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Certificate f12256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Certificate f12257c;

        public c(SSLSession sSLSession) {
            String cipherSuite = sSLSession.getCipherSuite();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            Certificate certificate = null;
            Certificate certificate2 = localCertificates != null ? localCertificates[0] : null;
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                if (peerCertificates != null) {
                    certificate = peerCertificates[0];
                }
            } catch (SSLPeerUnverifiedException e11) {
                x.f12247f.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e11);
            }
            this.f12255a = cipherSuite;
            this.f12256b = certificate2;
            this.f12257c = certificate;
        }
    }

    private static <T extends b0<?>> void b(Map<Long, T> map, T t11) {
        map.put(Long.valueOf(t11.d().d()), t11);
    }

    public static long f(e0 e0Var) {
        return e0Var.d().d();
    }

    public static x g() {
        return f12248g;
    }

    private static <T extends b0<?>> void h(Map<Long, T> map, T t11) {
        map.remove(Long.valueOf(f(t11)));
    }

    public void c(b0<Object> b0Var) {
        b(this.f12252d, b0Var);
    }

    public void d(b0<Object> b0Var) {
        b(this.f12250b, b0Var);
    }

    public void e(b0<Object> b0Var) {
        b(this.f12251c, b0Var);
    }

    public void i(b0<Object> b0Var) {
        h(this.f12252d, b0Var);
    }

    public void j(b0<Object> b0Var) {
        h(this.f12250b, b0Var);
    }

    public void k(b0<Object> b0Var) {
        h(this.f12251c, b0Var);
    }
}
