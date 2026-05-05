package ve0;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import jf0.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RequestBody.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, d2 = {"Lve0/c0;", "", "<init>", "()V", "Lve0/x;", "contentType", "()Lve0/x;", "", "contentLength", "()J", "Ljf0/f;", "sink", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "", "isDuplex", "()Z", "isOneShot", "Companion", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ve0.c0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RequestBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lve0/c0$a;", "", "<init>", "()V", "", "Lve0/x;", "contentType", "Lve0/c0;", "b", "(Ljava/lang/String;Lve0/x;)Lve0/c0;", "Ljf0/h;", "c", "(Ljf0/h;Lve0/x;)Lve0/c0;", "", "", "offset", "byteCount", "m", "([BLve0/x;II)Lve0/c0;", "Ljava/io/File;", "a", "(Ljava/io/File;Lve0/x;)Lve0/c0;", "content", "e", "(Lve0/x;Ljava/lang/String;)Lve0/c0;", "f", "(Lve0/x;Ljf0/h;)Lve0/c0;", "i", "(Lve0/x;[BII)Lve0/c0;", "file", "d", "(Lve0/x;Ljava/io/File;)Lve0/c0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: ve0.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ve0/c0$a$a", "Lve0/c0;", "Lve0/x;", "contentType", "()Lve0/x;", "", "contentLength", "()J", "Ljf0/f;", "sink", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1191a extends c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f80656a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ File f80657b;

            C1191a(x xVar, File file) {
                this.f80656a = xVar;
                this.f80657b = file;
            }

            @Override // ve0.c0
            public long contentLength() {
                return this.f80657b.length();
            }

            @Override // ve0.c0
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF80660a() {
                return this.f80656a;
            }

            @Override // ve0.c0
            public void writeTo(jf0.f sink) throws FileNotFoundException {
                kotlin.jvm.internal.s.i(sink, "sink");
                n0 n0VarI = jf0.z.i(this.f80657b);
                try {
                    sink.Q(n0VarI);
                    v30.b.a(n0VarI, null);
                } finally {
                }
            }
        }

        /* JADX INFO: renamed from: ve0.c0$a$b */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ve0/c0$a$b", "Lve0/c0;", "Lve0/x;", "contentType", "()Lve0/x;", "", "contentLength", "()J", "Ljf0/f;", "sink", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b extends c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f80658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ jf0.h f80659b;

            b(x xVar, jf0.h hVar) {
                this.f80658a = xVar;
                this.f80659b = hVar;
            }

            @Override // ve0.c0
            public long contentLength() {
                return this.f80659b.F();
            }

            @Override // ve0.c0
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF80660a() {
                return this.f80658a;
            }

            @Override // ve0.c0
            public void writeTo(jf0.f sink) throws IOException {
                kotlin.jvm.internal.s.i(sink, "sink");
                sink.q0(this.f80659b);
            }
        }

        /* JADX INFO: renamed from: ve0.c0$a$c */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"ve0/c0$a$c", "Lve0/c0;", "Lve0/x;", "contentType", "()Lve0/x;", "", "contentLength", "()J", "Ljf0/f;", "sink", "Ll30/j0;", "writeTo", "(Ljf0/f;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c extends c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x f80660a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f80661b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ byte[] f80662c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f80663d;

            c(x xVar, int i11, byte[] bArr, int i12) {
                this.f80660a = xVar;
                this.f80661b = i11;
                this.f80662c = bArr;
                this.f80663d = i12;
            }

            @Override // ve0.c0
            public long contentLength() {
                return this.f80661b;
            }

            @Override // ve0.c0
            /* JADX INFO: renamed from: contentType, reason: from getter */
            public x getF80660a() {
                return this.f80660a;
            }

            @Override // ve0.c0
            public void writeTo(jf0.f sink) throws IOException {
                kotlin.jvm.internal.s.i(sink, "sink");
                sink.write(this.f80662c, this.f80663d, this.f80661b);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c0 n(Companion companion, String str, x xVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                xVar = null;
            }
            return companion.b(str, xVar);
        }

        public static /* synthetic */ c0 o(Companion companion, jf0.h hVar, x xVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                xVar = null;
            }
            return companion.c(hVar, xVar);
        }

        public static /* synthetic */ c0 p(Companion companion, x xVar, byte[] bArr, int i11, int i12, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                i11 = 0;
            }
            if ((i13 & 8) != 0) {
                i12 = bArr.length;
            }
            return companion.i(xVar, bArr, i11, i12);
        }

        public static /* synthetic */ c0 q(Companion companion, byte[] bArr, x xVar, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                xVar = null;
            }
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = bArr.length;
            }
            return companion.m(bArr, xVar, i11, i12);
        }

        public final c0 a(File file, x xVar) {
            kotlin.jvm.internal.s.i(file, "<this>");
            return new C1191a(xVar, file);
        }

        public final c0 b(String str, x xVar) {
            kotlin.jvm.internal.s.i(str, "<this>");
            Charset charset = x60.d.UTF_8;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.INSTANCE.b(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.s.h(bytes, "this as java.lang.String).getBytes(charset)");
            return m(bytes, xVar, 0, bytes.length);
        }

        public final c0 c(jf0.h hVar, x xVar) {
            kotlin.jvm.internal.s.i(hVar, "<this>");
            return new b(xVar, hVar);
        }

        @l30.e
        public final c0 d(x contentType, File file) {
            kotlin.jvm.internal.s.i(file, "file");
            return a(file, contentType);
        }

        @l30.e
        public final c0 e(x contentType, String content) {
            kotlin.jvm.internal.s.i(content, "content");
            return b(content, contentType);
        }

        @l30.e
        public final c0 f(x contentType, jf0.h content) {
            kotlin.jvm.internal.s.i(content, "content");
            return c(content, contentType);
        }

        @l30.e
        public final c0 g(x xVar, byte[] content) {
            kotlin.jvm.internal.s.i(content, "content");
            return p(this, xVar, content, 0, 0, 12, null);
        }

        @l30.e
        public final c0 h(x xVar, byte[] content, int i11) {
            kotlin.jvm.internal.s.i(content, "content");
            return p(this, xVar, content, i11, 0, 8, null);
        }

        @l30.e
        public final c0 i(x contentType, byte[] content, int offset, int byteCount) {
            kotlin.jvm.internal.s.i(content, "content");
            return m(content, contentType, offset, byteCount);
        }

        public final c0 j(byte[] bArr) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            return q(this, bArr, null, 0, 0, 7, null);
        }

        public final c0 k(byte[] bArr, x xVar) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            return q(this, bArr, xVar, 0, 0, 6, null);
        }

        public final c0 l(byte[] bArr, x xVar, int i11) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            return q(this, bArr, xVar, i11, 0, 4, null);
        }

        public final c0 m(byte[] bArr, x xVar, int i11, int i12) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            we0.d.l(bArr.length, i11, i12);
            return new c(xVar, i12, bArr, i11);
        }

        private Companion() {
        }
    }

    public static final c0 create(File file, x xVar) {
        return INSTANCE.a(file, xVar);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    /* JADX INFO: renamed from: contentType */
    public abstract x getF80660a();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(jf0.f sink) throws IOException;

    public static final c0 create(String str, x xVar) {
        return INSTANCE.b(str, xVar);
    }

    public static final c0 create(jf0.h hVar, x xVar) {
        return INSTANCE.c(hVar, xVar);
    }

    @l30.e
    public static final c0 create(x xVar, File file) {
        return INSTANCE.d(xVar, file);
    }

    @l30.e
    public static final c0 create(x xVar, String str) {
        return INSTANCE.e(xVar, str);
    }

    @l30.e
    public static final c0 create(x xVar, jf0.h hVar) {
        return INSTANCE.f(xVar, hVar);
    }

    @l30.e
    public static final c0 create(x xVar, byte[] bArr) {
        return INSTANCE.g(xVar, bArr);
    }

    @l30.e
    public static final c0 create(x xVar, byte[] bArr, int i11) {
        return INSTANCE.h(xVar, bArr, i11);
    }

    @l30.e
    public static final c0 create(x xVar, byte[] bArr, int i11, int i12) {
        return INSTANCE.i(xVar, bArr, i11, i12);
    }

    public static final c0 create(byte[] bArr) {
        return INSTANCE.j(bArr);
    }

    public static final c0 create(byte[] bArr, x xVar) {
        return INSTANCE.k(bArr, xVar);
    }

    public static final c0 create(byte[] bArr, x xVar, int i11) {
        return INSTANCE.l(bArr, xVar, i11);
    }

    public static final c0 create(byte[] bArr, x xVar, int i11, int i12) {
        return INSTANCE.m(bArr, xVar, i11, i12);
    }
}
