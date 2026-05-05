package jf0;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: JvmSystemFileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\"J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010%J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Ljf0/t;", "Ljf0/k;", "<init>", "()V", "Ljf0/f0;", "dir", "", "throwOnFailure", "", "r0", "(Ljf0/f0;Z)Ljava/util/List;", "Ll30/j0;", "A0", "(Ljf0/f0;)V", "v0", "path", "Ljf0/j;", "b0", "(Ljf0/f0;)Ljf0/j;", m20.a.f49005b, "(Ljf0/f0;)Ljava/util/List;", "file", "Ljf0/i;", "d0", "(Ljf0/f0;)Ljf0/i;", "mustCreate", "mustExist", "i0", "(Ljf0/f0;ZZ)Ljf0/i;", "Ljf0/n0;", "p0", "(Ljf0/f0;)Ljf0/n0;", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "f", "u", "(Ljf0/f0;Z)V", "source", "target", "g", "(Ljf0/f0;Ljf0/f0;)V", "E", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class t extends k {
    private final void A0(f0 f0Var) throws IOException {
        if (I(f0Var)) {
            return;
        }
        throw new IOException(f0Var + " doesn't exist.");
    }

    private final List<f0> r0(f0 dir, boolean throwOnFailure) throws IOException {
        File file = dir.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                kotlin.jvm.internal.s.f(str);
                arrayList.add(dir.m(str));
            }
            kotlin.collections.u.B(arrayList);
            return arrayList;
        }
        if (!throwOnFailure) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + dir);
        }
        throw new FileNotFoundException("no such file: " + dir);
    }

    private final void v0(f0 f0Var) throws IOException {
        if (I(f0Var)) {
            throw new IOException(f0Var + " already exists.");
        }
    }

    @Override // jf0.k
    public void E(f0 path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (mustExist) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // jf0.k
    public List<f0> S(f0 dir) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        List<f0> listR0 = r0(dir, true);
        kotlin.jvm.internal.s.f(listR0);
        return listR0;
    }

    @Override // jf0.k
    public j b0(f0 path) {
        kotlin.jvm.internal.s.i(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new j(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // jf0.k
    public i d0(f0 file) {
        kotlin.jvm.internal.s.i(file, "file");
        return new s(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // jf0.k
    public m0 f(f0 file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        if (mustExist) {
            A0(file);
        }
        return z.e(file.toFile(), true);
    }

    @Override // jf0.k
    public void g(f0 source, f0 target) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // jf0.k
    public i i0(f0 file, boolean mustCreate, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        if (mustCreate && mustExist) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (mustCreate) {
            v0(file);
        }
        if (mustExist) {
            A0(file);
        }
        return new s(true, new RandomAccessFile(file.toFile(), "rw"));
    }

    @Override // jf0.k
    public m0 o0(f0 file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        if (mustCreate) {
            v0(file);
        }
        return a0.d(file.toFile(), false, 1, null);
    }

    @Override // jf0.k
    public n0 p0(f0 file) {
        kotlin.jvm.internal.s.i(file, "file");
        return z.i(file.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // jf0.k
    public void u(f0 dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        j jVarB0 = b0(dir);
        if (jVarB0 == null || !jVarB0.getIsDirectory()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (mustCreate) {
            throw new IOException(dir + " already exists.");
        }
    }
}
