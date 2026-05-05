package p10;

import com.squareup.moshi.JsonDataException;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n implements Closeable, Flushable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f59293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f59294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f59295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f59296h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f59289a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f59290b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f59291c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f59292d = new int[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f59297i = -1;

    n() {
    }

    public static n A(jf0.f fVar) {
        return new l(fVar);
    }

    final int E() {
        int i11 = this.f59289a;
        if (i11 != 0) {
            return this.f59290b[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void I() throws IOException {
        int iE = E();
        if (iE != 5 && iE != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f59296h = true;
    }

    final void S(int i11) {
        int[] iArr = this.f59290b;
        int i12 = this.f59289a;
        this.f59289a = i12 + 1;
        iArr[i12] = i11;
    }

    final void a0(int i11) {
        this.f59290b[this.f59289a - 1] = i11;
    }

    public abstract n b0(double d11) throws IOException;

    public abstract n d0(long j11) throws IOException;

    public abstract n e() throws IOException;

    public abstract n f() throws IOException;

    final boolean g() {
        int i11 = this.f59289a;
        int[] iArr = this.f59290b;
        if (i11 != iArr.length) {
            return false;
        }
        if (i11 == 256) {
            throw new JsonDataException("Nesting too deep at " + getPath() + ": circular reference?");
        }
        this.f59290b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.f59291c;
        this.f59291c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.f59292d;
        this.f59292d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (!(this instanceof m)) {
            return true;
        }
        m mVar = (m) this;
        Object[] objArr = mVar.f59288j;
        mVar.f59288j = Arrays.copyOf(objArr, objArr.length * 2);
        return true;
    }

    public final String getPath() {
        return j.a(this.f59289a, this.f59290b, this.f59291c, this.f59292d);
    }

    public abstract n h0(Number number) throws IOException;

    public abstract n i0(String str) throws IOException;

    public abstract n k() throws IOException;

    public abstract n n0(boolean z11) throws IOException;

    public abstract n s() throws IOException;

    public abstract n u(String str) throws IOException;

    public abstract n z() throws IOException;
}
