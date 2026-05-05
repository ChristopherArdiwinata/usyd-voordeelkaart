package jf0;

import com.adyen.threeds2.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import jf0.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ZipFileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 72\u00020\u0001:\u00018B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010'J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020)2\u0006\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00103R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00104R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Ljf0/q0;", "Ljf0/k;", "Ljf0/f0;", "zipPath", "fileSystem", "", "Lkf0/n;", "entries", "", "comment", "<init>", "(Ljf0/f0;Ljf0/k;Ljava/util/Map;Ljava/lang/String;)V", "path", "r0", "(Ljf0/f0;)Ljf0/f0;", "dir", "", "throwOnFailure", "", "v0", "(Ljf0/f0;Z)Ljava/util/List;", "Ljf0/j;", "b0", "(Ljf0/f0;)Ljf0/j;", "file", "Ljf0/i;", "d0", "(Ljf0/f0;)Ljf0/i;", "mustCreate", "mustExist", "i0", "(Ljf0/f0;ZZ)Ljf0/i;", m20.a.f49005b, "(Ljf0/f0;)Ljava/util/List;", "Ljf0/n0;", "p0", "(Ljf0/f0;)Ljf0/n0;", "Ljf0/m0;", "o0", "(Ljf0/f0;Z)Ljf0/m0;", "f", "Ll30/j0;", "u", "(Ljf0/f0;Z)V", "source", "target", "g", "(Ljf0/f0;Ljf0/f0;)V", "E", "e", "Ljf0/f0;", "Ljf0/k;", "Ljava/util/Map;", "h", "Ljava/lang/String;", "i", "a", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f42092i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f0 f42093j = f0.Companion.e(f0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f0 zipPath;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final k fileSystem;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Map<f0, kf0.n> entries;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String comment;

    /* JADX INFO: compiled from: ZipFileSystem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljf0/q0$a;", "", "<init>", "()V", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public q0(f0 zipPath, k fileSystem, Map<f0, kf0.n> entries, String str) {
        kotlin.jvm.internal.s.i(zipPath, "zipPath");
        kotlin.jvm.internal.s.i(fileSystem, "fileSystem");
        kotlin.jvm.internal.s.i(entries, "entries");
        this.zipPath = zipPath;
        this.fileSystem = fileSystem;
        this.entries = entries;
        this.comment = str;
    }

    private final f0 r0(f0 path) {
        return f42093j.n(path, true);
    }

    private final List<f0> v0(f0 dir, boolean throwOnFailure) throws IOException {
        kf0.n nVar = this.entries.get(r0(dir));
        if (nVar != null) {
            return kotlin.collections.u.k1(nVar.c());
        }
        if (!throwOnFailure) {
            return null;
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // jf0.k
    public void E(f0 path, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // jf0.k
    public List<f0> S(f0 dir) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        List<f0> listV0 = v0(dir, true);
        kotlin.jvm.internal.s.f(listV0);
        return listV0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f A[Catch: all -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x004e, blocks: (B:8:0x0027, B:34:0x005f, B:22:0x004a, B:9:0x0033, B:19:0x0045), top: B:60:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    @Override // jf0.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jf0.j b0(jf0.f0 r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.s.i(r14, r0)
            jf0.f0 r14 = r13.r0(r14)
            java.util.Map<jf0.f0, kf0.n> r0 = r13.entries
            java.lang.Object r14 = r0.get(r14)
            kf0.n r14 = (kf0.n) r14
            r1 = 0
            if (r14 != 0) goto L15
            return r1
        L15:
            long r2 = r14.getOffset()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L70
            jf0.k r0 = r13.fileSystem
            jf0.f0 r2 = r13.zipPath
            jf0.i r2 = r0.d0(r2)
            long r3 = r14.getOffset()     // Catch: java.lang.Throwable -> L4e
            jf0.n0 r0 = r2.h0(r3)     // Catch: java.lang.Throwable -> L4e
            jf0.g r3 = jf0.z.c(r0)     // Catch: java.lang.Throwable -> L4e
            kf0.n r14 = kf0.s.q(r3, r14)     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L3f
            r3.close()     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r0 = move-exception
            goto L53
        L3f:
            r0 = r1
            goto L53
        L41:
            r0 = move-exception
            r14 = r0
            if (r3 == 0) goto L51
            r3.close()     // Catch: java.lang.Throwable -> L49
            goto L51
        L49:
            r0 = move-exception
            l30.g.a(r14, r0)     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r0 = move-exception
            r14 = r0
            goto L60
        L51:
            r0 = r14
            r14 = r1
        L53:
            if (r0 != 0) goto L5f
            if (r2 == 0) goto L5d
            r2.close()     // Catch: java.lang.Throwable -> L5b
            goto L5d
        L5b:
            r0 = move-exception
            goto L6c
        L5d:
            r0 = r1
            goto L6c
        L5f:
            throw r0     // Catch: java.lang.Throwable -> L4e
        L60:
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.lang.Throwable -> L66
            goto L6a
        L66:
            r0 = move-exception
            l30.g.a(r14, r0)
        L6a:
            r0 = r14
            r14 = r1
        L6c:
            if (r0 != 0) goto L6f
            goto L70
        L6f:
            throw r0
        L70:
            jf0.j r2 = new jf0.j
            boolean r0 = r14.getIsDirectory()
            r3 = r0 ^ 1
            boolean r4 = r14.getIsDirectory()
            boolean r0 = r14.getIsDirectory()
            if (r0 == 0) goto L84
        L82:
            r6 = r1
            goto L8d
        L84:
            long r0 = r14.getSize()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L82
        L8d:
            java.lang.Long r7 = r14.f()
            java.lang.Long r8 = r14.h()
            java.lang.Long r9 = r14.g()
            r11 = 128(0x80, float:1.8E-43)
            r12 = 0
            r5 = 0
            r10 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jf0.q0.b0(jf0.f0):jf0.j");
    }

    @Override // jf0.k
    public i d0(f0 file) {
        kotlin.jvm.internal.s.i(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // jf0.k
    public m0 f(f0 file, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // jf0.k
    public void g(f0 source, f0 target) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // jf0.k
    public i i0(f0 file, boolean mustCreate, boolean mustExist) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // jf0.k
    public m0 o0(f0 file, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // jf0.k
    public n0 p0(f0 file) throws IOException {
        kotlin.jvm.internal.s.i(file, "file");
        kf0.n nVar = this.entries.get(r0(file));
        if (nVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        i iVarD0 = this.fileSystem.d0(this.zipPath);
        g th2 = null;
        try {
            g gVarC = z.c(iVarD0.h0(nVar.getOffset()));
            if (iVarD0 != null) {
                try {
                    iVarD0.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th = th2;
            th2 = gVarC;
        } catch (Throwable th4) {
            th = th4;
            if (iVarD0 != null) {
                try {
                    iVarD0.close();
                } catch (Throwable th5) {
                    l30.g.a(th, th5);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        kf0.s.u(th2);
        return nVar.getCompressionMethod() == 0 ? new kf0.i(th2, nVar.getSize(), true) : new kf0.i(new q(new kf0.i(th2, nVar.getCompressedSize(), true), new Inflater(true)), nVar.getSize(), false);
    }

    @Override // jf0.k
    public void u(f0 dir, boolean mustCreate) throws IOException {
        kotlin.jvm.internal.s.i(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }
}
