package w1;

import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Version.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Comparable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f82190a = c(1, 0, 0, "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f82191b = c(1, 1, 0, "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f82192c = c(1, 2, 0, "");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f82193d = c(1, 3, 0, "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f82194e = c(1, 4, 0, "");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f82195f = c(1, 5, 0, "");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f82196g = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    h() {
    }

    public static h c(int i11, int i12, int i13, String str) {
        return new a(i11, i12, i13, str);
    }

    private static BigInteger d(h hVar) {
        return BigInteger.valueOf(hVar.i()).shiftLeft(32).or(BigInteger.valueOf(hVar.j())).shiftLeft(32).or(BigInteger.valueOf(hVar.k()));
    }

    public static h l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f82196g.matcher(str);
        if (matcher.matches()) {
            return c(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : "");
        }
        return null;
    }

    public int a(int i11, int i12) {
        return i() == i11 ? Integer.compare(j(), i12) : Integer.compare(i(), i11);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        return d(this).compareTo(d(hVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Integer.valueOf(i()).equals(Integer.valueOf(hVar.i())) && Integer.valueOf(j()).equals(Integer.valueOf(hVar.j())) && Integer.valueOf(k()).equals(Integer.valueOf(hVar.k()));
    }

    abstract String h();

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(i()), Integer.valueOf(j()), Integer.valueOf(k()));
    }

    public abstract int i();

    abstract int j();

    abstract int k();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(i() + "." + j() + "." + k());
        if (!TextUtils.isEmpty(h())) {
            sb2.append("-" + h());
        }
        return sb2.toString();
    }
}
