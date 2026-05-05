package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ForwardingFileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b,\u0010'J\u000f\u0010-\u001a\u00020%H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100R\u0017\u0010\u0002\u001a\u00020\u00018G¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0002\u00103¨\u00064"}, d2 = {"Ljf0/l;", "Ljf0/k;", "delegate", "<init>", "(Ljf0/k;)V", "Ljf0/f0;", "path", "", "functionName", "parameterName", "r0", "(Ljf0/f0;Ljava/lang/String;Ljava/lang/String;)Ljf0/f0;", "v0", "(Ljf0/f0;Ljava/lang/String;)Ljf0/f0;", "Ljf0/j;", "b0", "(Ljf0/f0;)Ljf0/j;", "dir", "", m20.a.f49005b, "(Ljf0/f0;)Ljava/util/List;", "file", "Ljf0/i;", "d0", "(Ljf0/f0;)Ljf0/i;", "", "mustCreate", "mustExist", "i0", "(Ljf0/f0;ZZ)Ljf0/i;", "Ljf0/n0;", "p0", "(Ljf0/f0;)Ljf0/n0;", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "f", "Ll30/j0;", "u", "(Ljf0/f0;Z)V", "source", "target", "g", "(Ljf0/f0;Ljf0/f0;)V", "E", "close", "()V", "toString", "()Ljava/lang/String;", "e", "Ljf0/k;", "()Ljf0/k;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class l extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final k delegate;

    public l(k delegate) {
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // jf0.k
    public void E(f0 path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        this.delegate.E(r0(path, "delete", "path"), mustExist);
    }

    @Override // jf0.k
    public List<f0> S(f0 dir) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        List<f0> listS = this.delegate.S(r0(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(v0((f0) it.next(), "list"));
        }
        kotlin.collections.u.B(arrayList);
        return arrayList;
    }

    @Override // jf0.k
    public j b0(f0 path) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        j jVarB0 = this.delegate.b0(r0(path, "metadataOrNull", "path"));
        if (jVarB0 == null) {
            return null;
        }
        return jVarB0.getSymlinkTarget() == null ? jVarB0 : j.b(jVarB0, false, false, v0(jVarB0.getSymlinkTarget(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // jf0.k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // jf0.k
    public i d0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return this.delegate.d0(r0(file, "openReadOnly", "file"));
    }

    @Override // jf0.k
    public m0 f(f0 file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return this.delegate.f(r0(file, "appendingSink", "file"), mustExist);
    }

    @Override // jf0.k
    public void g(f0 source, f0 target) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(target, "target");
        this.delegate.g(r0(source, "atomicMove", "source"), r0(target, "atomicMove", "target"));
    }

    @Override // jf0.k
    public i i0(f0 file, boolean mustCreate, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return this.delegate.i0(r0(file, "openReadWrite", "file"), mustCreate, mustExist);
    }

    @Override // jf0.k
    public m0 o0(f0 file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return this.delegate.o0(r0(file, "sink", "file"), mustCreate);
    }

    @Override // jf0.k
    public n0 p0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        return this.delegate.p0(r0(file, "source", "file"));
    }

    public f0 r0(f0 path, String functionName, String parameterName) {
        kotlin.jvm.internal.s.i(path, "path");
        kotlin.jvm.internal.s.i(functionName, "functionName");
        kotlin.jvm.internal.s.i(parameterName, "parameterName");
        return path;
    }

    public String toString() {
        return kotlin.jvm.internal.o0.c(getClass()).u() + '(' + this.delegate + ')';
    }

    @Override // jf0.k
    public void u(f0 dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        this.delegate.u(r0(dir, "createDirectory", "dir"), mustCreate);
    }

    public f0 v0(f0 path, String functionName) {
        kotlin.jvm.internal.s.i(path, "path");
        kotlin.jvm.internal.s.i(functionName, "functionName");
        return path;
    }
}
