package kf0;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import jf0.f0;
import jf0.m0;
import jf0.n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.z;

/* JADX INFO: compiled from: ResourceFileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 <2\u00020\u0001:\u0001=B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010+J\u001f\u0010.\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020-2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020-2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00107R-\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lkf0/l;", "Ljf0/k;", "Ljava/lang/ClassLoader;", "classLoader", "", "indexEagerly", "systemFileSystem", "<init>", "(Ljava/lang/ClassLoader;ZLjf0/k;)V", "Ljf0/f0;", "path", "C0", "(Ljf0/f0;)Ljf0/f0;", "", "c1", "(Ljf0/f0;)Ljava/lang/String;", "", "Ll30/s;", "T0", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "W0", "(Ljava/net/URL;)Ll30/s;", "X0", "dir", m20.a.f49005b, "(Ljf0/f0;)Ljava/util/List;", "file", "Ljf0/i;", "d0", "(Ljf0/f0;)Ljf0/i;", "mustCreate", "mustExist", "i0", "(Ljf0/f0;ZZ)Ljf0/i;", "Ljf0/j;", "b0", "(Ljf0/f0;)Ljf0/j;", "Ljf0/n0;", "p0", "(Ljf0/f0;)Ljf0/n0;", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "f", "Ll30/j0;", "u", "(Ljf0/f0;Z)V", "source", "target", "g", "(Ljf0/f0;Ljf0/f0;)V", "E", "e", "Ljava/lang/ClassLoader;", "Ljf0/k;", "Ll30/m;", "D0", "()Ljava/util/List;", "roots", "h", "a", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l extends jf0.k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f44521h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f0 f44522i = f0.Companion.e(f0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ClassLoader classLoader;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final jf0.k systemFileSystem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m roots;

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkf0/l$a;", "", "<init>", "()V", "Ljf0/f0;", "path", "", "c", "(Ljf0/f0;)Z", "base", "d", "(Ljf0/f0;Ljf0/f0;)Ljf0/f0;", "ROOT", "Ljf0/f0;", "b", "()Ljf0/f0;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(f0 path) {
            return !x60.r.F(path.h(), ".class", true);
        }

        public final f0 b() {
            return l.f44522i;
        }

        public final f0 d(f0 f0Var, f0 base) {
            kotlin.jvm.internal.s.i(f0Var, "<this>");
            kotlin.jvm.internal.s.i(base, "base");
            return b().m(x60.r.O(x60.r.H0(f0Var.toString(), base.toString()), '\\', '/', false, 4, null));
        }

        private a() {
        }
    }

    public /* synthetic */ l(ClassLoader classLoader, boolean z11, jf0.k kVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z11, (i11 & 4) != 0 ? jf0.k.f42064b : kVar);
    }

    private final f0 C0(f0 path) {
        return f44522i.n(path, true);
    }

    private final List<l30.s<jf0.k, f0>> D0() {
        return (List) this.roots.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List P0(l lVar) {
        return lVar.T0(lVar.classLoader);
    }

    private final List<l30.s<jf0.k, f0>> T0(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        kotlin.jvm.internal.s.h(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        kotlin.jvm.internal.s.h(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            kotlin.jvm.internal.s.f(url);
            l30.s<jf0.k, f0> sVarW0 = W0(url);
            if (sVarW0 != null) {
                arrayList.add(sVarW0);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        kotlin.jvm.internal.s.h(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        kotlin.jvm.internal.s.h(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            kotlin.jvm.internal.s.f(url2);
            l30.s<jf0.k, f0> sVarX0 = X0(url2);
            if (sVarX0 != null) {
                arrayList2.add(sVarX0);
            }
        }
        return kotlin.collections.u.P0(arrayList, arrayList2);
    }

    private final l30.s<jf0.k, f0> W0(URL url) {
        if (kotlin.jvm.internal.s.e(url.getProtocol(), "file")) {
            return z.a(this.systemFileSystem, f0.Companion.d(f0.INSTANCE, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final l30.s<jf0.k, f0> X0(URL url) {
        int iU0;
        String string = url.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        if (!x60.r.V(string, "jar:file:", false, 2, null) || (iU0 = x60.r.u0(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        f0.Companion companion = f0.INSTANCE;
        String strSubstring = string.substring(4, iU0);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return z.a(s.i(f0.Companion.d(companion, new File(URI.create(strSubstring)), false, 1, null), this.systemFileSystem, new z30.l() { // from class: kf0.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l.b1((n) obj));
            }
        }), f44522i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b1(n entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        return f44521h.c(entry.getCanonicalPath());
    }

    private final String c1(f0 f0Var) {
        return C0(f0Var).l(f44522i).toString();
    }

    @Override // jf0.k
    public void E(f0 path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // jf0.k
    public List<f0> S(f0 dir) throws FileNotFoundException {
        kotlin.jvm.internal.s.i(dir, "dir");
        String strC1 = c1(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z11 = false;
        for (l30.s<jf0.k, f0> sVar : D0()) {
            jf0.k kVarA = sVar.a();
            f0 f0VarB = sVar.b();
            try {
                List<f0> listS = kVarA.S(f0VarB.m(strC1));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listS) {
                    if (f44521h.c((f0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f44521h.d((f0) it.next(), f0VarB));
                }
                kotlin.collections.u.D(linkedHashSet, arrayList2);
                z11 = true;
            } catch (IOException unused) {
            }
        }
        if (z11) {
            return kotlin.collections.u.k1(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // jf0.k
    public jf0.j b0(f0 path) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        if (!f44521h.c(path)) {
            return null;
        }
        String strC1 = c1(path);
        for (l30.s<jf0.k, f0> sVar : D0()) {
            jf0.j jVarB0 = sVar.a().b0(sVar.b().m(strC1));
            if (jVarB0 != null) {
                return jVarB0;
            }
        }
        return null;
    }

    @Override // jf0.k
    public jf0.i d0(f0 file) throws FileNotFoundException {
        kotlin.jvm.internal.s.i(file, "file");
        if (!f44521h.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strC1 = c1(file);
        for (l30.s<jf0.k, f0> sVar : D0()) {
            try {
                return sVar.a().d0(sVar.b().m(strC1));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // jf0.k
    public m0 f(f0 file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // jf0.k
    public void g(f0 source, f0 target) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // jf0.k
    public jf0.i i0(f0 file, boolean mustCreate, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // jf0.k
    public m0 o0(f0 file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // jf0.k
    public n0 p0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        if (!f44521h.c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        f0 f0Var = f44522i;
        URL resource = this.classLoader.getResource(f0.o(f0Var, file, false, 2, null).l(f0Var).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        kotlin.jvm.internal.s.h(inputStream, "getInputStream(...)");
        return jf0.z.j(inputStream);
    }

    @Override // jf0.k
    public void u(f0 dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    public l(ClassLoader classLoader, boolean z11, jf0.k systemFileSystem) {
        kotlin.jvm.internal.s.i(classLoader, "classLoader");
        kotlin.jvm.internal.s.i(systemFileSystem, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = systemFileSystem;
        this.roots = l30.n.b(new z30.a() { // from class: kf0.j
            @Override // z30.a
            public final Object invoke() {
                return l.P0(this.f44520a);
            }
        });
        if (z11) {
            D0().size();
        }
    }
}
