package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: classes3.dex */
final class v0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f7241b = new StringBuilder(128);

    v0(String str) {
        this.f7240a = str;
    }

    private void e() {
        if (this.f7241b.length() > 0) {
            Log.d(this.f7240a, this.f7241b.toString());
            StringBuilder sb2 = this.f7241b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        e();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            char c11 = cArr[i11 + i13];
            if (c11 == '\n') {
                e();
            } else {
                this.f7241b.append(c11);
            }
        }
    }
}
