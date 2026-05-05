package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f39714b = Logger.getLogger(h.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f39715c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f39716d = d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f39717a;

    /* JADX INFO: compiled from: Platform.java */
    class a implements PrivilegedExceptionAction<Method> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Method run() throws Exception {
            return SSLEngine.class.getMethod("getApplicationProtocol", null);
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    class b implements PrivilegedExceptionAction<Method> {
        b() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Method run() throws Exception {
            return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    class c implements PrivilegedExceptionAction<Method> {
        c() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Method run() throws Exception {
            return SSLSocket.class.getMethod("getApplicationProtocol", null);
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final io.grpc.okhttp.internal.g<Socket> f39718e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final io.grpc.okhttp.internal.g<Socket> f39719f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Method f39720g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Method f39721h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final io.grpc.okhttp.internal.g<Socket> f39722i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final io.grpc.okhttp.internal.g<Socket> f39723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final EnumC0565h f39724k;

        public d(io.grpc.okhttp.internal.g<Socket> gVar, io.grpc.okhttp.internal.g<Socket> gVar2, Method method, Method method2, io.grpc.okhttp.internal.g<Socket> gVar3, io.grpc.okhttp.internal.g<Socket> gVar4, Provider provider, EnumC0565h enumC0565h) {
            super(provider);
            this.f39718e = gVar;
            this.f39719f = gVar2;
            this.f39720g = method;
            this.f39721h = method2;
            this.f39722i = gVar3;
            this.f39723j = gVar4;
            this.f39724k = enumC0565h;
        }

        @Override // io.grpc.okhttp.internal.h
        public void c(SSLSocket sSLSocket, String str, List<i> list) {
            if (str != null) {
                this.f39718e.e(sSLSocket, Boolean.TRUE);
                this.f39719f.e(sSLSocket, str);
            }
            if (this.f39723j.g(sSLSocket)) {
                this.f39723j.f(sSLSocket, h.b(list));
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public String h(SSLSocket sSLSocket) {
            byte[] bArr;
            if (this.f39722i.g(sSLSocket) && (bArr = (byte[]) this.f39722i.f(sSLSocket, new Object[0])) != null) {
                return new String(bArr, l.f39739b);
            }
            return null;
        }

        @Override // io.grpc.okhttp.internal.h
        public EnumC0565h i() {
            return this.f39724k;
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class e extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Method f39725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Method f39726f;

        /* synthetic */ e(Provider provider, Method method, Method method2, a aVar) {
            this(provider, method, method2);
        }

        @Override // io.grpc.okhttp.internal.h
        public void c(SSLSocket sSLSocket, String str, List<i> list) {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = new ArrayList(list.size());
            for (i iVar : list) {
                if (iVar != i.HTTP_1_0) {
                    arrayList.add(iVar.toString());
                }
            }
            try {
                this.f39725e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
                sSLSocket.setSSLParameters(sSLParameters);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12);
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public String h(SSLSocket sSLSocket) {
            try {
                return (String) this.f39726f.invoke(sSLSocket, null);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12);
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public EnumC0565h i() {
            return EnumC0565h.ALPN_AND_NPN;
        }

        private e(Provider provider, Method method, Method method2) {
            super(provider);
            this.f39725e = method;
            this.f39726f = method2;
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class f extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Method f39727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Method f39728f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Method f39729g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class<?> f39730h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Class<?> f39731i;

        public f(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2, Provider provider) {
            super(provider);
            this.f39727e = method;
            this.f39728f = method2;
            this.f39729g = method3;
            this.f39730h = cls;
            this.f39731i = cls2;
        }

        @Override // io.grpc.okhttp.internal.h
        public void a(SSLSocket sSLSocket) {
            try {
                this.f39729g.invoke(null, sSLSocket);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e11) {
                h.f39714b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e11);
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public void c(SSLSocket sSLSocket, String str, List<i> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar = list.get(i11);
                if (iVar != i.HTTP_1_0) {
                    arrayList.add(iVar.toString());
                }
            }
            try {
                this.f39727e.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.f39730h, this.f39731i}, new g(arrayList)));
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (InvocationTargetException e12) {
                throw new AssertionError(e12);
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public String h(SSLSocket sSLSocket) {
            try {
                g gVar = (g) Proxy.getInvocationHandler(this.f39728f.invoke(null, sSLSocket));
                if (!gVar.f39733b && gVar.f39734c == null) {
                    h.f39714b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                    return null;
                }
                if (gVar.f39733b) {
                    return null;
                }
                return gVar.f39734c;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                throw new AssertionError();
            }
        }

        @Override // io.grpc.okhttp.internal.h
        public EnumC0565h i() {
            return EnumC0565h.ALPN_AND_NPN;
        }
    }

    /* JADX INFO: compiled from: Platform.java */
    private static class g implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f39732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f39733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f39734c;

        public g(List<String> list) {
            this.f39732a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = l.f39738a;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f39733b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f39732a;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (this.f39732a.contains(list.get(i11))) {
                            String str = (String) list.get(i11);
                            this.f39734c = str;
                            return str;
                        }
                    }
                    String str2 = this.f39732a.get(0);
                    this.f39734c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f39734c = (String) objArr[0];
            return null;
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.internal.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Platform.java */
    public enum EnumC0565h {
        ALPN_AND_NPN,
        NPN,
        NONE
    }

    public h(Provider provider) {
        this.f39717a = provider;
    }

    public static byte[] b(List<i> list) {
        jf0.e eVar = new jf0.e();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = list.get(i11);
            if (iVar != i.HTTP_1_0) {
                eVar.writeByte(iVar.toString().length());
                eVar.f0(iVar.toString());
            }
        }
        return eVar.Y0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [io.grpc.okhttp.internal.h$a] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.reflect.Method] */
    private static h d() {
        Method method;
        Provider providerF = f();
        ?? method2 = 0;
        method2 = 0;
        if (providerF != null) {
            io.grpc.okhttp.internal.g gVar = new io.grpc.okhttp.internal.g(null, "setUseSessionTickets", Boolean.TYPE);
            io.grpc.okhttp.internal.g gVar2 = new io.grpc.okhttp.internal.g(null, "setHostname", String.class);
            io.grpc.okhttp.internal.g gVar3 = new io.grpc.okhttp.internal.g(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            io.grpc.okhttp.internal.g gVar4 = new io.grpc.okhttp.internal.g(null, "setAlpnProtocols", byte[].class);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                method = cls.getMethod("tagSocket", Socket.class);
                try {
                    method2 = cls.getMethod("untagSocket", Socket.class);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method = null;
            }
            Method method3 = method;
            ?? r72 = method2;
            EnumC0565h enumC0565h = (providerF.getName().equals("GmsCore_OpenSSL") || providerF.getName().equals("Conscrypt") || providerF.getName().equals("Ssl_Guard") || k()) ? EnumC0565h.ALPN_AND_NPN : j() ? EnumC0565h.NPN : EnumC0565h.NONE;
            return new d(gVar, gVar2, method3, r72, gVar3, gVar4, providerF, enumC0565h);
        }
        try {
            Provider provider = SSLContext.getDefault().getProvider();
            try {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider);
                    sSLContext.init(null, null, null);
                    ((Method) AccessController.doPrivileged(new a())).invoke(sSLContext.createSSLEngine(), null);
                    return new e(provider, (Method) AccessController.doPrivileged(new b()), (Method) AccessController.doPrivileged(new c()), method2);
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
                    return new f(cls2.getMethod("put", SSLSocket.class, cls3), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider);
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                return new h(provider);
            }
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static h e() {
        return f39716d;
    }

    private static Provider f() {
        for (Provider provider : Security.getProviders()) {
            for (String str : f39715c) {
                if (str.equals(provider.getClass().getName())) {
                    f39714b.log(Level.FINE, "Found registered provider {0}", str);
                    return provider;
                }
            }
        }
        f39714b.log(Level.WARNING, "Unable to find Conscrypt");
        return null;
    }

    private static boolean j() {
        try {
            h.class.getClassLoader().loadClass("android.app.ActivityOptions");
            return true;
        } catch (ClassNotFoundException e11) {
            f39714b.log(Level.FINE, "Can't find class", (Throwable) e11);
            return false;
        }
    }

    private static boolean k() {
        try {
            h.class.getClassLoader().loadClass("android.net.Network");
            return true;
        } catch (ClassNotFoundException e11) {
            f39714b.log(Level.FINE, "Can't find class", (Throwable) e11);
            return false;
        }
    }

    public Provider g() {
        return this.f39717a;
    }

    public String h(SSLSocket sSLSocket) {
        return null;
    }

    public EnumC0565h i() {
        return EnumC0565h.NONE;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List<i> list) {
    }
}
