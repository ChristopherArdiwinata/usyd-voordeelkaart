package e30;

import io.grpc.internal.r0;
import io.grpc.okhttp.internal.h;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: OkHttpProtocolNegotiator.java */
/* JADX INFO: loaded from: classes5.dex */
class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f24842b = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final io.grpc.okhttp.internal.h f24843c = io.grpc.okhttp.internal.h.e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f24844d = d(k.class.getClassLoader());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final io.grpc.okhttp.internal.h f24845a;

    /* JADX INFO: compiled from: OkHttpProtocolNegotiator.java */
    static final class a extends k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24849h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24850i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final io.grpc.okhttp.internal.g<Socket> f24851j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Method f24852k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final Method f24853l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Method f24854m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final Method f24855n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final Method f24856o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final Method f24857p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final Constructor<?> f24858q;

        static {
            Method method;
            Method method2;
            Method method3;
            Method method4;
            Method method5;
            Method method6;
            Class cls = Boolean.TYPE;
            Constructor<?> constructor = null;
            f24846e = new io.grpc.okhttp.internal.g<>(null, "setUseSessionTickets", cls);
            f24847f = new io.grpc.okhttp.internal.g<>(null, "setHostname", String.class);
            f24848g = new io.grpc.okhttp.internal.g<>(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            f24849h = new io.grpc.okhttp.internal.g<>(null, "setAlpnProtocols", byte[].class);
            f24850i = new io.grpc.okhttp.internal.g<>(byte[].class, "getNpnSelectedProtocol", new Class[0]);
            f24851j = new io.grpc.okhttp.internal.g<>(null, "setNpnProtocols", byte[].class);
            try {
                method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            } catch (ClassNotFoundException e11) {
                e = e11;
                method = null;
                method2 = null;
            } catch (NoSuchMethodException e12) {
                e = e12;
                method = null;
                method2 = null;
            }
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
            } catch (ClassNotFoundException e13) {
                e = e13;
                method2 = null;
                method3 = method2;
                method4 = method3;
                k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f24854m = method;
                f24855n = method2;
                f24856o = method3;
                f24852k = method4;
                f24853l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                try {
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                } catch (ClassNotFoundException e14) {
                    e = e14;
                    k.f24842b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                } catch (NoSuchMethodException e15) {
                    e = e15;
                    k.f24842b.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                }
                f24857p = method6;
                f24858q = constructor;
            } catch (NoSuchMethodException e16) {
                e = e16;
                method2 = null;
                method3 = method2;
                method4 = method3;
                k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f24854m = method;
                f24855n = method2;
                f24856o = method3;
                f24852k = method4;
                f24853l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f24857p = method6;
                f24858q = constructor;
            }
            try {
                method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                try {
                    Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                    method4 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                    try {
                        method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                    } catch (ClassNotFoundException e17) {
                        e = e17;
                        k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                    } catch (NoSuchMethodException e18) {
                        e = e18;
                        k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                    }
                } catch (ClassNotFoundException e19) {
                    e = e19;
                    method4 = null;
                } catch (NoSuchMethodException e21) {
                    e = e21;
                    method4 = null;
                }
            } catch (ClassNotFoundException e22) {
                e = e22;
                method3 = null;
                method4 = method3;
                k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f24854m = method;
                f24855n = method2;
                f24856o = method3;
                f24852k = method4;
                f24853l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f24857p = method6;
                f24858q = constructor;
            } catch (NoSuchMethodException e23) {
                e = e23;
                method3 = null;
                method4 = method3;
                k.f24842b.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f24854m = method;
                f24855n = method2;
                f24856o = method3;
                f24852k = method4;
                f24853l = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f24857p = method6;
                f24858q = constructor;
            }
            f24854m = method;
            f24855n = method2;
            f24856o = method3;
            f24852k = method4;
            f24853l = method5;
            try {
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            } catch (ClassNotFoundException e24) {
                e = e24;
                method6 = null;
            } catch (NoSuchMethodException e25) {
                e = e25;
                method6 = null;
            }
            f24857p = method6;
            f24858q = constructor;
        }

        a(io.grpc.okhttp.internal.h hVar) {
            super(hVar);
        }

        @Override // e30.k
        protected void c(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.i> list) {
            Constructor<?> constructor;
            boolean z11;
            Method method;
            String[] strArrI = k.i(list);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            if (str != null) {
                try {
                    try {
                        if (k.g(str)) {
                            Method method2 = f24852k;
                            if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                f24846e.e(sSLSocket, Boolean.TRUE);
                            } else {
                                f24853l.invoke(null, sSLSocket, Boolean.TRUE);
                            }
                            Method method3 = f24857p;
                            if (method3 == null || (constructor = f24858q) == null) {
                                f24847f.e(sSLSocket, str);
                            } else {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            }
                        }
                    } catch (InvocationTargetException e11) {
                        throw new RuntimeException(e11);
                    }
                } catch (IllegalAccessException e12) {
                    throw new RuntimeException(e12);
                } catch (InstantiationException e13) {
                    throw new RuntimeException(e13);
                }
            }
            Method method4 = f24856o;
            if (method4 != null) {
                try {
                    method4.invoke(sSLSocket, null);
                    f24854m.invoke(sSLParameters, strArrI);
                    z11 = true;
                } catch (InvocationTargetException e14) {
                    if (!(e14.getTargetException() instanceof UnsupportedOperationException)) {
                        throw e14;
                    }
                    k.f24842b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            sSLSocket.setSSLParameters(sSLParameters);
            if (z11 && (method = f24855n) != null && Arrays.equals(strArrI, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
                return;
            }
            Object[] objArr = {io.grpc.okhttp.internal.h.b(list)};
            if (this.f24845a.i() == h.EnumC0565h.ALPN_AND_NPN) {
                f24849h.f(sSLSocket, objArr);
            }
            if (this.f24845a.i() == h.EnumC0565h.NONE) {
                throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
            }
            f24851j.f(sSLSocket, objArr);
        }

        @Override // e30.k
        public String f(SSLSocket sSLSocket) {
            Method method = f24856o;
            if (method != null) {
                try {
                    return (String) method.invoke(sSLSocket, null);
                } catch (IllegalAccessException e11) {
                    throw new RuntimeException(e11);
                } catch (InvocationTargetException e12) {
                    if (!(e12.getTargetException() instanceof UnsupportedOperationException)) {
                        throw new RuntimeException(e12);
                    }
                    k.f24842b.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                }
            }
            if (this.f24845a.i() == h.EnumC0565h.ALPN_AND_NPN) {
                try {
                    byte[] bArr = (byte[]) f24848g.f(sSLSocket, new Object[0]);
                    if (bArr != null) {
                        return new String(bArr, io.grpc.okhttp.internal.l.f39739b);
                    }
                } catch (Exception e13) {
                    k.f24842b.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e13);
                }
            }
            if (this.f24845a.i() != h.EnumC0565h.NONE) {
                try {
                    byte[] bArr2 = (byte[]) f24850i.f(sSLSocket, new Object[0]);
                    if (bArr2 != null) {
                        return new String(bArr2, io.grpc.okhttp.internal.l.f39739b);
                    }
                } catch (Exception e14) {
                    k.f24842b.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e14);
                }
            }
            return null;
        }

        @Override // e30.k
        public String h(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.i> list) throws IOException {
            String strF = f(sSLSocket);
            return strF == null ? super.h(sSLSocket, str, list) : strF;
        }
    }

    k(io.grpc.okhttp.internal.h hVar) {
        this.f24845a = (io.grpc.okhttp.internal.h) ct.o.o(hVar, "platform");
    }

    static k d(ClassLoader classLoader) {
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e11) {
            f24842b.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e11);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e12) {
                f24842b.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e12);
                return new k(f24843c);
            }
        }
        return new a(f24843c);
    }

    public static k e() {
        return f24844d;
    }

    static boolean g(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            r0.c(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] i(List<io.grpc.okhttp.internal.i> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<io.grpc.okhttp.internal.i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    protected void c(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.i> list) {
        this.f24845a.c(sSLSocket, str, list);
    }

    public String f(SSLSocket sSLSocket) {
        return this.f24845a.h(sSLSocket);
    }

    public String h(SSLSocket sSLSocket, String str, List<io.grpc.okhttp.internal.i> list) throws IOException {
        if (list != null) {
            c(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strF = f(sSLSocket);
            if (strF != null) {
                return strF;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            this.f24845a.a(sSLSocket);
        }
    }
}
