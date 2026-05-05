package ve0;

import com.adyen.threeds2.R;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 !2\u00020\u0001:\u0002\u001e!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lve0/e0;", "Ljava/io/Closeable;", "<init>", "()V", "Ljava/nio/charset/Charset;", "k", "()Ljava/nio/charset/Charset;", "Lve0/x;", "u", "()Lve0/x;", "", "s", "()J", "Ljava/io/InputStream;", "e", "()Ljava/io/InputStream;", "Ljf0/g;", "G1", "()Ljf0/g;", "", "f", "()[B", "Ljava/io/Reader;", "g", "()Ljava/io/Reader;", "", "A", "()Ljava/lang/String;", "Ll30/j0;", "close", "a", "Ljava/io/Reader;", "reader", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class e0 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Reader reader;

    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lve0/e0$a;", "Ljava/io/Reader;", "Ljf0/g;", "source", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Ljf0/g;Ljava/nio/charset/Charset;)V", "", "cbuf", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21728m, "len", "read", "([CII)I", "Ll30/j0;", "close", "()V", "a", "Ljf0/g;", "b", "Ljava/nio/charset/Charset;", "", "c", "Z", "closed", "d", "Ljava/io/Reader;", "delegate", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final jf0.g source;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Charset charset;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private Reader delegate;

        public a(jf0.g source, Charset charset) {
            kotlin.jvm.internal.s.i(source, "source");
            kotlin.jvm.internal.s.i(charset, "charset");
            this.source = source;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            j0 j0Var;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader != null) {
                reader.close();
                j0Var = j0.f45804a;
            } else {
                j0Var = null;
            }
            if (j0Var == null) {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            kotlin.jvm.internal.s.i(cbuf, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.Q1(), we0.d.I(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, off, len);
        }
    }

    /* JADX INFO: renamed from: ve0.e0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lve0/e0$b;", "", "<init>", "()V", "", "Lve0/x;", "contentType", "Lve0/e0;", "a", "(Ljava/lang/String;Lve0/x;)Lve0/e0;", "", "d", "([BLve0/x;)Lve0/e0;", "Ljf0/g;", "", "contentLength", "b", "(Ljf0/g;Lve0/x;J)Lve0/e0;", "content", "c", "(Lve0/x;JLjf0/g;)Lve0/e0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: ve0.e0$b$a */
        /* JADX INFO: compiled from: ResponseBody.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"ve0/e0$b$a", "Lve0/e0;", "Lve0/x;", "u", "()Lve0/x;", "", "s", "()J", "Ljf0/g;", "G1", "()Ljf0/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends e0 {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x f80721c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f80722d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ jf0.g f80723e;

            a(x xVar, long j11, jf0.g gVar) {
                this.f80721c = xVar;
                this.f80722d = j11;
                this.f80723e = gVar;
            }

            @Override // ve0.e0
            /* JADX INFO: renamed from: G1, reason: from getter */
            public jf0.g getF80723e() {
                return this.f80723e;
            }

            @Override // ve0.e0
            /* JADX INFO: renamed from: s, reason: from getter */
            public long getF80722d() {
                return this.f80722d;
            }

            @Override // ve0.e0
            /* JADX INFO: renamed from: u, reason: from getter */
            public x getF80721c() {
                return this.f80721c;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ e0 e(Companion companion, String str, x xVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                xVar = null;
            }
            return companion.a(str, xVar);
        }

        public static /* synthetic */ e0 f(Companion companion, byte[] bArr, x xVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                xVar = null;
            }
            return companion.d(bArr, xVar);
        }

        public final e0 a(String str, x xVar) {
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
            jf0.e eVarE2 = new jf0.e().e2(str, charset);
            return b(eVarE2, xVar, eVarE2.getSize());
        }

        public final e0 b(jf0.g gVar, x xVar, long j11) {
            kotlin.jvm.internal.s.i(gVar, "<this>");
            return new a(xVar, j11, gVar);
        }

        @l30.e
        public final e0 c(x contentType, long contentLength, jf0.g content) {
            kotlin.jvm.internal.s.i(content, "content");
            return b(content, contentType, contentLength);
        }

        public final e0 d(byte[] bArr, x xVar) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            return b(new jf0.e().write(bArr), xVar, bArr.length);
        }

        private Companion() {
        }
    }

    private final Charset k() {
        Charset charsetC;
        x f80721c = getF80721c();
        return (f80721c == null || (charsetC = f80721c.c(x60.d.UTF_8)) == null) ? x60.d.UTF_8 : charsetC;
    }

    @l30.e
    public static final e0 z(x xVar, long j11, jf0.g gVar) {
        return INSTANCE.c(xVar, j11, gVar);
    }

    public final String A() throws IOException {
        jf0.g f80723e = getF80723e();
        try {
            String strO1 = f80723e.o1(we0.d.I(f80723e, k()));
            v30.b.a(f80723e, null);
            return strO1;
        } finally {
        }
    }

    /* JADX INFO: renamed from: G1 */
    public abstract jf0.g getF80723e();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        we0.d.m(getF80723e());
    }

    public final InputStream e() {
        return getF80723e().Q1();
    }

    public final byte[] f() throws IOException {
        long f80722d = getF80722d();
        if (f80722d > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + f80722d);
        }
        jf0.g f80723e = getF80723e();
        try {
            byte[] bArrY0 = f80723e.Y0();
            v30.b.a(f80723e, null);
            int length = bArrY0.length;
            if (f80722d == -1 || f80722d == length) {
                return bArrY0;
            }
            throw new IOException("Content-Length (" + f80722d + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader g() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(getF80723e(), k());
        this.reader = aVar;
        return aVar;
    }

    /* JADX INFO: renamed from: s */
    public abstract long getF80722d();

    /* JADX INFO: renamed from: u */
    public abstract x getF80721c();
}
