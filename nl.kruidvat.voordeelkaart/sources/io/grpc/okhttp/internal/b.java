package io.grpc.okhttp.internal;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpec.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final io.grpc.okhttp.internal.a[] f39688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f39689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f39690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f39691h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f39692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f39693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f39694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f39695d;

    static {
        io.grpc.okhttp.internal.a[] aVarArr = {io.grpc.okhttp.internal.a.TLS_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, io.grpc.okhttp.internal.a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_128_GCM_SHA256, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_256_GCM_SHA384, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_128_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_AES_256_CBC_SHA, io.grpc.okhttp.internal.a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        f39688e = aVarArr;
        C0564b c0564bF = new C0564b(true).f(aVarArr);
        k kVar = k.TLS_1_3;
        k kVar2 = k.TLS_1_2;
        b bVarE = c0564bF.i(kVar, kVar2).h(true).e();
        f39689f = bVarE;
        f39690g = new C0564b(bVarE).i(kVar, kVar2, k.TLS_1_1, k.TLS_1_0).h(true).e();
        f39691h = new C0564b(false).e();
    }

    private b e(SSLSocket sSLSocket, boolean z11) {
        String[] enabledCipherSuites;
        if (this.f39693b != null) {
            enabledCipherSuites = (String[]) l.c(String.class, this.f39693b, sSLSocket.getEnabledCipherSuites());
        } else {
            enabledCipherSuites = null;
        }
        if (z11 && Arrays.asList(sSLSocket.getSupportedCipherSuites()).contains("TLS_FALLBACK_SCSV")) {
            if (enabledCipherSuites == null) {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            int length = enabledCipherSuites.length;
            String[] strArr = new String[length + 1];
            System.arraycopy(enabledCipherSuites, 0, strArr, 0, enabledCipherSuites.length);
            strArr[length] = "TLS_FALLBACK_SCSV";
            enabledCipherSuites = strArr;
        }
        return new C0564b(this).g(enabledCipherSuites).j((String[]) l.c(String.class, this.f39694c, sSLSocket.getEnabledProtocols())).e();
    }

    public void c(SSLSocket sSLSocket, boolean z11) {
        b bVarE = e(sSLSocket, z11);
        sSLSocket.setEnabledProtocols(bVarE.f39694c);
        String[] strArr = bVarE.f39693b;
        if (strArr != null) {
            sSLSocket.setEnabledCipherSuites(strArr);
        }
    }

    public List<io.grpc.okhttp.internal.a> d() {
        String[] strArr = this.f39693b;
        if (strArr == null) {
            return null;
        }
        io.grpc.okhttp.internal.a[] aVarArr = new io.grpc.okhttp.internal.a[strArr.length];
        int i11 = 0;
        while (true) {
            String[] strArr2 = this.f39693b;
            if (i11 >= strArr2.length) {
                return l.a(aVarArr);
            }
            aVarArr[i11] = io.grpc.okhttp.internal.a.a(strArr2[i11]);
            i11++;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        b bVar = (b) obj;
        boolean z11 = this.f39692a;
        if (z11 != bVar.f39692a) {
            return false;
        }
        return !z11 || (Arrays.equals(this.f39693b, bVar.f39693b) && Arrays.equals(this.f39694c, bVar.f39694c) && this.f39695d == bVar.f39695d);
    }

    public boolean f() {
        return this.f39695d;
    }

    public List<k> g() {
        k[] kVarArr = new k[this.f39694c.length];
        int i11 = 0;
        while (true) {
            String[] strArr = this.f39694c;
            if (i11 >= strArr.length) {
                return l.a(kVarArr);
            }
            kVarArr[i11] = k.a(strArr[i11]);
            i11++;
        }
    }

    public int hashCode() {
        if (this.f39692a) {
            return ((((527 + Arrays.hashCode(this.f39693b)) * 31) + Arrays.hashCode(this.f39694c)) * 31) + (!this.f39695d ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f39692a) {
            return "ConnectionSpec()";
        }
        List<io.grpc.okhttp.internal.a> listD = d();
        return "ConnectionSpec(cipherSuites=" + (listD == null ? "[use default]" : listD.toString()) + ", tlsVersions=" + g() + ", supportsTlsExtensions=" + this.f39695d + ")";
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectionSpec.java */
    public static final class C0564b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f39696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f39697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f39698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f39699d;

        public C0564b(boolean z11) {
            this.f39696a = z11;
        }

        public b e() {
            return new b(this);
        }

        public C0564b f(io.grpc.okhttp.internal.a... aVarArr) {
            if (!this.f39696a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[aVarArr.length];
            for (int i11 = 0; i11 < aVarArr.length; i11++) {
                strArr[i11] = aVarArr[i11].javaName;
            }
            this.f39697b = strArr;
            return this;
        }

        public C0564b g(String... strArr) {
            if (!this.f39696a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr == null) {
                this.f39697b = null;
                return this;
            }
            this.f39697b = (String[]) strArr.clone();
            return this;
        }

        public C0564b h(boolean z11) {
            if (!this.f39696a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f39699d = z11;
            return this;
        }

        public C0564b i(k... kVarArr) {
            if (!this.f39696a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (kVarArr.length == 0) {
                throw new IllegalArgumentException("At least one TlsVersion is required");
            }
            String[] strArr = new String[kVarArr.length];
            for (int i11 = 0; i11 < kVarArr.length; i11++) {
                strArr[i11] = kVarArr[i11].javaName;
            }
            this.f39698c = strArr;
            return this;
        }

        public C0564b j(String... strArr) {
            if (!this.f39696a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr == null) {
                this.f39698c = null;
                return this;
            }
            this.f39698c = (String[]) strArr.clone();
            return this;
        }

        public C0564b(b bVar) {
            this.f39696a = bVar.f39692a;
            this.f39697b = bVar.f39693b;
            this.f39698c = bVar.f39694c;
            this.f39699d = bVar.f39695d;
        }
    }

    private b(C0564b c0564b) {
        this.f39692a = c0564b.f39696a;
        this.f39693b = c0564b.f39697b;
        this.f39694c = c0564b.f39698c;
        this.f39695d = c0564b.f39699d;
    }
}
