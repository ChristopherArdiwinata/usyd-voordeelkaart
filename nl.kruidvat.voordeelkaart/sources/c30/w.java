package c30;

import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: compiled from: HttpConnectProxiedSocketAddress.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SocketAddress f12239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InetSocketAddress f12240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12242d;

    /* JADX INFO: compiled from: HttpConnectProxiedSocketAddress.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SocketAddress f12243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InetSocketAddress f12244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f12245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f12246d;

        public w a() {
            return new w(this.f12243a, this.f12244b, this.f12245c, this.f12246d);
        }

        public b b(String str) {
            this.f12246d = str;
            return this;
        }

        public b c(SocketAddress socketAddress) {
            this.f12243a = (SocketAddress) ct.o.o(socketAddress, "proxyAddress");
            return this;
        }

        public b d(InetSocketAddress inetSocketAddress) {
            this.f12244b = (InetSocketAddress) ct.o.o(inetSocketAddress, "targetAddress");
            return this;
        }

        public b e(String str) {
            this.f12245c = str;
            return this;
        }

        private b() {
        }
    }

    public static b e() {
        return new b();
    }

    public String a() {
        return this.f12242d;
    }

    public SocketAddress b() {
        return this.f12239a;
    }

    public InetSocketAddress c() {
        return this.f12240b;
    }

    public String d() {
        return this.f12241c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return ct.k.a(this.f12239a, wVar.f12239a) && ct.k.a(this.f12240b, wVar.f12240b) && ct.k.a(this.f12241c, wVar.f12241c) && ct.k.a(this.f12242d, wVar.f12242d);
    }

    public int hashCode() {
        return ct.k.b(this.f12239a, this.f12240b, this.f12241c, this.f12242d);
    }

    public String toString() {
        return ct.i.c(this).d("proxyAddr", this.f12239a).d("targetAddr", this.f12240b).d("username", this.f12241c).e("hasPassword", this.f12242d != null).toString();
    }

    private w(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        ct.o.o(socketAddress, "proxyAddress");
        ct.o.o(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            ct.o.w(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.f12239a = socketAddress;
        this.f12240b = inetSocketAddress;
        this.f12241c = str;
        this.f12242d = str2;
    }
}
