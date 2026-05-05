package df0;

import com.adyen.threeds2.R;
import df0.c;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0001AB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0014J%\u00100\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\f2\u0006\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u0010\u000eJ-\u0010;\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0010J+\u0010?\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010%R\u0014\u0010F\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0017\u0010O\u001a\u00020K8\u0006¢\u0006\f\n\u0004\b)\u0010L\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Ldf0/i;", "Ljava/io/Closeable;", "Ljf0/f;", "sink", "", "client", "<init>", "(Ljf0/f;Z)V", "", "streamId", "", "byteCount", "Ll30/j0;", "E", "(IJ)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()V", "Ldf0/l;", "peerSettings", "e", "(Ldf0/l;)V", "promisedStreamId", "", "Ldf0/b;", "requestHeaders", "u", "(IILjava/util/List;)V", "flush", "Ldf0/a;", "errorCode", "z", "(ILdf0/a;)V", "J0", "()I", "outFinished", "Ljf0/e;", "source", "Z", "(ZILjf0/e;I)V", "flags", "buffer", "f", "(IILjf0/e;I)V", "settings", "A", "ack", "payload1", "payload2", "m", "(ZII)V", "lastGoodStreamId", "", "debugData", "k", "(ILdf0/a;[B)V", "windowSizeIncrement", "l", "length", "type", "g", "(IIII)V", "close", "headerBlock", "s", "(ZILjava/util/List;)V", "a", "Ljf0/f;", "b", "c", "Ljf0/e;", "hpackBuffer", "d", "I", "maxFrameSize", "closed", "Ldf0/c$b;", "Ldf0/c$b;", "getHpackWriter", "()Ldf0/c$b;", "hpackWriter", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f24238h = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jf0.f sink;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final jf0.e hpackBuffer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int maxFrameSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c.b hpackWriter;

    public i(jf0.f sink, boolean z11) {
        s.i(sink, "sink");
        this.sink = sink;
        this.client = z11;
        jf0.e eVar = new jf0.e();
        this.hpackBuffer = eVar;
        this.maxFrameSize = 16384;
        this.hpackWriter = new c.b(0, false, eVar, 3, null);
    }

    private final void E(int streamId, long byteCount) throws IOException {
        while (byteCount > 0) {
            long jMin = Math.min(this.maxFrameSize, byteCount);
            byteCount -= jMin;
            g(streamId, (int) jMin, 9, byteCount == 0 ? 4 : 0);
            this.sink.c0(this.hpackBuffer, jMin);
        }
    }

    public final synchronized void A(l settings) throws IOException {
        try {
            s.i(settings, "settings");
            if (this.closed) {
                throw new IOException("closed");
            }
            int i11 = 0;
            g(0, settings.i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.f(i11)) {
                    this.sink.writeShort(i11 != 4 ? i11 != 7 ? i11 : 4 : 3);
                    this.sink.writeInt(settings.a(i11));
                }
                i11++;
            }
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public final int getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public final synchronized void P() throws IOException {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger = f24238h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(we0.d.t(">> CONNECTION " + d.CONNECTION_PREFACE.n(), new Object[0]));
                }
                this.sink.q0(d.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void Z(boolean outFinished, int streamId, jf0.e source, int byteCount) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        f(streamId, outFinished ? 1 : 0, source, byteCount);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void e(l peerSettings) throws IOException {
        try {
            s.i(peerSettings, "peerSettings");
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = peerSettings.e(this.maxFrameSize);
            if (peerSettings.b() != -1) {
                this.hpackWriter.e(peerSettings.b());
            }
            g(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void f(int streamId, int flags, jf0.e buffer, int byteCount) throws IOException {
        g(streamId, byteCount, 0, flags);
        if (byteCount > 0) {
            jf0.f fVar = this.sink;
            s.f(buffer);
            fVar.c0(buffer, byteCount);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final void g(int streamId, int length, int type, int flags) throws IOException {
        int i11;
        int i12;
        int i13;
        int i14;
        Logger logger = f24238h;
        if (logger.isLoggable(Level.FINE)) {
            i11 = streamId;
            i12 = length;
            i13 = type;
            i14 = flags;
            logger.fine(d.f24116a.c(false, i11, i12, i13, i14));
        } else {
            i11 = streamId;
            i12 = length;
            i13 = type;
            i14 = flags;
        }
        if (i12 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i12).toString());
        }
        if ((Integer.MIN_VALUE & i11) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i11).toString());
        }
        we0.d.Z(this.sink, i12);
        this.sink.writeByte(i13 & 255);
        this.sink.writeByte(i14 & 255);
        this.sink.writeInt(Integer.MAX_VALUE & i11);
    }

    public final synchronized void k(int lastGoodStreamId, a errorCode, byte[] debugData) throws IOException {
        try {
            s.i(errorCode, "errorCode");
            s.i(debugData, "debugData");
            if (this.closed) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            g(0, debugData.length + 8, 7, 0);
            this.sink.writeInt(lastGoodStreamId);
            this.sink.writeInt(errorCode.getHttpCode());
            if (!(debugData.length == 0)) {
                this.sink.write(debugData);
            }
            this.sink.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void l(int streamId, long windowSizeIncrement) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (windowSizeIncrement == 0 || windowSizeIncrement > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + windowSizeIncrement).toString());
        }
        g(streamId, 4, 8, 0);
        this.sink.writeInt((int) windowSizeIncrement);
        this.sink.flush();
    }

    public final synchronized void m(boolean ack, int payload1, int payload2) throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
        g(0, 8, 6, ack ? 1 : 0);
        this.sink.writeInt(payload1);
        this.sink.writeInt(payload2);
        this.sink.flush();
    }

    public final synchronized void s(boolean outFinished, int streamId, List<b> headerBlock) throws IOException {
        s.i(headerBlock, "headerBlock");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(headerBlock);
        long size = this.hpackBuffer.getSize();
        long jMin = Math.min(this.maxFrameSize, size);
        int i11 = size == jMin ? 4 : 0;
        if (outFinished) {
            i11 |= 1;
        }
        g(streamId, (int) jMin, 1, i11);
        this.sink.c0(this.hpackBuffer, jMin);
        if (size > jMin) {
            E(streamId, size - jMin);
        }
    }

    public final synchronized void u(int streamId, int promisedStreamId, List<b> requestHeaders) throws IOException {
        s.i(requestHeaders, "requestHeaders");
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.g(requestHeaders);
        long size = this.hpackBuffer.getSize();
        int iMin = (int) Math.min(((long) this.maxFrameSize) - 4, size);
        long j11 = iMin;
        g(streamId, iMin + 4, 5, size == j11 ? 4 : 0);
        this.sink.writeInt(promisedStreamId & Integer.MAX_VALUE);
        this.sink.c0(this.hpackBuffer, j11);
        if (size > j11) {
            E(streamId, size - j11);
        }
    }

    public final synchronized void z(int streamId, a errorCode) throws IOException {
        s.i(errorCode, "errorCode");
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        g(streamId, 4, 3, 0);
        this.sink.writeInt(errorCode.getHttpCode());
        this.sink.flush();
    }
}
