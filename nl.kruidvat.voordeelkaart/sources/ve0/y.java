package ve0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ve0.c0;
import ve0.u;
import ve0.x;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0003\u0019\u0010\u001cB'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u0005\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\b\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\"8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010#¨\u0006&"}, d2 = {"Lve0/y;", "Lve0/c0;", "Ljf0/h;", "boundaryByteString", "Lve0/x;", "type", "", "Lve0/y$c;", "parts", "<init>", "(Ljf0/h;Lve0/x;Ljava/util/List;)V", "Ljf0/f;", "sink", "", "countBytes", "", "b", "(Ljf0/f;Z)J", "contentType", "()Lve0/x;", "contentLength", "()J", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "a", "Ljf0/h;", "Lve0/x;", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "J", "", "()Ljava/lang/String;", "boundary", "f", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y extends c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f80903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f80904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f80905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f80906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f80907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f80908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f80909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f80910n;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jf0.h boundaryByteString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x type;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<c> parts;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x contentType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long contentLength;

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"¨\u0006$"}, d2 = {"Lve0/y$a;", "", "", "boundary", "<init>", "(Ljava/lang/String;)V", "Lve0/x;", "type", "f", "(Lve0/x;)Lve0/y$a;", "Lve0/u;", "headers", "Lve0/c0;", "body", "c", "(Lve0/u;Lve0/c0;)Lve0/y$a;", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lve0/y$a;", "filename", "b", "(Ljava/lang/String;Ljava/lang/String;Lve0/c0;)Lve0/y$a;", "Lve0/y$c;", "part", "d", "(Lve0/y$c;)Lve0/y$a;", "Lve0/y;", "e", "()Lve0/y;", "Ljf0/h;", "Ljf0/h;", "Lve0/x;", "", "Ljava/util/List;", "parts", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final jf0.h boundary;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private x type;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<c> parts;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(String name, String value) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(value, "value");
            d(c.INSTANCE.b(name, value));
            return this;
        }

        public final a b(String name, String filename, c0 body) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(body, "body");
            d(c.INSTANCE.c(name, filename, body));
            return this;
        }

        public final a c(u headers, c0 body) {
            kotlin.jvm.internal.s.i(body, "body");
            d(c.INSTANCE.a(headers, body));
            return this;
        }

        public final a d(c part) {
            kotlin.jvm.internal.s.i(part, "part");
            this.parts.add(part);
            return this;
        }

        public final y e() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.boundary, this.type, we0.d.S(this.parts));
        }

        public final a f(x type) {
            kotlin.jvm.internal.s.i(type, "type");
            if (kotlin.jvm.internal.s.e(type.getType(), "multipart")) {
                this.type = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            kotlin.jvm.internal.s.i(boundary, "boundary");
            this.boundary = jf0.h.INSTANCE.c(boundary);
            this.type = y.f80903g;
            this.parts = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i11 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.s.h(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* JADX INFO: renamed from: ve0.y$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lve0/y$b;", "", "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "key", "Ll30/j0;", "a", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "Lve0/x;", "ALTERNATIVE", "Lve0/x;", "", "COLONSPACE", "[B", "CRLF", "DASHDASH", "DIGEST", "FORM", "MIXED", "PARALLEL", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(StringBuilder sb2, String key) {
            kotlin.jvm.internal.s.i(sb2, "<this>");
            kotlin.jvm.internal.s.i(key, "key");
            sb2.append('\"');
            int length = key.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = key.charAt(i11);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(cCharAt);
                }
            }
            sb2.append('\"');
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lve0/y$c;", "", "Lve0/u;", "headers", "Lve0/c0;", "body", "<init>", "(Lve0/u;Lve0/c0;)V", "a", "Lve0/u;", "b", "()Lve0/u;", "Lve0/c0;", "()Lve0/c0;", "c", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u headers;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final c0 body;

        /* JADX INFO: renamed from: ve0.y$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: MultipartBody.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lve0/y$c$a;", "", "<init>", "()V", "Lve0/u;", "headers", "Lve0/c0;", "body", "Lve0/y$c;", "a", "(Lve0/u;Lve0/c0;)Lve0/y$c;", "", "name", "value", "b", "(Ljava/lang/String;Ljava/lang/String;)Lve0/y$c;", "filename", "c", "(Ljava/lang/String;Ljava/lang/String;Lve0/c0;)Lve0/y$c;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(u headers, c0 body) {
                kotlin.jvm.internal.s.i(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((headers != null ? headers.b("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.b("Content-Length") : null) == null) {
                    return new c(headers, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            public final c b(String name, String value) {
                kotlin.jvm.internal.s.i(name, "name");
                kotlin.jvm.internal.s.i(value, "value");
                return c(name, null, c0.Companion.n(c0.INSTANCE, value, null, 1, null));
            }

            public final c c(String name, String filename, c0 body) {
                kotlin.jvm.internal.s.i(name, "name");
                kotlin.jvm.internal.s.i(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                Companion companion = y.INSTANCE;
                companion.a(sb2, name);
                if (filename != null) {
                    sb2.append("; filename=");
                    companion.a(sb2, filename);
                }
                String string = sb2.toString();
                kotlin.jvm.internal.s.h(string, "StringBuilder().apply(builderAction).toString()");
                return a(new u.a().e("Content-Disposition", string).f(), body);
            }

            private Companion() {
            }
        }

        public /* synthetic */ c(u uVar, c0 c0Var, DefaultConstructorMarker defaultConstructorMarker) {
            this(uVar, c0Var);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c0 getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final u getHeaders() {
            return this.headers;
        }

        private c(u uVar, c0 c0Var) {
            this.headers = uVar;
            this.body = c0Var;
        }
    }

    static {
        x.Companion companion = x.INSTANCE;
        f80903g = companion.a("multipart/mixed");
        f80904h = companion.a("multipart/alternative");
        f80905i = companion.a("multipart/digest");
        f80906j = companion.a("multipart/parallel");
        f80907k = companion.a("multipart/form-data");
        f80908l = new byte[]{58, 32};
        f80909m = new byte[]{13, 10};
        f80910n = new byte[]{45, 45};
    }

    public y(jf0.h boundaryByteString, x type, List<c> parts) {
        kotlin.jvm.internal.s.i(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.s.i(type, "type");
        kotlin.jvm.internal.s.i(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = x.INSTANCE.a(type + "; boundary=" + a());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(jf0.f sink, boolean countBytes) throws IOException {
        jf0.e eVar;
        if (countBytes) {
            sink = new jf0.e();
            eVar = sink;
        } else {
            eVar = 0;
        }
        int size = this.parts.size();
        long j11 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.parts.get(i11);
            u headers = cVar.getHeaders();
            c0 body = cVar.getBody();
            kotlin.jvm.internal.s.f(sink);
            sink.write(f80910n);
            sink.q0(this.boundaryByteString);
            sink.write(f80909m);
            if (headers != null) {
                int size2 = headers.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    sink.f0(headers.c(i12)).write(f80908l).f0(headers.g(i12)).write(f80909m);
                }
            }
            x contentType = body.getContentType();
            if (contentType != null) {
                sink.f0("Content-Type: ").f0(contentType.getMediaType()).write(f80909m);
            }
            long jContentLength = body.contentLength();
            if (jContentLength != -1) {
                sink.f0("Content-Length: ").M0(jContentLength).write(f80909m);
            } else if (countBytes) {
                kotlin.jvm.internal.s.f(eVar);
                eVar.e();
                return -1L;
            }
            byte[] bArr = f80909m;
            sink.write(bArr);
            if (countBytes) {
                j11 += jContentLength;
            } else {
                body.writeTo(sink);
            }
            sink.write(bArr);
        }
        kotlin.jvm.internal.s.f(sink);
        byte[] bArr2 = f80910n;
        sink.write(bArr2);
        sink.q0(this.boundaryByteString);
        sink.write(bArr2);
        sink.write(f80909m);
        if (!countBytes) {
            return j11;
        }
        kotlin.jvm.internal.s.f(eVar);
        long size3 = j11 + eVar.getSize();
        eVar.e();
        return size3;
    }

    public final String a() {
        return this.boundaryByteString.M();
    }

    @Override // ve0.c0
    public long contentLength() throws IOException {
        long j11 = this.contentLength;
        if (j11 != -1) {
            return j11;
        }
        long jB = b(null, true);
        this.contentLength = jB;
        return jB;
    }

    @Override // ve0.c0
    /* JADX INFO: renamed from: contentType, reason: from getter */
    public x getContentType() {
        return this.contentType;
    }

    @Override // ve0.c0
    public void writeTo(jf0.f sink) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        b(sink, false);
    }
}
