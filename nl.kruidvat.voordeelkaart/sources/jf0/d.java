package jf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import kotlin.Metadata;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Ljf0/d;", "Ljf0/m0;", "<init>", "()V", "Ljf0/e;", "source", "", "byteCount", "Ll30/j0;", "c0", "(Ljf0/e;J)V", "flush", "Ljf0/o0;", "o", "()Ljf0/o0;", "close", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d implements m0 {
    @Override // jf0.m0
    public void c0(e source, long byteCount) throws EOFException {
        kotlin.jvm.internal.s.i(source, "source");
        source.skip(byteCount);
    }

    @Override // jf0.m0
    /* JADX INFO: renamed from: o */
    public o0 getF41996a() {
        return o0.f42079e;
    }

    @Override // jf0.m0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // jf0.m0, java.io.Flushable
    public void flush() {
    }
}
