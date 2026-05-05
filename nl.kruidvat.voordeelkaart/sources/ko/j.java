package ko;

import java.io.IOException;
import java.io.Writer;
import qo.p;

/* JADX INFO: compiled from: SegmentedStringWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f45024a;

    public j(qo.a aVar) {
        this.f45024a = new p(aVar);
    }

    public String e() throws IOException {
        String strK = this.f45024a.k();
        this.f45024a.t();
        return strK;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.f45024a.d(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i11, int i12) throws IOException {
        this.f45024a.d(cArr, i11, i12);
    }

    @Override // java.io.Writer
    public void write(int i11) throws IOException {
        this.f45024a.b((char) i11);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c11) throws IOException {
        write(c11);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.f45024a.c(str, 0, str.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        String string = charSequence.toString();
        this.f45024a.c(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i11, int i12) throws IOException {
        this.f45024a.c(str, i11, i12);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i11, int i12) throws IOException {
        String string = charSequence.subSequence(i11, i12).toString();
        this.f45024a.c(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }
}
