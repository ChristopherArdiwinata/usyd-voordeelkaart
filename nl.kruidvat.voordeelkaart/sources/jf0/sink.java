package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;

/* JADX INFO: renamed from: jf0.e0, reason: from toString */
/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ljf0/e0;", "Ljf0/m0;", "Ljava/io/OutputStream;", "out", "Ljf0/o0;", "timeout", "<init>", "(Ljava/io/OutputStream;Ljf0/o0;)V", "Ljf0/e;", "source", "", "byteCount", "Ll30/j0;", "c0", "(Ljf0/e;J)V", "flush", "()V", "close", "o", "()Ljf0/o0;", "", "toString", "()Ljava/lang/String;", "a", "Ljava/io/OutputStream;", "b", "Ljf0/o0;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class sink implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final OutputStream out;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 timeout;

    public sink(OutputStream out, o0 timeout) {
        kotlin.jvm.internal.s.i(out, "out");
        kotlin.jvm.internal.s.i(timeout, "timeout");
        this.out = out;
        this.timeout = timeout;
    }

    @Override // jf0.m0
    public void c0(e source, long byteCount) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            this.timeout.f();
            j0 j0Var = source.head;
            kotlin.jvm.internal.s.f(j0Var);
            int iMin = (int) Math.min(byteCount, j0Var.limit - j0Var.pos);
            this.out.write(j0Var.data, j0Var.pos, iMin);
            j0Var.pos += iMin;
            long j11 = iMin;
            byteCount -= j11;
            source.R1(source.getSize() - j11);
            if (j0Var.pos == j0Var.limit) {
                source.head = j0Var.b();
                k0.b(j0Var);
            }
        }
    }

    @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
    }

    @Override // jf0.m0, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // jf0.m0
    /* JADX INFO: renamed from: o, reason: from getter */
    public o0 getTimeout() {
        return this.timeout;
    }

    public String toString() {
        return "sink(" + this.out + ')';
    }
}
