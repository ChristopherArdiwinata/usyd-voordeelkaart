package cf0;

import bf0.d;
import bf0.k;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import jf0.m0;
import jf0.n0;
import jf0.o;
import jf0.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.HTTP;
import ve0.b0;
import ve0.d0;
import ve0.n;
import ve0.u;
import ve0.v;
import ve0.z;
import x60.r;

/* JADX INFO: compiled from: Http1ExchangeCodec.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 /2\u00020\u0001:\u00070?#-+:'B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001dH\u0016¢\u0006\u0004\b/\u0010&J\u000f\u00100\u001a\u00020\u001dH\u0016¢\u0006\u0004\b0\u0010&J\u001d\u00105\u001a\u00020\u001d2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b<\u0010=R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010>R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010CR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010HR\u0018\u0010K\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010JR\u0018\u0010N\u001a\u000207*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0018\u0010N\u001a\u000207*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lcf0/b;", "Lbf0/d;", "Lve0/z;", "client", "Laf0/f;", "connection", "Ljf0/g;", "source", "Ljf0/f;", "sink", "<init>", "(Lve0/z;Laf0/f;Ljf0/g;Ljf0/f;)V", "Ljf0/m0;", "u", "()Ljf0/m0;", "x", "", "length", "Ljf0/n0;", "w", "(J)Ljf0/n0;", "Lve0/v;", "url", "v", "(Lve0/v;)Ljf0/n0;", "y", "()Ljf0/n0;", "Ljf0/o;", "timeout", "Ll30/j0;", "r", "(Ljf0/o;)V", "Lve0/b0;", "request", "contentLength", "c", "(Lve0/b0;J)Ljf0/m0;", "cancel", "()V", "g", "(Lve0/b0;)V", "Lve0/d0;", "response", "e", "(Lve0/d0;)J", "d", "(Lve0/d0;)Ljf0/n0;", "h", "a", "Lve0/u;", "headers", "", "requestLine", "A", "(Lve0/u;Ljava/lang/String;)V", "", "expectContinue", "Lve0/d0$a;", "f", "(Z)Lve0/d0$a;", "z", "(Lve0/d0;)V", "Lve0/z;", "b", "Laf0/f;", "()Laf0/f;", "Ljf0/g;", "Ljf0/f;", "", "I", "state", "Lcf0/a;", "Lcf0/a;", "headersReader", "Lve0/u;", "trailers", "t", "(Lve0/d0;)Z", "isChunked", "s", "(Lve0/b0;)Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final af0.f connection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final jf0.g source;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final jf0.f sink;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final cf0.a headersReader;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private u trailers;

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b¢\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcf0/b$a;", "Ljf0/n0;", "<init>", "(Lcf0/b;)V", "Ljf0/o0;", "o", "()Ljf0/o0;", "Ljf0/e;", "sink", "", "byteCount", i.f21754o, "(Ljf0/e;J)J", "Ll30/j0;", "f", "()V", "Ljf0/o;", "a", "Ljf0/o;", "getTimeout", "()Ljf0/o;", "timeout", "", "b", "Z", "e", "()Z", "g", "(Z)V", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private abstract class a implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o timeout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public a() {
            this.timeout = new o(b.this.source.getTimeout());
        }

        @Override // jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            s.i(sink, "sink");
            try {
                return b.this.source.H1(sink, byteCount);
            } catch (IOException e11) {
                b.this.getConnection().z();
                f();
                throw e11;
            }
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        protected final boolean getClosed() {
            return this.closed;
        }

        public final void f() {
            if (b.this.state == 6) {
                return;
            }
            if (b.this.state == 5) {
                b.this.r(this.timeout);
                b.this.state = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.state);
            }
        }

        protected final void g(boolean z11) {
            this.closed = z11;
        }

        @Override // jf0.n0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: renamed from: cf0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcf0/b$b;", "Ljf0/m0;", "<init>", "(Lcf0/b;)V", "Ljf0/o0;", "o", "()Ljf0/o0;", "Ljf0/e;", "source", "", "byteCount", "Ll30/j0;", "c0", "(Ljf0/e;J)V", "flush", "()V", "close", "Ljf0/o;", "a", "Ljf0/o;", "timeout", "", "b", "Z", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class C0204b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o timeout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public C0204b() {
            this.timeout = new o(b.this.sink.getTimeout());
        }

        @Override // jf0.m0
        public void c0(jf0.e source, long byteCount) throws IOException {
            s.i(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (byteCount == 0) {
                return;
            }
            b.this.sink.r1(byteCount);
            b.this.sink.f0(HTTP.CRLF);
            b.this.sink.c0(source, byteCount);
            b.this.sink.f0(HTTP.CRLF);
        }

        @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            b.this.sink.f0("0\r\n\r\n");
            b.this.r(this.timeout);
            b.this.state = 3;
        }

        @Override // jf0.m0, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            b.this.sink.flush();
        }

        @Override // jf0.m0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcf0/b$c;", "Lcf0/b$a;", "Lcf0/b;", "Lve0/v;", "url", "<init>", "(Lcf0/b;Lve0/v;)V", "Ll30/j0;", "k", "()V", "Ljf0/e;", "sink", "", "byteCount", i.f21754o, "(Ljf0/e;J)J", "close", "d", "Lve0/v;", "e", "J", "bytesRemainingInChunk", "", "f", "Z", "hasMoreChunks", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final v url;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private long bytesRemainingInChunk;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean hasMoreChunks;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f12967g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, v url) {
            super();
            s.i(url, "url");
            this.f12967g = bVar;
            this.url = url;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        private final void k() throws IOException {
            if (this.bytesRemainingInChunk != -1) {
                this.f12967g.source.s0();
            }
            try {
                this.bytesRemainingInChunk = this.f12967g.source.N1();
                String string = r.m1(this.f12967g.source.s0()).toString();
                if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !r.V(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    b bVar = this.f12967g;
                    bVar.trailers = bVar.headersReader.a();
                    z zVar = this.f12967g.client;
                    s.f(zVar);
                    n cookieJar = zVar.getCookieJar();
                    v vVar = this.url;
                    u uVar = this.f12967g.trailers;
                    s.f(uVar);
                    bf0.e.f(cookieJar, vVar, uVar);
                    f();
                }
            } catch (NumberFormatException e11) {
                throw new ProtocolException(e11.getMessage());
            }
        }

        @Override // cf0.b.a, jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            s.i(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j11 = this.bytesRemainingInChunk;
            if (j11 == 0 || j11 == -1) {
                k();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long jH1 = super.H1(sink, Math.min(byteCount, this.bytesRemainingInChunk));
            if (jH1 != -1) {
                this.bytesRemainingInChunk -= jH1;
                return jH1;
            }
            this.f12967g.getConnection().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            f();
            throw protocolException;
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !we0.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f12967g.getConnection().z();
                f();
            }
            g(true);
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcf0/b$e;", "Lcf0/b$a;", "Lcf0/b;", "", "bytesRemaining", "<init>", "(Lcf0/b;J)V", "Ljf0/e;", "sink", "byteCount", i.f21754o, "(Ljf0/e;J)J", "Ll30/j0;", "close", "()V", "d", "J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class e extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private long bytesRemaining;

        public e(long j11) {
            super();
            this.bytesRemaining = j11;
            if (j11 == 0) {
                f();
            }
        }

        @Override // cf0.b.a, jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            s.i(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.bytesRemaining;
            if (j11 == 0) {
                return -1L;
            }
            long jH1 = super.H1(sink, Math.min(j11, byteCount));
            if (jH1 == -1) {
                b.this.getConnection().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                f();
                throw protocolException;
            }
            long j12 = this.bytesRemaining - jH1;
            this.bytesRemaining = j12;
            if (j12 == 0) {
                f();
            }
            return jH1;
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !we0.d.s(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.getConnection().z();
                f();
            }
            g(true);
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcf0/b$f;", "Ljf0/m0;", "<init>", "(Lcf0/b;)V", "Ljf0/o0;", "o", "()Ljf0/o0;", "Ljf0/e;", "source", "", "byteCount", "Ll30/j0;", "c0", "(Ljf0/e;J)V", "flush", "()V", "close", "Ljf0/o;", "a", "Ljf0/o;", "timeout", "", "b", "Z", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class f implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final o timeout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public f() {
            this.timeout = new o(b.this.sink.getTimeout());
        }

        @Override // jf0.m0
        public void c0(jf0.e source, long byteCount) throws IOException {
            s.i(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            we0.d.l(source.getSize(), 0L, byteCount);
            b.this.sink.c0(source, byteCount);
        }

        @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            b.this.r(this.timeout);
            b.this.state = 3;
        }

        @Override // jf0.m0, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                return;
            }
            b.this.sink.flush();
        }

        @Override // jf0.m0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcf0/b$g;", "Lcf0/b$a;", "Lcf0/b;", "<init>", "(Lcf0/b;)V", "Ljf0/e;", "sink", "", "byteCount", i.f21754o, "(Ljf0/e;J)J", "Ll30/j0;", "close", "()V", "", "d", "Z", "inputExhausted", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class g extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean inputExhausted;

        public g() {
            super();
        }

        @Override // cf0.b.a, jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            s.i(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long jH1 = super.H1(sink, byteCount);
            if (jH1 != -1) {
                return jH1;
            }
            this.inputExhausted = true;
            f();
            return -1L;
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                f();
            }
            g(true);
        }
    }

    public b(z zVar, af0.f connection, jf0.g source, jf0.f sink) {
        s.i(connection, "connection");
        s.i(source, "source");
        s.i(sink, "sink");
        this.client = zVar;
        this.connection = connection;
        this.source = source;
        this.sink = sink;
        this.headersReader = new cf0.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(o timeout) {
        o0 delegate = timeout.getDelegate();
        timeout.j(o0.f42079e);
        delegate.a();
        delegate.b();
    }

    private final boolean s(b0 b0Var) {
        return r.H("chunked", b0Var.d("Transfer-Encoding"), true);
    }

    private final boolean t(d0 d0Var) {
        return r.H("chunked", d0.E(d0Var, "Transfer-Encoding", null, 2, null), true);
    }

    private final m0 u() {
        if (this.state == 1) {
            this.state = 2;
            return new C0204b();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final n0 v(v url) {
        if (this.state == 4) {
            this.state = 5;
            return new c(this, url);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final n0 w(long length) {
        if (this.state == 4) {
            this.state = 5;
            return new e(length);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final m0 x() {
        if (this.state == 1) {
            this.state = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final n0 y() {
        if (this.state == 4) {
            this.state = 5;
            getConnection().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    public final void A(u headers, String requestLine) {
        s.i(headers, "headers");
        s.i(requestLine, "requestLine");
        if (this.state != 0) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        this.sink.f0(requestLine).f0(HTTP.CRLF);
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.sink.f0(headers.c(i11)).f0(": ").f0(headers.g(i11)).f0(HTTP.CRLF);
        }
        this.sink.f0(HTTP.CRLF);
        this.state = 1;
    }

    @Override // bf0.d
    public void a() {
        this.sink.flush();
    }

    @Override // bf0.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public af0.f getConnection() {
        return this.connection;
    }

    @Override // bf0.d
    public m0 c(b0 request, long contentLength) throws ProtocolException {
        s.i(request, "request");
        if (request.getBody() != null && request.getBody().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (contentLength != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // bf0.d
    public void cancel() {
        getConnection().e();
    }

    @Override // bf0.d
    public n0 d(d0 response) {
        s.i(response, "response");
        if (!bf0.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.getRequest().getUrl());
        }
        long jV = we0.d.v(response);
        return jV != -1 ? w(jV) : y();
    }

    @Override // bf0.d
    public long e(d0 response) {
        s.i(response, "response");
        if (!bf0.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return we0.d.v(response);
    }

    @Override // bf0.d
    public d0.a f(boolean expectContinue) {
        int i11 = this.state;
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        try {
            k kVarA = k.INSTANCE.a(this.headersReader.b());
            d0.a aVarK = new d0.a().p(kVarA.protocol).g(kVarA.code).m(kVarA.message).k(this.headersReader.a());
            if (expectContinue && kVarA.code == 100) {
                return null;
            }
            int i12 = kVarA.code;
            if (i12 == 100) {
                this.state = 3;
                return aVarK;
            }
            if (102 > i12 || i12 >= 200) {
                this.state = 4;
                return aVarK;
            }
            this.state = 3;
            return aVarK;
        } catch (EOFException e11) {
            throw new IOException("unexpected end of stream on " + getConnection().getRoute().getAddress().getUrl().r(), e11);
        }
    }

    @Override // bf0.d
    public void g(b0 request) {
        s.i(request, "request");
        bf0.i iVar = bf0.i.f10342a;
        Proxy.Type type = getConnection().getRoute().getProxy().type();
        s.h(type, "connection.route().proxy.type()");
        A(request.getHeaders(), iVar.a(request, type));
    }

    @Override // bf0.d
    public void h() throws IOException {
        this.sink.flush();
    }

    public final void z(d0 response) {
        s.i(response, "response");
        long jV = we0.d.v(response);
        if (jV == -1) {
            return;
        }
        n0 n0VarW = w(jV);
        we0.d.L(n0VarW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        n0VarW.close();
    }
}
