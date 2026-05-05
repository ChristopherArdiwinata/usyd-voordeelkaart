package jf0;

import com.adyen.threeds2.R;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\n\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010%R\u0013\u0010'\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b&\u0010\u0012R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00101\u001a\u0004\u0018\u00010.8G¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b2\u0010%R\u0011\u00105\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b4\u0010\"R\u0013\u00107\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b6\u0010\u0012¨\u00068"}, d2 = {"Ljf0/f0;", "", "Ljf0/h;", "bytes", "<init>", "(Ljf0/h;)V", "", "child", "m", "(Ljava/lang/String;)Ljf0/f0;", "", "normalize", "n", "(Ljf0/f0;Z)Ljf0/f0;", "other", "l", "(Ljf0/f0;)Ljf0/f0;", "j", "()Ljf0/f0;", "Ljava/io/File;", "toFile", "()Ljava/io/File;", "Ljava/nio/file/Path;", "p", "()Ljava/nio/file/Path;", "", "a", "(Ljf0/f0;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljf0/h;", "b", "()Ljf0/h;", "c", "root", "", "d", "()Ljava/util/List;", "segmentsBytes", "isAbsolute", "()Z", "", "q", "()Ljava/lang/Character;", "volumeLetter", "i", "nameBytes", "h", "name", "k", "parent", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 implements Comparable<f0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f42016c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h bytes;

    /* JADX INFO: renamed from: jf0.f0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljf0/f0$a;", "", "<init>", "()V", "", "", "normalize", "Ljf0/f0;", "b", "(Ljava/lang/String;Z)Ljf0/f0;", "Ljava/io/File;", "a", "(Ljava/io/File;Z)Ljf0/f0;", "Ljava/nio/file/Path;", "c", "(Ljava/nio/file/Path;Z)Ljf0/f0;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f0 d(Companion companion, File file, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return companion.a(file, z11);
        }

        public static /* synthetic */ f0 e(Companion companion, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return companion.b(str, z11);
        }

        public static /* synthetic */ f0 f(Companion companion, Path path, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return companion.c(path, z11);
        }

        public final f0 a(File file, boolean z11) {
            kotlin.jvm.internal.s.i(file, "<this>");
            String string = file.toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            return b(string, z11);
        }

        public final f0 b(String str, boolean z11) {
            kotlin.jvm.internal.s.i(str, "<this>");
            return kf0.e.k(str, z11);
        }

        public final f0 c(Path path, boolean z11) {
            kotlin.jvm.internal.s.i(path, "<this>");
            return b(path.toString(), z11);
        }

        private Companion() {
        }
    }

    static {
        String separator = File.separator;
        kotlin.jvm.internal.s.h(separator, "separator");
        f42016c = separator;
    }

    public f0(h bytes) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        this.bytes = bytes;
    }

    public static /* synthetic */ f0 o(f0 f0Var, f0 f0Var2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return f0Var.n(f0Var2, z11);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f0 other) {
        kotlin.jvm.internal.s.i(other, "other");
        return getBytes().compareTo(other.getBytes());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final h getBytes() {
        return this.bytes;
    }

    public final f0 c() {
        int iO = kf0.e.o(this);
        if (iO == -1) {
            return null;
        }
        return new f0(getBytes().H(0, iO));
    }

    public final List<h> d() {
        ArrayList arrayList = new ArrayList();
        int iO = kf0.e.o(this);
        if (iO == -1) {
            iO = 0;
        } else if (iO < getBytes().F() && getBytes().i(iO) == 92) {
            iO++;
        }
        int iF = getBytes().F();
        int i11 = iO;
        while (iO < iF) {
            if (getBytes().i(iO) == 47 || getBytes().i(iO) == 92) {
                arrayList.add(getBytes().H(i11, iO));
                i11 = iO + 1;
            }
            iO++;
        }
        if (i11 < getBytes().F()) {
            arrayList.add(getBytes().H(i11, getBytes().F()));
        }
        return arrayList;
    }

    public boolean equals(Object other) {
        return (other instanceof f0) && kotlin.jvm.internal.s.e(((f0) other).getBytes(), getBytes());
    }

    public final String h() {
        return i().M();
    }

    public int hashCode() {
        return getBytes().hashCode();
    }

    public final h i() {
        int iL = kf0.e.l(this);
        return iL != -1 ? h.J(getBytes(), iL + 1, 0, 2, null) : (q() == null || getBytes().F() != 2) ? getBytes() : h.f42025e;
    }

    public final boolean isAbsolute() {
        return kf0.e.o(this) != -1;
    }

    public final f0 j() {
        return INSTANCE.b(toString(), true);
    }

    public final f0 k() {
        if (kotlin.jvm.internal.s.e(getBytes(), kf0.e.f44512d) || kotlin.jvm.internal.s.e(getBytes(), kf0.e.f44509a) || kotlin.jvm.internal.s.e(getBytes(), kf0.e.f44510b) || kf0.e.n(this)) {
            return null;
        }
        int iL = kf0.e.l(this);
        if (iL == 2 && q() != null) {
            if (getBytes().F() == 3) {
                return null;
            }
            return new f0(h.J(getBytes(), 0, 3, 1, null));
        }
        if (iL == 1 && getBytes().G(kf0.e.f44510b)) {
            return null;
        }
        if (iL != -1 || q() == null) {
            return iL == -1 ? new f0(kf0.e.f44512d) : iL == 0 ? new f0(h.J(getBytes(), 0, 1, 1, null)) : new f0(h.J(getBytes(), 0, iL, 1, null));
        }
        if (getBytes().F() == 2) {
            return null;
        }
        return new f0(h.J(getBytes(), 0, 2, 1, null));
    }

    public final f0 l(f0 other) {
        kotlin.jvm.internal.s.i(other, "other");
        if (!kotlin.jvm.internal.s.e(c(), other.c())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<h> listD = d();
        List<h> listD2 = other.d();
        int iMin = Math.min(listD.size(), listD2.size());
        int i11 = 0;
        while (i11 < iMin && kotlin.jvm.internal.s.e(listD.get(i11), listD2.get(i11))) {
            i11++;
        }
        if (i11 == iMin && getBytes().F() == other.getBytes().F()) {
            return Companion.e(INSTANCE, ".", false, 1, null);
        }
        if (listD2.subList(i11, listD2.size()).indexOf(kf0.e.f44513e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (kotlin.jvm.internal.s.e(other.getBytes(), kf0.e.f44512d)) {
            return this;
        }
        e eVar = new e();
        h hVarM = kf0.e.m(other);
        if (hVarM == null && (hVarM = kf0.e.m(this)) == null) {
            hVarM = kf0.e.s(f42016c);
        }
        int size = listD2.size();
        for (int i12 = i11; i12 < size; i12++) {
            eVar.q0(kf0.e.f44513e);
            eVar.q0(hVarM);
        }
        int size2 = listD.size();
        while (i11 < size2) {
            eVar.q0(listD.get(i11));
            eVar.q0(hVarM);
            i11++;
        }
        return kf0.e.q(eVar, false);
    }

    public final f0 m(String child) {
        kotlin.jvm.internal.s.i(child, "child");
        return kf0.e.j(this, kf0.e.q(new e().f0(child), false), false);
    }

    public final f0 n(f0 child, boolean normalize) {
        kotlin.jvm.internal.s.i(child, "child");
        return kf0.e.j(this, child, normalize);
    }

    public final Path p() {
        Path path = Paths.get(toString(), new String[0]);
        kotlin.jvm.internal.s.h(path, "get(...)");
        return path;
    }

    public final Character q() {
        if (h.q(getBytes(), kf0.e.f44509a, 0, 2, null) != -1 || getBytes().F() < 2 || getBytes().i(1) != 58) {
            return null;
        }
        char cI = (char) getBytes().i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return getBytes().M();
    }
}
