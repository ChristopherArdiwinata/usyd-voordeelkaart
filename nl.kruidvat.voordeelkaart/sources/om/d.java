package om;

import java.util.List;
import qm.q;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q> f58274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f58275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f58276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f58277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f58278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f58279f;

    public d(List<q> list, char c11, double d11, double d12, String str, String str2) {
        this.f58274a = list;
        this.f58275b = c11;
        this.f58276c = d11;
        this.f58277d = d12;
        this.f58278e = str;
        this.f58279f = str2;
    }

    public static int c(char c11, String str, String str2) {
        return (((c11 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<q> a() {
        return this.f58274a;
    }

    public double b() {
        return this.f58277d;
    }

    public int hashCode() {
        return c(this.f58275b, this.f58279f, this.f58278e);
    }
}
