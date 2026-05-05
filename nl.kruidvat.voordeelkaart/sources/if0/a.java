package if0;

import com.adyen.threeds2.R;
import ef0.h;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import jf0.e;
import jf0.g;
import jf0.p;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.b0;
import ve0.c0;
import ve0.d0;
import ve0.e0;
import ve0.j;
import ve0.u;
import ve0.w;
import ve0.x;
import x60.r;

/* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u000e\u001cB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00108\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001c\u0010#¨\u0006$"}, d2 = {"Lif0/a;", "Lve0/w;", "Lif0/a$b;", "logger", "<init>", "(Lif0/a$b;)V", "Lve0/u;", "headers", "", "i", "Ll30/j0;", "c", "(Lve0/u;I)V", "", "a", "(Lve0/u;)Z", "Lif0/a$a;", "level", "d", "(Lif0/a$a;)Lif0/a;", "Lve0/w$a;", "chain", "Lve0/d0;", "intercept", "(Lve0/w$a;)Lve0/d0;", "Lif0/a$b;", "", "", "b", "Ljava/util/Set;", "headersToRedact", "<set-?>", "Lif0/a$a;", "getLevel", "()Lif0/a$a;", "(Lif0/a$a;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private volatile Set<String> headersToRedact;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private volatile EnumC0547a level;

    /* JADX INFO: renamed from: if0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lif0/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public enum EnumC0547a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lif0/a$b;", "", "", "message", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f38394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f38393b = new Companion.C0549a();

        /* JADX INFO: renamed from: if0.a$b$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lif0/a$b$a;", "", "<init>", "()V", "Lif0/a$b;", "DEFAULT", "Lif0/a$b;", "a", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f38394a = new Companion();

            /* JADX INFO: renamed from: if0.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpLoggingInterceptor.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lif0/a$b$a$a;", "Lif0/a$b;", "<init>", "()V", "", "message", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "okhttp-logging-interceptor"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            private static final class C0549a implements b {
                @Override // if0.a.b
                public void a(String message) {
                    s.i(message, "message");
                    h.k(h.INSTANCE.g(), message, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }

        void a(String message);
    }

    public a(b logger) {
        s.i(logger, "logger");
        this.logger = logger;
        this.headersToRedact = a1.d();
        this.level = EnumC0547a.NONE;
    }

    private final boolean a(u headers) {
        String strB = headers.b("Content-Encoding");
        return (strB == null || r.H(strB, "identity", true) || r.H(strB, "gzip", true)) ? false : true;
    }

    private final void c(u headers, int i11) {
        String strG = this.headersToRedact.contains(headers.c(i11)) ? "██" : headers.g(i11);
        this.logger.a(headers.c(i11) + ": " + strG);
    }

    public final void b(EnumC0547a enumC0547a) {
        s.i(enumC0547a, "<set-?>");
        this.level = enumC0547a;
    }

    public final a d(EnumC0547a level) {
        s.i(level, "level");
        this.level = level;
        return this;
    }

    @Override // ve0.w
    public d0 intercept(w.a chain) throws Exception {
        String string;
        long j11;
        e0 e0Var;
        boolean z11;
        char c11;
        String string2;
        Charset UTF_8;
        Charset UTF_82;
        s.i(chain, "chain");
        EnumC0547a enumC0547a = this.level;
        b0 b0VarF = chain.f();
        if (enumC0547a == EnumC0547a.NONE) {
            return chain.a(b0VarF);
        }
        boolean z12 = enumC0547a == EnumC0547a.BODY;
        boolean z13 = z12 || enumC0547a == EnumC0547a.HEADERS;
        c0 body = b0VarF.getBody();
        j jVarB = chain.b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(b0VarF.getMethod());
        sb2.append(' ');
        sb2.append(b0VarF.getUrl());
        if (jVarB != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(jVarB.a());
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        String string3 = sb2.toString();
        if (!z13 && body != null) {
            string3 = string3 + " (" + body.contentLength() + "-byte body)";
        }
        this.logger.a(string3);
        if (z13) {
            u headers = b0VarF.getHeaders();
            j11 = -1;
            if (body != null) {
                x contentType = body.getContentType();
                if (contentType != null && headers.b("Content-Type") == null) {
                    this.logger.a("Content-Type: " + contentType);
                }
                if (body.contentLength() != -1 && headers.b("Content-Length") == null) {
                    this.logger.a("Content-Length: " + body.contentLength());
                }
            }
            int size = headers.size();
            for (int i11 = 0; i11 < size; i11++) {
                c(headers, i11);
            }
            if (!z12 || body == null) {
                this.logger.a("--> END " + b0VarF.getMethod());
            } else if (a(b0VarF.getHeaders())) {
                this.logger.a("--> END " + b0VarF.getMethod() + " (encoded body omitted)");
            } else if (body.isDuplex()) {
                this.logger.a("--> END " + b0VarF.getMethod() + " (duplex request body omitted)");
            } else if (body.isOneShot()) {
                this.logger.a("--> END " + b0VarF.getMethod() + " (one-shot body omitted)");
            } else {
                e eVar = new e();
                body.writeTo(eVar);
                x contentType2 = body.getContentType();
                if (contentType2 == null || (UTF_82 = contentType2.c(StandardCharsets.UTF_8)) == null) {
                    UTF_82 = StandardCharsets.UTF_8;
                    s.h(UTF_82, "UTF_8");
                }
                this.logger.a("");
                if (if0.b.a(eVar)) {
                    this.logger.a(eVar.o1(UTF_82));
                    this.logger.a("--> END " + b0VarF.getMethod() + " (" + body.contentLength() + "-byte body)");
                } else {
                    this.logger.a("--> END " + b0VarF.getMethod() + " (binary " + body.contentLength() + "-byte body omitted)");
                }
            }
        } else {
            j11 = -1;
        }
        long jNanoTime = System.nanoTime();
        try {
            d0 d0VarA = chain.a(b0VarF);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            e0 body2 = d0VarA.getBody();
            s.f(body2);
            long contentLength = body2.getContentLength();
            String str = contentLength != j11 ? contentLength + "-byte" : "unknown-length";
            b bVar = this.logger;
            StringBuilder sb4 = new StringBuilder();
            boolean z14 = z13;
            sb4.append("<-- ");
            sb4.append(d0VarA.getCode());
            if (d0VarA.getMessage().length() == 0) {
                e0Var = body2;
                z11 = z12;
                string2 = "";
                c11 = ' ';
            } else {
                String message = d0VarA.getMessage();
                e0Var = body2;
                StringBuilder sb5 = new StringBuilder();
                z11 = z12;
                c11 = ' ';
                sb5.append(' ');
                sb5.append(message);
                string2 = sb5.toString();
            }
            sb4.append(string2);
            sb4.append(c11);
            sb4.append(d0VarA.getRequest().getUrl());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb4.append(z14 ? "" : ", " + str + " body");
            sb4.append(')');
            bVar.a(sb4.toString());
            if (z14) {
                u headers2 = d0VarA.getHeaders();
                int size2 = headers2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    c(headers2, i12);
                }
                if (z11 && bf0.e.b(d0VarA)) {
                    if (a(d0VarA.getHeaders())) {
                        this.logger.a("<-- END HTTP (encoded body omitted)");
                        return d0VarA;
                    }
                    g source = e0Var.getSource();
                    source.request(Long.MAX_VALUE);
                    e eVarJ = source.getBufferField();
                    Long l11 = null;
                    if (r.H("gzip", headers2.b("Content-Encoding"), true)) {
                        Long lValueOf = Long.valueOf(eVarJ.getSize());
                        p pVar = new p(eVarJ.clone());
                        try {
                            eVarJ = new e();
                            eVarJ.Q(pVar);
                            v30.b.a(pVar, null);
                            l11 = lValueOf;
                        } finally {
                        }
                    }
                    x f80721c = e0Var.getF80721c();
                    if (f80721c == null || (UTF_8 = f80721c.c(StandardCharsets.UTF_8)) == null) {
                        UTF_8 = StandardCharsets.UTF_8;
                        s.h(UTF_8, "UTF_8");
                    }
                    if (!if0.b.a(eVarJ)) {
                        this.logger.a("");
                        this.logger.a("<-- END HTTP (binary " + eVarJ.getSize() + "-byte body omitted)");
                        return d0VarA;
                    }
                    if (contentLength != 0) {
                        this.logger.a("");
                        this.logger.a(eVarJ.clone().o1(UTF_8));
                    }
                    if (l11 == null) {
                        this.logger.a("<-- END HTTP (" + eVarJ.getSize() + "-byte body)");
                        return d0VarA;
                    }
                    this.logger.a("<-- END HTTP (" + eVarJ.getSize() + "-byte, " + l11 + "-gzipped-byte body)");
                    return d0VarA;
                }
                this.logger.a("<-- END HTTP");
            }
            return d0VarA;
        } catch (Exception e11) {
            this.logger.a("<-- HTTP FAILED: " + e11);
            throw e11;
        }
    }

    public /* synthetic */ a(b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? b.f38393b : bVar);
    }
}
