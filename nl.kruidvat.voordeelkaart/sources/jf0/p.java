package jf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0007R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0002\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u00060%j\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100¨\u00062"}, d2 = {"Ljf0/p;", "Ljf0/n0;", "source", "<init>", "(Ljf0/n0;)V", "Ll30/j0;", "f", "()V", "g", "Ljf0/e;", "buffer", "", "offset", "byteCount", "k", "(Ljf0/e;JJ)V", "", "name", "", "expected", "actual", "e", "(Ljava/lang/String;II)V", "sink", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ljf0/o0;", "o", "()Ljf0/o0;", "close", "", "a", "B", "section", "Ljf0/i0;", "b", "Ljf0/i0;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "c", "Ljava/util/zip/Inflater;", "inflater", "Ljf0/q;", "d", "Ljf0/q;", "inflaterSource", "Ljava/util/zip/CRC32;", "Lokio/internal/CRC32;", "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private byte section;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final buffer source;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Inflater inflater;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q inflaterSource;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CRC32 crc;

    public p(n0 source) {
        kotlin.jvm.internal.s.i(source, "source");
        buffer i0Var = new buffer(source);
        this.source = i0Var;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new q((g) i0Var, inflater);
        this.crc = new CRC32();
    }

    private final void e(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        throw new IOException(name + ": actual 0x" + x60.r.z0(b.j(actual), 8, '0') + " != expected 0x" + x60.r.z0(b.j(expected), 8, '0'));
    }

    private final void f() throws IOException {
        this.source.K0(10L);
        byte bE = this.source.bufferField.E(3L);
        boolean z11 = ((bE >> 1) & 1) == 1;
        if (z11) {
            k(this.source.bufferField, 0L, 10L);
        }
        e("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((bE >> 2) & 1) == 1) {
            this.source.K0(2L);
            if (z11) {
                k(this.source.bufferField, 0L, 2L);
            }
            long jB0 = this.source.bufferField.B0() & 65535;
            this.source.K0(jB0);
            if (z11) {
                k(this.source.bufferField, 0L, jB0);
            }
            this.source.skip(jB0);
        }
        if (((bE >> 3) & 1) == 1) {
            long jE = this.source.e((byte) 0);
            if (jE == -1) {
                throw new EOFException();
            }
            if (z11) {
                k(this.source.bufferField, 0L, jE + 1);
            }
            this.source.skip(jE + 1);
        }
        if (((bE >> 4) & 1) == 1) {
            long jE2 = this.source.e((byte) 0);
            if (jE2 == -1) {
                throw new EOFException();
            }
            if (z11) {
                k(this.source.bufferField, 0L, jE2 + 1);
            }
            this.source.skip(jE2 + 1);
        }
        if (z11) {
            e("FHCRC", this.source.B0(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    private final void g() throws IOException {
        e("CRC", this.source.x1(), (int) this.crc.getValue());
        e("ISIZE", this.source.x1(), (int) this.inflater.getBytesWritten());
    }

    private final void k(e buffer, long offset, long byteCount) {
        j0 j0Var = buffer.head;
        kotlin.jvm.internal.s.f(j0Var);
        while (true) {
            int i11 = j0Var.limit;
            int i12 = j0Var.pos;
            if (offset < i11 - i12) {
                break;
            }
            offset -= (long) (i11 - i12);
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
        }
        while (byteCount > 0) {
            int i13 = (int) (((long) j0Var.pos) + offset);
            int iMin = (int) Math.min(j0Var.limit - i13, byteCount);
            this.crc.update(j0Var.data, i13, iMin);
            byteCount -= (long) iMin;
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            offset = 0;
        }
    }

    @Override // jf0.n0
    public long H1(e sink, long byteCount) throws IOException {
        p pVar;
        kotlin.jvm.internal.s.i(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            f();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long jH1 = this.inflaterSource.H1(sink, byteCount);
            if (jH1 != -1) {
                k(sink, size, jH1);
                return jH1;
            }
            pVar = this;
            pVar.section = (byte) 2;
        } else {
            pVar = this;
        }
        if (pVar.section == 2) {
            g();
            pVar.section = (byte) 3;
            if (!pVar.source.a1()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    @Override // jf0.n0
    /* JADX INFO: renamed from: o */
    public o0 getTimeout() {
        return this.source.getTimeout();
    }
}
