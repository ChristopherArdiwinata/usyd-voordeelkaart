package c30;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MethodDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h0<ReqT, RespT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f12171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c<ReqT> f12174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c<RespT> f12175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f12176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f12178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f12179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReferenceArray<Object> f12180j;

    /* JADX INFO: compiled from: MethodDescriptor.java */
    public static final class b<ReqT, RespT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<ReqT> f12181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c<RespT> f12182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f12183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f12184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f12187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f12188h;

        public h0<ReqT, RespT> a() {
            return new h0<>(this.f12183c, this.f12184d, this.f12181a, this.f12182b, this.f12187g, this.f12185e, this.f12186f, this.f12188h);
        }

        public b<ReqT, RespT> b(String str) {
            this.f12184d = str;
            return this;
        }

        public b<ReqT, RespT> c(c<ReqT> cVar) {
            this.f12181a = cVar;
            return this;
        }

        public b<ReqT, RespT> d(c<RespT> cVar) {
            this.f12182b = cVar;
            return this;
        }

        public b<ReqT, RespT> e(boolean z11) {
            this.f12188h = z11;
            return this;
        }

        public b<ReqT, RespT> f(d dVar) {
            this.f12183c = dVar;
            return this;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: MethodDescriptor.java */
    public interface c<T> {
        InputStream a(T t11);

        T b(InputStream inputStream);
    }

    /* JADX INFO: compiled from: MethodDescriptor.java */
    public enum d {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean a() {
            return this == UNARY || this == SERVER_STREAMING;
        }
    }

    public static String a(String str) {
        int iLastIndexOf = ((String) ct.o.o(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String b(String str, String str2) {
        return ((String) ct.o.o(str, "fullServiceName")) + "/" + ((String) ct.o.o(str2, "methodName"));
    }

    public static <ReqT, RespT> b<ReqT, RespT> g() {
        return h(null, null);
    }

    public static <ReqT, RespT> b<ReqT, RespT> h(c<ReqT> cVar, c<RespT> cVar2) {
        return new b().c(cVar).d(cVar2);
    }

    public String c() {
        return this.f12172b;
    }

    public String d() {
        return this.f12173c;
    }

    public d e() {
        return this.f12171a;
    }

    public boolean f() {
        return this.f12178h;
    }

    public RespT i(InputStream inputStream) {
        return this.f12175e.b(inputStream);
    }

    public InputStream j(ReqT reqt) {
        return this.f12174d.a(reqt);
    }

    public String toString() {
        return ct.i.c(this).d("fullMethodName", this.f12172b).d("type", this.f12171a).e("idempotent", this.f12177g).e("safe", this.f12178h).e("sampledToLocalTracing", this.f12179i).d("requestMarshaller", this.f12174d).d("responseMarshaller", this.f12175e).d("schemaDescriptor", this.f12176f).m().toString();
    }

    private h0(d dVar, String str, c<ReqT> cVar, c<RespT> cVar2, Object obj, boolean z11, boolean z12, boolean z13) {
        this.f12180j = new AtomicReferenceArray<>(2);
        this.f12171a = (d) ct.o.o(dVar, "type");
        this.f12172b = (String) ct.o.o(str, "fullMethodName");
        this.f12173c = a(str);
        this.f12174d = (c) ct.o.o(cVar, "requestMarshaller");
        this.f12175e = (c) ct.o.o(cVar2, "responseMarshaller");
        this.f12176f = obj;
        this.f12177g = z11;
        this.f12178h = z12;
        this.f12179i = z13;
    }
}
