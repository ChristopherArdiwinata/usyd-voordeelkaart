package io.grpc;

import com.google.common.io.BaseEncoding;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f39745c = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e<byte[]> f39746d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d<String> f39747e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final BaseEncoding f39748f = BaseEncoding.a().k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f39749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39750b;

    /* JADX INFO: compiled from: Metadata.java */
    class a implements e<byte[]> {
        a() {
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    private static class c<T> extends g<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d<T> f39751f;

        /* synthetic */ c(String str, boolean z11, d dVar, a aVar) {
            this(str, z11, dVar);
        }

        @Override // io.grpc.r.g
        T h(byte[] bArr) {
            return this.f39751f.b(new String(bArr, ct.d.f22719a));
        }

        @Override // io.grpc.r.g
        byte[] j(T t11) {
            return ((String) ct.o.o(this.f39751f.a(t11), "null marshaller.toAsciiString()")).getBytes(ct.d.f22719a);
        }

        private c(String str, boolean z11, d<T> dVar) {
            super(str, z11, dVar, null);
            ct.o.k(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f39751f = (d) ct.o.o(dVar, "marshaller");
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    public interface d<T> {
        String a(T t11);

        T b(String str);
    }

    /* JADX INFO: compiled from: Metadata.java */
    public interface e<T> {
    }

    /* JADX INFO: compiled from: Metadata.java */
    public interface f<T> {
        InputStream a(T t11);

        T b(InputStream inputStream);
    }

    /* JADX INFO: compiled from: Metadata.java */
    public static abstract class g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BitSet f39752e = b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f39754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f39755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f39756d;

        /* synthetic */ g(String str, boolean z11, Object obj, a aVar) {
            this(str, z11, obj);
        }

        private static BitSet b() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c11 = '0'; c11 <= '9'; c11 = (char) (c11 + 1)) {
                bitSet.set(c11);
            }
            for (char c12 = 'a'; c12 <= 'z'; c12 = (char) (c12 + 1)) {
                bitSet.set(c12);
            }
            return bitSet;
        }

        public static <T> g<T> e(String str, d<T> dVar) {
            return f(str, false, dVar);
        }

        static <T> g<T> f(String str, boolean z11, d<T> dVar) {
            return new c(str, z11, dVar, null);
        }

        static <T> g<T> g(String str, boolean z11, j<T> jVar) {
            return new i(str, z11, jVar, null);
        }

        private static String k(String str, boolean z11) {
            ct.o.o(str, "name");
            ct.o.e(!str.isEmpty(), "token must have at least 1 tchar");
            if (str.equals("connection")) {
                r.f39745c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (!z11 || cCharAt != ':' || i11 != 0) {
                    ct.o.g(f39752e.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, str);
                }
            }
            return str;
        }

        byte[] a() {
            return this.f39755c;
        }

        final <M> M c(Class<M> cls) {
            if (cls.isInstance(this.f39756d)) {
                return cls.cast(this.f39756d);
            }
            return null;
        }

        public final String d() {
            return this.f39754b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f39754b.equals(((g) obj).f39754b);
        }

        abstract T h(byte[] bArr);

        public final int hashCode() {
            return this.f39754b.hashCode();
        }

        boolean i() {
            return false;
        }

        abstract byte[] j(T t11);

        public String toString() {
            return "Key{name='" + this.f39754b + "'}";
        }

        private g(String str, boolean z11, Object obj) {
            String str2 = (String) ct.o.o(str, "name");
            this.f39753a = str2;
            String strK = k(str2.toLowerCase(Locale.ROOT), z11);
            this.f39754b = strK;
            this.f39755c = strK.getBytes(ct.d.f22719a);
            this.f39756d = obj;
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    static final class h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f<T> f39757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f39758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile byte[] f39759c;

        h(f<T> fVar, T t11) {
            this.f39757a = fVar;
            this.f39758b = t11;
        }

        static <T> h<T> a(g<T> gVar, T t11) {
            return new h<>((f) ct.o.n(b(gVar)), t11);
        }

        private static <T> f<T> b(g<T> gVar) {
            return (f) gVar.c(f.class);
        }

        byte[] c() {
            if (this.f39759c == null) {
                synchronized (this) {
                    try {
                        if (this.f39759c == null) {
                            this.f39759c = r.r(e());
                        }
                    } finally {
                    }
                }
            }
            return this.f39759c;
        }

        <T2> T2 d(g<T2> gVar) {
            f fVarB;
            return (!gVar.i() || (fVarB = b(gVar)) == null) ? gVar.h(c()) : (T2) fVarB.b(e());
        }

        InputStream e() {
            return (InputStream) ct.o.o(this.f39757a.a(this.f39758b), "null marshaller.toStream()");
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    private static final class i<T> extends g<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final j<T> f39760f;

        /* synthetic */ i(String str, boolean z11, j jVar, a aVar) {
            this(str, z11, jVar);
        }

        @Override // io.grpc.r.g
        T h(byte[] bArr) {
            return this.f39760f.b(bArr);
        }

        @Override // io.grpc.r.g
        byte[] j(T t11) {
            return (byte[]) ct.o.o(this.f39760f.a(t11), "null marshaller.toAsciiString()");
        }

        private i(String str, boolean z11, j<T> jVar) {
            super(str, z11, jVar, null);
            ct.o.k(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f39760f = (j) ct.o.o(jVar, "marshaller");
        }
    }

    /* JADX INFO: compiled from: Metadata.java */
    interface j<T> {
        byte[] a(T t11);

        T b(byte[] bArr);
    }

    r(byte[]... bArr) {
        this(bArr.length / 2, bArr);
    }

    private boolean c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    private int d() {
        Object[] objArr = this.f39749a;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private void f(int i11) {
        Object[] objArr = new Object[i11];
        if (!i()) {
            System.arraycopy(this.f39749a, 0, objArr, 0, k());
        }
        this.f39749a = objArr;
    }

    private boolean i() {
        return this.f39750b == 0;
    }

    private int k() {
        return this.f39750b * 2;
    }

    private void l() {
        if (k() == 0 || k() == d()) {
            f(Math.max(k() * 2, 8));
        }
    }

    private void n(int i11, byte[] bArr) {
        this.f39749a[i11 * 2] = bArr;
    }

    private byte[] o(int i11) {
        return (byte[]) this.f39749a[i11 * 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] r(InputStream inputStream) {
        try {
            return et.a.d(inputStream);
        } catch (IOException e11) {
            throw new RuntimeException("failure reading serialized stream", e11);
        }
    }

    private Object s(int i11) {
        return this.f39749a[(i11 * 2) + 1];
    }

    private void t(int i11, Object obj) {
        if (this.f39749a instanceof byte[][]) {
            f(d());
        }
        this.f39749a[(i11 * 2) + 1] = obj;
    }

    private void u(int i11, byte[] bArr) {
        this.f39749a[(i11 * 2) + 1] = bArr;
    }

    private byte[] v(int i11) {
        Object objS = s(i11);
        return objS instanceof byte[] ? (byte[]) objS : ((h) objS).c();
    }

    private <T> T w(int i11, g<T> gVar) {
        Object objS = s(i11);
        return objS instanceof byte[] ? gVar.h((byte[]) objS) : (T) ((h) objS).d(gVar);
    }

    public <T> void e(g<T> gVar) {
        if (i()) {
            return;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f39750b; i12++) {
            if (!c(gVar.a(), o(i12))) {
                n(i11, o(i12));
                t(i11, s(i12));
                i11++;
            }
        }
        Arrays.fill(this.f39749a, i11 * 2, k(), (Object) null);
        this.f39750b = i11;
    }

    public <T> T g(g<T> gVar) {
        for (int i11 = this.f39750b - 1; i11 >= 0; i11--) {
            if (c(gVar.a(), o(i11))) {
                return (T) w(i11, gVar);
            }
        }
        return null;
    }

    int h() {
        return this.f39750b;
    }

    public Set<String> j() {
        if (i()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(this.f39750b);
        for (int i11 = 0; i11 < this.f39750b; i11++) {
            hashSet.add(new String(o(i11), 0));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public void m(r rVar) {
        if (rVar.i()) {
            return;
        }
        int iD = d() - k();
        if (i() || iD < rVar.k()) {
            f(k() + rVar.k());
        }
        System.arraycopy(rVar.f39749a, 0, this.f39749a, k(), rVar.k());
        this.f39750b += rVar.f39750b;
    }

    public <T> void p(g<T> gVar, T t11) {
        ct.o.o(gVar, "key");
        ct.o.o(t11, "value");
        l();
        n(this.f39750b, gVar.a());
        if (gVar.i()) {
            t(this.f39750b, h.a(gVar, t11));
        } else {
            u(this.f39750b, gVar.j(t11));
        }
        this.f39750b++;
    }

    byte[][] q() {
        byte[][] bArr = new byte[k()][];
        Object[] objArr = this.f39749a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, k());
            return bArr;
        }
        for (int i11 = 0; i11 < this.f39750b; i11++) {
            int i12 = i11 * 2;
            bArr[i12] = o(i11);
            bArr[i12 + 1] = v(i11);
        }
        return bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i11 = 0; i11 < this.f39750b; i11++) {
            if (i11 != 0) {
                sb2.append(',');
            }
            byte[] bArrO = o(i11);
            Charset charset = ct.d.f22719a;
            String str = new String(bArrO, charset);
            sb2.append(str);
            sb2.append('=');
            if (str.endsWith("-bin")) {
                sb2.append(f39748f.e(v(i11)));
            } else {
                sb2.append(new String(v(i11), charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    r(int i11, byte[]... bArr) {
        this(i11, (Object[]) bArr);
    }

    r(int i11, Object[] objArr) {
        this.f39750b = i11;
        this.f39749a = objArr;
    }

    public r() {
    }

    /* JADX INFO: compiled from: Metadata.java */
    class b implements d<String> {
        b() {
        }

        @Override // io.grpc.r.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String b(String str) {
            return str;
        }

        @Override // io.grpc.r.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a(String str) {
            return str;
        }
    }
}
