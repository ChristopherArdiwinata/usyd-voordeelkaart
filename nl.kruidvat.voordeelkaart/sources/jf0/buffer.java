package jf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: renamed from: jf0.i0, reason: from toString */
/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\n\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020,2\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010.J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000207H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020\u001eH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001eH\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010?J\u0017\u0010A\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bA\u0010\u0013J\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bC\u0010DJ'\u0010G\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0019H\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00192\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00192\u0006\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u0019H\u0016¢\u0006\u0004\bQ\u0010KJ\u001f\u0010R\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010MJ\u001f\u0010T\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0019H\u0016¢\u0006\u0004\bT\u0010UJ/\u0010W\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u001eH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0001H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u000eH\u0016¢\u0006\u0004\b^\u0010\u0010J\u000f\u0010_\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020,H\u0016¢\u0006\u0004\bd\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010h\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010gR\u0016\u0010k\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010n\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bm\u0010`\u001a\u0004\bl\u0010\b¨\u0006o"}, d2 = {"Ljf0/i0;", "Ljf0/g;", "Ljf0/n0;", "source", "<init>", "(Ljf0/n0;)V", "Ljf0/e;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Ljf0/e;", "sink", "", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "", "a1", "()Z", "Ll30/j0;", "K0", "(J)V", "request", "(J)Z", "", "readByte", "()B", "Ljf0/h;", "Q0", "(J)Ljf0/h;", "Ljf0/d0;", "options", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljf0/d0;)I", "", "Y0", "()[B", "w0", "(J)[B", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "Ljf0/m0;", "w1", "(Ljf0/m0;)J", "", "N0", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "o1", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "s0", "()Ljava/lang/String;", "limit", "U", "", "readShort", "()S", "B0", "readInt", "()I", "x1", "E0", "()J", "N1", "skip", "b", "e", "(B)J", "fromIndex", "toIndex", "f", "(BJJ)J", "bytes", "W", "(Ljf0/h;)J", "g", "(Ljf0/h;J)J", "F1", "(Ljf0/h;JJ)J", "targetBytes", "u0", "k", "offset", "G", "(JLjf0/h;)Z", "bytesOffset", "s", "(JLjf0/h;II)Z", "peek", "()Ljf0/g;", "Ljava/io/InputStream;", "Q1", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "Ljf0/o0;", "o", "()Ljf0/o0;", "toString", "a", "Ljf0/n0;", "Ljf0/e;", "bufferField", "c", "Z", "closed", "j", "getBuffer$annotations", "buffer", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class buffer implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final n0 source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final e bufferField;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public boolean closed;

    public buffer(n0 source) {
        kotlin.jvm.internal.s.i(source, "source");
        this.source = source;
        this.bufferField = new e();
    }

    @Override // jf0.g
    public short B0() {
        K0(2L);
        return this.bufferField.B0();
    }

    @Override // jf0.g
    public long E0() {
        K0(8L);
        return this.bufferField.E0();
    }

    @Override // jf0.g
    public long F1(h bytes, long fromIndex, long toIndex) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return kf0.f.b(this, bytes, 0, 0, fromIndex, toIndex, 6, null);
    }

    @Override // jf0.g
    public boolean G(long offset, h bytes) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return s(offset, bytes, 0, bytes.F());
    }

    @Override // jf0.g
    /* JADX INFO: renamed from: H, reason: from getter */
    public e getBufferField() {
        return this.bufferField;
    }

    @Override // jf0.n0
    public long H1(e sink, long byteCount) {
        kotlin.jvm.internal.s.i(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.bufferField.getSize() == 0) {
            if (byteCount == 0) {
                return 0L;
            }
            if (this.source.H1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
        }
        return this.bufferField.H1(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // jf0.g
    public void K0(long byteCount) {
        if (!request(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // jf0.g
    public int L(d0 options) throws EOFException {
        kotlin.jvm.internal.s.i(options, "options");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            int iH = kf0.a.h(this.bufferField, options, true);
            if (iH != -2) {
                if (iH == -1) {
                    return -1;
                }
                this.bufferField.skip(options.getByteStrings()[iH].F());
                return iH;
            }
        } while (this.source.H1(this.bufferField, 8192L) != -1);
        return -1;
    }

    @Override // jf0.g
    public String N0(long byteCount) {
        K0(byteCount);
        return this.bufferField.N0(byteCount);
    }

    @Override // jf0.g
    public long N1() {
        byte bE;
        K0(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (!request(i12)) {
                break;
            }
            bE = this.bufferField.E(i11);
            if ((bE < 48 || bE > 57) && ((bE < 97 || bE > 102) && (bE < 65 || bE > 70))) {
                break;
            }
            i11 = i12;
        }
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bE, x60.a.a(16));
            kotlin.jvm.internal.s.h(string, "toString(...)");
            sb2.append(string);
            throw new NumberFormatException(sb2.toString());
        }
        return this.bufferField.N1();
    }

    @Override // jf0.g
    public h Q0(long byteCount) {
        K0(byteCount);
        return this.bufferField.Q0(byteCount);
    }

    @Override // jf0.g
    public InputStream Q1() {
        return new a();
    }

    @Override // jf0.g
    public String U(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j11 = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jF = f((byte) 10, 0L, j11);
        if (jF != -1) {
            return kf0.a.g(this.bufferField, jF);
        }
        if (j11 < Long.MAX_VALUE && request(j11) && this.bufferField.E(j11 - 1) == 13 && request(j11 + 1) && this.bufferField.E(j11) == 10) {
            return kf0.a.g(this.bufferField, j11);
        }
        e eVar = new e();
        e eVar2 = this.bufferField;
        eVar2.z(eVar, 0L, Math.min(32, eVar2.getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.getSize(), limit) + " content=" + eVar.v0().n() + (char) 8230);
    }

    @Override // jf0.g
    public long W(h bytes) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return g(bytes, 0L);
    }

    @Override // jf0.g
    public byte[] Y0() throws IOException {
        this.bufferField.Q(this.source);
        return this.bufferField.Y0();
    }

    @Override // jf0.g
    public boolean a1() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.a1() && this.source.H1(this.bufferField, 8192L) == -1;
    }

    @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.e();
    }

    public long e(byte b11) {
        return f(b11, 0L, Long.MAX_VALUE);
    }

    public long f(byte b11, long fromIndex, long toIndex) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        long jMax = fromIndex;
        while (jMax < toIndex) {
            byte b12 = b11;
            long j11 = toIndex;
            long jS = this.bufferField.S(b12, jMax, j11);
            if (jS != -1) {
                return jS;
            }
            long size = this.bufferField.getSize();
            if (size >= j11 || this.source.H1(this.bufferField, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b11 = b12;
            toIndex = j11;
        }
        return -1L;
    }

    public long g(h bytes, long fromIndex) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return F1(bytes, fromIndex, Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // jf0.g, jf0.f
    /* JADX INFO: renamed from: j */
    public e getBufferField() {
        return this.bufferField;
    }

    public long k(h targetBytes, long fromIndex) {
        kotlin.jvm.internal.s.i(targetBytes, "targetBytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jI0 = this.bufferField.i0(targetBytes, fromIndex);
            if (jI0 != -1) {
                return jI0;
            }
            long size = this.bufferField.getSize();
            if (this.source.H1(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // jf0.n0
    /* JADX INFO: renamed from: o */
    public o0 getTimeout() {
        return this.source.getTimeout();
    }

    @Override // jf0.g
    public String o1(Charset charset) throws IOException {
        kotlin.jvm.internal.s.i(charset, "charset");
        this.bufferField.Q(this.source);
        return this.bufferField.o1(charset);
    }

    @Override // jf0.g
    public g peek() {
        return z.c(new g0(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.s.i(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.H1(this.bufferField, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }

    @Override // jf0.g
    public byte readByte() {
        K0(1L);
        return this.bufferField.readByte();
    }

    @Override // jf0.g
    public int readInt() {
        K0(4L);
        return this.bufferField.readInt();
    }

    @Override // jf0.g
    public short readShort() {
        K0(2L);
        return this.bufferField.readShort();
    }

    @Override // jf0.g
    public boolean request(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.H1(this.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean s(long offset, h bytes, int bytesOffset, int byteCount) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return byteCount >= 0 && offset >= 0 && bytesOffset >= 0 && bytesOffset + byteCount <= bytes.F() && (byteCount == 0 || kf0.f.a(this, bytes, bytesOffset, byteCount, offset, offset + 1) != -1);
    }

    @Override // jf0.g
    public String s0() {
        return U(Long.MAX_VALUE);
    }

    @Override // jf0.g
    public void skip(long byteCount) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.H1(this.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.source + ')';
    }

    @Override // jf0.g
    public long u0(h targetBytes) {
        kotlin.jvm.internal.s.i(targetBytes, "targetBytes");
        return k(targetBytes, 0L);
    }

    @Override // jf0.g
    public byte[] w0(long byteCount) {
        K0(byteCount);
        return this.bufferField.w0(byteCount);
    }

    @Override // jf0.g
    public long w1(m0 sink) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        long j11 = 0;
        while (this.source.H1(this.bufferField, 8192L) != -1) {
            long jS = this.bufferField.s();
            if (jS > 0) {
                j11 += jS;
                sink.c0(this.bufferField, jS);
            }
        }
        if (this.bufferField.getSize() <= 0) {
            return j11;
        }
        long size = j11 + this.bufferField.getSize();
        e eVar = this.bufferField;
        sink.c0(eVar, eVar.getSize());
        return size;
    }

    @Override // jf0.g
    public int x1() {
        K0(4L);
        return this.bufferField.x1();
    }

    /* JADX INFO: renamed from: jf0.i0$a */
    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"jf0/i0$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", "offset", "byteCount", "([BII)I", "available", "Ll30/j0;", "close", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/io/OutputStream;", "out", "", "transferTo", "(Ljava/io/OutputStream;)J", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.H1(bufferVar2.bufferField, 8192L) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream out) throws IOException {
            kotlin.jvm.internal.s.i(out, "out");
            if (buffer.this.closed) {
                throw new IOException("closed");
            }
            long size = 0;
            while (true) {
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.H1(bufferVar.bufferField, 8192L) == -1) {
                        return size;
                    }
                }
                size += buffer.this.bufferField.getSize();
                e.g2(buffer.this.bufferField, out, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            kotlin.jvm.internal.s.i(data, "data");
            if (!buffer.this.closed) {
                b.b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.H1(bufferVar.bufferField, 8192L) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.read(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }
}
