package df0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import jf0.m0;
import jf0.n0;
import jf0.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import okhttp3.internal.http2.StreamResetException;
import ve0.u;

/* JADX INFO: compiled from: Http2Stream.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 T2\u00020\u0001:\u0004.*0\u001eB3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b)\u0010!J\u000f\u0010*\u001a\u00020\u001dH\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001dH\u0000¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020\u001dH\u0000¢\u0006\u0004\b1\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b6\u00107R*\u0010=\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010/R*\u0010@\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010/R*\u0010C\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00109\u001a\u0004\bA\u0010;\"\u0004\bB\u0010/R*\u0010F\u001a\u00020,2\u0006\u00108\u001a\u00020,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b \u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010/R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\t0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010HR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010#\u001a\u00060MR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001e\u0010V\u001a\u00060RR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010S\u001a\u0004\bT\u0010UR\u001e\u0010[\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010X\u001a\u0004\bY\u0010ZR\u001e\u0010]\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010X\u001a\u0004\b\\\u0010ZR$\u0010\u000e\u001a\u0004\u0018\u00010\r8@@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010^\u001a\u0004\bJ\u0010_\"\u0004\b`\u0010!R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010a\u001a\u0004\bN\u0010b\"\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0011\u0010i\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bh\u0010f¨\u0006j"}, d2 = {"Ldf0/h;", "", "", "id", "Ldf0/e;", "connection", "", "outFinished", "inFinished", "Lve0/u;", "headers", "<init>", "(ILdf0/e;ZZLve0/u;)V", "Ldf0/a;", "errorCode", "Ljava/io/IOException;", "errorException", "e", "(Ldf0/a;Ljava/io/IOException;)Z", "C", "()Lve0/u;", "Ljf0/o0;", "v", "()Ljf0/o0;", "E", "Ljf0/m0;", "n", "()Ljf0/m0;", "rstStatusCode", "Ll30/j0;", "d", "(Ldf0/a;Ljava/io/IOException;)V", "f", "(Ldf0/a;)V", "Ljf0/g;", "source", "length", "w", "(Ljf0/g;I)V", "x", "(Lve0/u;Z)V", "y", "b", "()V", "", "delta", "a", "(J)V", "c", m20.a.f49006c, "I", "j", "()I", "Ldf0/e;", "g", "()Ldf0/e;", "<set-?>", "J", "l", "()J", "A", "readBytesTotal", "k", "z", "readBytesAcknowledged", "r", "B", "writeBytesTotal", "q", "setWriteBytesMaximum$okhttp", "writeBytesMaximum", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "headersQueue", "h", "Z", "hasResponseHeaders", "Ldf0/h$c;", "i", "Ldf0/h$c;", "p", "()Ldf0/h$c;", "Ldf0/h$b;", "Ldf0/h$b;", "o", "()Ldf0/h$b;", "sink", "Ldf0/h$d;", "Ldf0/h$d;", "m", "()Ldf0/h$d;", "readTimeout", "s", "writeTimeout", "Ldf0/a;", "()Ldf0/a;", "setErrorCode$okhttp", "Ljava/io/IOException;", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "u", "()Z", "isOpen", "t", "isLocallyInitiated", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e connection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayDeque<u> headersQueue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean hasResponseHeaders;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final c source;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b sink;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final d readTimeout;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final d writeTimeout;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private a errorCode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private IOException errorException;

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\tR\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\t¨\u0006*"}, d2 = {"Ldf0/h$b;", "Ljf0/m0;", "", "finished", "<init>", "(Ldf0/h;Z)V", "outFinishedOnLastFrame", "Ll30/j0;", "e", "(Z)V", "Ljf0/e;", "source", "", "byteCount", "c0", "(Ljf0/e;J)V", "flush", "()V", "Ljf0/o0;", "o", "()Ljf0/o0;", "close", "a", "Z", "g", "()Z", "setFinished", "b", "Ljf0/e;", "sendBuffer", "Lve0/u;", "c", "Lve0/u;", "getTrailers", "()Lve0/u;", "setTrailers", "(Lve0/u;)V", "trailers", "d", "f", "setClosed", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final jf0.e sendBuffer = new jf0.e();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private u trailers;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public b(boolean z11) {
            this.finished = z11;
        }

        /* JADX WARN: Finally extract failed */
        private final void e(boolean outFinishedOnLastFrame) throws IOException {
            long jMin;
            boolean z11;
            h hVar = h.this;
            synchronized (hVar) {
                try {
                    hVar.getWriteTimeout().v();
                    while (hVar.getWriteBytesTotal() >= hVar.getWriteBytesMaximum() && !this.finished && !this.closed && hVar.h() == null) {
                        try {
                            hVar.D();
                        } catch (Throwable th2) {
                            hVar.getWriteTimeout().C();
                            throw th2;
                        }
                    }
                    hVar.getWriteTimeout().C();
                    hVar.c();
                    jMin = Math.min(hVar.getWriteBytesMaximum() - hVar.getWriteBytesTotal(), this.sendBuffer.getSize());
                    hVar.B(hVar.getWriteBytesTotal() + jMin);
                    z11 = outFinishedOnLastFrame && jMin == this.sendBuffer.getSize();
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            h.this.getWriteTimeout().v();
            try {
                h.this.getConnection().h2(h.this.getId(), z11, this.sendBuffer, jMin);
            } finally {
                h.this.getWriteTimeout().C();
            }
        }

        @Override // jf0.m0
        public void c0(jf0.e source, long byteCount) throws IOException {
            s.i(source, "source");
            h hVar = h.this;
            if (!we0.d.f84115h || !Thread.holdsLock(hVar)) {
                this.sendBuffer.c0(source, byteCount);
                while (this.sendBuffer.getSize() >= 16384) {
                    e(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
        }

        @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            h hVar = h.this;
            if (we0.d.f84115h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = h.this;
            synchronized (hVar2) {
                if (this.closed) {
                    return;
                }
                boolean z11 = hVar2.h() == null;
                j0 j0Var = j0.f45804a;
                if (!h.this.getSink().finished) {
                    boolean z12 = this.sendBuffer.getSize() > 0;
                    if (this.trailers != null) {
                        while (this.sendBuffer.getSize() > 0) {
                            e(false);
                        }
                        e connection = h.this.getConnection();
                        int id2 = h.this.getId();
                        u uVar = this.trailers;
                        s.f(uVar);
                        connection.i2(id2, z11, we0.d.O(uVar));
                    } else if (z12) {
                        while (this.sendBuffer.getSize() > 0) {
                            e(true);
                        }
                    } else if (z11) {
                        h.this.getConnection().h2(h.this.getId(), true, null, 0L);
                    }
                }
                synchronized (h.this) {
                    this.closed = true;
                    j0 j0Var2 = j0.f45804a;
                }
                h.this.getConnection().flush();
                h.this.b();
            }
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        @Override // jf0.m0, java.io.Flushable
        public void flush() throws IOException {
            h hVar = h.this;
            if (we0.d.f84115h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = h.this;
            synchronized (hVar2) {
                hVar2.c();
                j0 j0Var = j0.f45804a;
            }
            while (this.sendBuffer.getSize() > 0) {
                e(false);
                h.this.getConnection().flush();
            }
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        @Override // jf0.m0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return h.this.getWriteTimeout();
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010&\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00103\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b+\u0010\u001f\"\u0004\b2\u0010!¨\u00064"}, d2 = {"Ldf0/h$c;", "Ljf0/n0;", "", "maxByteCount", "", "finished", "<init>", "(Ldf0/h;JZ)V", "read", "Ll30/j0;", "u", "(J)V", "Ljf0/e;", "sink", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ljf0/g;", "source", "g", "(Ljf0/g;J)V", "Ljf0/o0;", "o", "()Ljf0/o0;", "close", "()V", "a", "J", "b", "Z", "f", "()Z", "k", "(Z)V", "c", "Ljf0/e;", "getReceiveBuffer", "()Ljf0/e;", "receiveBuffer", "d", "getReadBuffer", "readBuffer", "Lve0/u;", "e", "Lve0/u;", "getTrailers", "()Lve0/u;", "s", "(Lve0/u;)V", "trailers", "setClosed$okhttp", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class c implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long maxByteCount;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean finished;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final jf0.e receiveBuffer = new jf0.e();

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final jf0.e readBuffer = new jf0.e();

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private u trailers;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean closed;

        public c(long j11, boolean z11) {
            this.maxByteCount = j11;
            this.finished = z11;
        }

        private final void u(long read) {
            h hVar = h.this;
            if (!we0.d.f84115h || !Thread.holdsLock(hVar)) {
                h.this.getConnection().g2(read);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
        }

        @Override // jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            IOException errorException;
            boolean z11;
            long jH1;
            s.i(sink, "sink");
            long j11 = 0;
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            while (true) {
                h hVar = h.this;
                synchronized (hVar) {
                    hVar.getReadTimeout().v();
                    try {
                        if (hVar.h() == null || this.finished) {
                            errorException = null;
                        } else {
                            errorException = hVar.getErrorException();
                            if (errorException == null) {
                                a aVarH = hVar.h();
                                s.f(aVarH);
                                errorException = new StreamResetException(aVarH);
                            }
                        }
                        if (this.closed) {
                            throw new IOException("stream closed");
                        }
                        z11 = false;
                        if (this.readBuffer.getSize() > j11) {
                            jf0.e eVar = this.readBuffer;
                            jH1 = eVar.H1(sink, Math.min(byteCount, eVar.getSize()));
                            hVar.A(hVar.getReadBytesTotal() + jH1);
                            long readBytesTotal = hVar.getReadBytesTotal() - hVar.getReadBytesAcknowledged();
                            if (errorException == null && readBytesTotal >= hVar.getConnection().getOkHttpSettings().c() / 2) {
                                hVar.getConnection().m2(hVar.getId(), readBytesTotal);
                                hVar.z(hVar.getReadBytesTotal());
                            }
                        } else {
                            if (!this.finished && errorException == null) {
                                hVar.D();
                                z11 = true;
                            }
                            jH1 = -1;
                        }
                        hVar.getReadTimeout().C();
                        j0 j0Var = j0.f45804a;
                    } finally {
                    }
                }
                if (!z11) {
                    if (jH1 != -1) {
                        return jH1;
                    }
                    if (errorException == null) {
                        return -1L;
                    }
                    throw errorException;
                }
                j11 = 0;
            }
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            h hVar = h.this;
            synchronized (hVar) {
                this.closed = true;
                size = this.readBuffer.getSize();
                this.readBuffer.e();
                s.g(hVar, "null cannot be cast to non-null type java.lang.Object");
                hVar.notifyAll();
                j0 j0Var = j0.f45804a;
            }
            if (size > 0) {
                u(size);
            }
            h.this.b();
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        public final void g(jf0.g source, long byteCount) throws IOException {
            boolean z11;
            boolean z12;
            s.i(source, "source");
            h hVar = h.this;
            if (we0.d.f84115h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            long j11 = byteCount;
            while (j11 > 0) {
                synchronized (h.this) {
                    z11 = this.finished;
                    z12 = this.readBuffer.getSize() + j11 > this.maxByteCount;
                    j0 j0Var = j0.f45804a;
                }
                if (z12) {
                    source.skip(j11);
                    h.this.f(a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z11) {
                    source.skip(j11);
                    return;
                }
                long jH1 = source.H1(this.receiveBuffer, j11);
                if (jH1 == -1) {
                    throw new EOFException();
                }
                j11 -= jH1;
                h hVar2 = h.this;
                synchronized (hVar2) {
                    try {
                        if (this.closed) {
                            this.receiveBuffer.e();
                        } else {
                            boolean z13 = this.readBuffer.getSize() == 0;
                            this.readBuffer.Q(this.receiveBuffer);
                            if (z13) {
                                s.g(hVar2, "null cannot be cast to non-null type java.lang.Object");
                                hVar2.notifyAll();
                            }
                        }
                    } finally {
                    }
                }
            }
            u(byteCount);
        }

        public final void k(boolean z11) {
            this.finished = z11;
        }

        @Override // jf0.n0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return h.this.getReadTimeout();
        }

        public final void s(u uVar) {
            this.trailers = uVar;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Ldf0/h$d;", "Ljf0/c;", "<init>", "(Ldf0/h;)V", "Ll30/j0;", "B", "()V", "Ljava/io/IOException;", "cause", "x", "(Ljava/io/IOException;)Ljava/io/IOException;", "C", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class d extends jf0.c {
        public d() {
        }

        @Override // jf0.c
        protected void B() {
            h.this.f(a.CANCEL);
            h.this.getConnection().a2();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // jf0.c
        protected IOException x(IOException cause) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (cause != null) {
                socketTimeoutException.initCause(cause);
            }
            return socketTimeoutException;
        }
    }

    public h(int i11, e connection, boolean z11, boolean z12, u uVar) {
        s.i(connection, "connection");
        this.id = i11;
        this.connection = connection;
        this.writeBytesMaximum = connection.getPeerSettings().c();
        ArrayDeque<u> arrayDeque = new ArrayDeque<>();
        this.headersQueue = arrayDeque;
        this.source = new c(connection.getOkHttpSettings().c(), z12);
        this.sink = new b(z11);
        this.readTimeout = new d();
        this.writeTimeout = new d();
        if (uVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(uVar);
        }
    }

    private final boolean e(a errorCode, IOException errorException) {
        if (we0.d.f84115h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            }
            this.errorCode = errorCode;
            this.errorException = errorException;
            s.g(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.source.getFinished() && this.sink.getFinished()) {
                return false;
            }
            j0 j0Var = j0.f45804a;
            this.connection.Z1(this.id);
            return true;
        }
    }

    public final void A(long j11) {
        this.readBytesTotal = j11;
    }

    public final void B(long j11) {
        this.writeBytesTotal = j11;
    }

    public final synchronized u C() throws IOException {
        u uVarRemoveFirst;
        this.readTimeout.v();
        while (this.headersQueue.isEmpty() && this.errorCode == null) {
            try {
                D();
            } catch (Throwable th2) {
                this.readTimeout.C();
                throw th2;
            }
        }
        this.readTimeout.C();
        if (this.headersQueue.isEmpty()) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            a aVar = this.errorCode;
            s.f(aVar);
            throw new StreamResetException(aVar);
        }
        uVarRemoveFirst = this.headersQueue.removeFirst();
        s.h(uVarRemoveFirst, "headersQueue.removeFirst()");
        return uVarRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            s.g(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final o0 E() {
        return this.writeTimeout;
    }

    public final void a(long delta) {
        this.writeBytesMaximum += delta;
        if (delta > 0) {
            s.g(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() throws IOException {
        boolean z11;
        boolean zU;
        if (we0.d.f84115h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z11 = !this.source.getFinished() && this.source.getClosed() && (this.sink.getFinished() || this.sink.getClosed());
                zU = u();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            d(a.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.connection.Z1(this.id);
        }
    }

    public final void c() throws IOException {
        if (this.sink.getClosed()) {
            throw new IOException("stream closed");
        }
        if (this.sink.getFinished()) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            a aVar = this.errorCode;
            s.f(aVar);
            throw new StreamResetException(aVar);
        }
    }

    public final void d(a rstStatusCode, IOException errorException) throws IOException {
        s.i(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, errorException)) {
            this.connection.k2(this.id, rstStatusCode);
        }
    }

    public final void f(a errorCode) {
        s.i(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.connection.l2(this.id, errorCode);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final e getConnection() {
        return this.connection;
    }

    public final synchronized a h() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IOException getErrorException() {
        return this.errorException;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final d getReadTimeout() {
        return this.readTimeout;
    }

    public final m0 n() {
        synchronized (this) {
            try {
                if (!this.hasResponseHeaders && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.sink;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final b getSink() {
        return this.sink;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final c getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final d getWriteTimeout() {
        return this.writeTimeout;
    }

    public final boolean t() {
        return this.connection.getClient() == ((this.id & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.errorCode != null) {
                return false;
            }
            if (this.source.getFinished() || this.source.getClosed()) {
                if (this.sink.getFinished() || this.sink.getClosed()) {
                    if (this.hasResponseHeaders) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final o0 v() {
        return this.readTimeout;
    }

    public final void w(jf0.g source, int length) throws IOException {
        s.i(source, "source");
        if (!we0.d.f84115h || !Thread.holdsLock(this)) {
            this.source.g(source, length);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(u headers, boolean inFinished) {
        boolean zU;
        s.i(headers, "headers");
        if (we0.d.f84115h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.hasResponseHeaders && inFinished) {
                    this.source.s(headers);
                } else {
                    this.hasResponseHeaders = true;
                    this.headersQueue.add(headers);
                }
                if (inFinished) {
                    this.source.k(true);
                }
                zU = u();
                s.g(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zU) {
            return;
        }
        this.connection.Z1(this.id);
    }

    public final synchronized void y(a errorCode) {
        s.i(errorCode, "errorCode");
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            s.g(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j11) {
        this.readBytesAcknowledged = j11;
    }
}
