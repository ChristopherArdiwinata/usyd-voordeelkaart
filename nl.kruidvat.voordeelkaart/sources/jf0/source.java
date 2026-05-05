package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: jf0.r, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljf0/r;", "Ljf0/n0;", "Ljava/io/InputStream;", "input", "Ljf0/o0;", "timeout", "<init>", "(Ljava/io/InputStream;Ljf0/o0;)V", "Ljf0/e;", "sink", "", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ll30/j0;", "close", "()V", "o", "()Ljf0/o0;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/InputStream;", "b", "Ljf0/o0;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
class source implements n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InputStream input;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 timeout;

    public source(InputStream input, o0 timeout) {
        kotlin.jvm.internal.s.i(input, "input");
        kotlin.jvm.internal.s.i(timeout, "timeout");
        this.input = input;
        this.timeout = timeout;
    }

    @Override // jf0.n0
    public long H1(e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        try {
            this.timeout.f();
            j0 j0VarU1 = sink.U1(1);
            int i11 = this.input.read(j0VarU1.data, j0VarU1.limit, (int) Math.min(byteCount, 8192 - j0VarU1.limit));
            if (i11 != -1) {
                j0VarU1.limit += i11;
                long j11 = i11;
                sink.R1(sink.getSize() + j11);
                return j11;
            }
            if (j0VarU1.pos != j0VarU1.limit) {
                return -1L;
            }
            sink.head = j0VarU1.b();
            k0.b(j0VarU1);
            return -1L;
        } catch (AssertionError e11) {
            if (kf0.t.b(e11)) {
                throw new IOException(e11);
            }
            throw e11;
        }
    }

    @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.input.close();
    }

    @Override // jf0.n0
    /* JADX INFO: renamed from: o, reason: from getter */
    public o0 getTimeout() {
        return this.timeout;
    }

    public String toString() {
        return "source(" + this.input + ')';
    }
}
