package io.grpc.internal;

import c30.w;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ProxyDetectorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
class x1 implements c30.k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f39583d = Logger.getLogger(x1.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f39584e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ct.u<ProxySelector> f39585f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ct.u<ProxySelector> f39586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f39587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f39588c;

    /* JADX INFO: compiled from: ProxyDetectorImpl.java */
    class a implements c {
        a() {
        }

        @Override // io.grpc.internal.x1.c
        public PasswordAuthentication a(String str, InetAddress inetAddress, int i11, String str2, String str3, String str4) {
            URL url;
            try {
                url = new URL(str2, str, i11, "");
            } catch (MalformedURLException unused) {
                x1.f39583d.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{str2, str});
                url = null;
            }
            return Authenticator.requestPasswordAuthentication(str, inetAddress, i11, str2, str3, str4, url, Authenticator.RequestorType.PROXY);
        }
    }

    /* JADX INFO: compiled from: ProxyDetectorImpl.java */
    class b implements ct.u<ProxySelector> {
        b() {
        }

        @Override // ct.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ProxySelector get() {
            return ProxySelector.getDefault();
        }
    }

    /* JADX INFO: compiled from: ProxyDetectorImpl.java */
    interface c {
        PasswordAuthentication a(String str, InetAddress inetAddress, int i11, String str2, String str3, String str4);
    }

    public x1() {
        this(f39585f, f39584e, System.getenv("GRPC_PROXY_EXP"));
    }

    private c30.j0 c(InetSocketAddress inetSocketAddress) throws IOException {
        try {
            try {
                URI uri = new URI(Constants.SCHEME, null, r0.i(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
                ProxySelector proxySelector = this.f39586a.get();
                if (proxySelector == null) {
                    f39583d.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> listSelect = proxySelector.select(uri);
                if (listSelect.size() > 1) {
                    f39583d.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = listSelect.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress2 = (InetSocketAddress) proxy.address();
                PasswordAuthentication passwordAuthenticationA = this.f39587b.a(r0.i(inetSocketAddress2), inetSocketAddress2.getAddress(), inetSocketAddress2.getPort(), Constants.SCHEME, "", null);
                if (inetSocketAddress2.isUnresolved()) {
                    inetSocketAddress2 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress2.getHostName()), inetSocketAddress2.getPort());
                }
                w.b bVarC = c30.w.e().d(inetSocketAddress).c(inetSocketAddress2);
                if (passwordAuthenticationA == null) {
                    return bVarC.a();
                }
                return bVarC.e(passwordAuthenticationA.getUserName()).b(passwordAuthenticationA.getPassword() != null ? new String(passwordAuthenticationA.getPassword()) : null).a();
            } catch (URISyntaxException e11) {
                f39583d.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e11);
                return null;
            }
        } catch (Throwable th2) {
            f39583d.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th2);
            return null;
        }
    }

    private static InetSocketAddress d(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(":", 2);
        int i11 = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
        f39583d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        return new InetSocketAddress(strArrSplit[0], i11);
    }

    @Override // c30.k0
    public c30.j0 a(SocketAddress socketAddress) throws IOException {
        if (socketAddress instanceof InetSocketAddress) {
            return this.f39588c != null ? c30.w.e().c(this.f39588c).d((InetSocketAddress) socketAddress).a() : c((InetSocketAddress) socketAddress);
        }
        return null;
    }

    x1(ct.u<ProxySelector> uVar, c cVar, String str) {
        this.f39586a = (ct.u) ct.o.n(uVar);
        this.f39587b = (c) ct.o.n(cVar);
        if (str != null) {
            this.f39588c = d(str);
        } else {
            this.f39588c = null;
        }
    }
}
