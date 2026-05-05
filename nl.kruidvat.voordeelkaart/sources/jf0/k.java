package jf0;

import com.adyen.threeds2.R;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import jf0.f0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 22\u00060\u0001j\u0002`\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000bH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0005H&¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u000bH&¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u000bH&¢\u0006\u0004\b#\u0010 J\u0015\u0010$\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\"J!\u0010&\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u000bH&¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b(\u0010'J\u0015\u0010)\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H&¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u000bH&¢\u0006\u0004\b/\u0010'J\u0015\u00100\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b0\u0010*J\u000f\u00101\u001a\u00020%H\u0016¢\u0006\u0004\b1\u0010\u0004¨\u00063"}, d2 = {"Ljf0/k;", "Ljava/io/Closeable;", "Lokio/Closeable;", "<init>", "()V", "Ljf0/f0;", "path", "Ljf0/j;", "a0", "(Ljf0/f0;)Ljf0/j;", "b0", "", "I", "(Ljf0/f0;)Z", "dir", "", m20.a.f49005b, "(Ljf0/f0;)Ljava/util/List;", "file", "Ljf0/i;", "d0", "(Ljf0/f0;)Ljf0/i;", "mustCreate", "mustExist", "i0", "(Ljf0/f0;ZZ)Ljf0/i;", "h0", "Ljf0/n0;", "p0", "(Ljf0/f0;)Ljf0/n0;", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "n0", "(Ljf0/f0;)Ljf0/m0;", "f", "e", "Ll30/j0;", "u", "(Ljf0/f0;Z)V", "s", "k", "(Ljf0/f0;)V", "source", "target", "g", "(Ljf0/f0;Ljf0/f0;)V", "E", "A", "close", "a", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f42064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f42065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f42066d;

    static {
        k tVar;
        try {
            Class.forName("java.nio.file.Files");
            tVar = new y();
        } catch (ClassNotFoundException unused) {
            tVar = new t();
        }
        f42064b = tVar;
        f0.Companion companion = f0.INSTANCE;
        String property = System.getProperty("java.io.tmpdir");
        kotlin.jvm.internal.s.h(property, "getProperty(...)");
        f42065c = f0.Companion.e(companion, property, false, 1, null);
        ClassLoader classLoader = kf0.l.class.getClassLoader();
        kotlin.jvm.internal.s.h(classLoader, "getClassLoader(...)");
        f42066d = new kf0.l(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ void z(k kVar, f0 f0Var, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        kVar.u(f0Var, z11);
    }

    public final void A(f0 path) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        E(path, false);
    }

    public abstract void E(f0 path, boolean mustExist) throws IOException;

    public final boolean I(f0 path) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        return kf0.d.b(this, path);
    }

    public abstract List<f0> S(f0 dir) throws IOException;

    public final j a0(f0 path) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        return kf0.d.c(this, path);
    }

    public abstract j b0(f0 path) throws IOException;

    public abstract i d0(f0 file) throws IOException;

    public final m0 e(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return f(file, false);
    }

    public abstract m0 f(f0 file, boolean mustExist) throws IOException;

    public abstract void g(f0 source, f0 target) throws IOException;

    public final i h0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return i0(file, false, false);
    }

    public abstract i i0(f0 file, boolean mustCreate, boolean mustExist) throws IOException;

    public final void k(f0 dir) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        s(dir, false);
    }

    public final m0 n0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return o0(file, false);
    }

    public abstract m0 o0(f0 file, boolean mustCreate) throws IOException;

    public abstract n0 p0(f0 file) throws IOException;

    public final void s(f0 dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        kf0.d.a(this, dir, mustCreate);
    }

    public abstract void u(f0 dir, boolean mustCreate) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
