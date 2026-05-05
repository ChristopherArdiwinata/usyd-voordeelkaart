package e7;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f25005e = new d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25009d;

    /* JADX INFO: compiled from: Insets.java */
    static class a {
        static Insets a(int i11, int i12, int i13, int i14) {
            return Insets.of(i11, i12, i13, i14);
        }
    }

    private d(int i11, int i12, int i13, int i14) {
        this.f25006a = i11;
        this.f25007b = i12;
        this.f25008c = i13;
        this.f25009d = i14;
    }

    public static d a(d dVar, d dVar2) {
        return b(Math.max(dVar.f25006a, dVar2.f25006a), Math.max(dVar.f25007b, dVar2.f25007b), Math.max(dVar.f25008c, dVar2.f25008c), Math.max(dVar.f25009d, dVar2.f25009d));
    }

    public static d b(int i11, int i12, int i13, int i14) {
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) ? f25005e : new d(i11, i12, i13, i14);
    }

    public static d c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static d d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return a.a(this.f25006a, this.f25007b, this.f25008c, this.f25009d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f25009d == dVar.f25009d && this.f25006a == dVar.f25006a && this.f25008c == dVar.f25008c && this.f25007b == dVar.f25007b;
    }

    public int hashCode() {
        return (((((this.f25006a * 31) + this.f25007b) * 31) + this.f25008c) * 31) + this.f25009d;
    }

    public String toString() {
        return "Insets{left=" + this.f25006a + ", top=" + this.f25007b + ", right=" + this.f25008c + ", bottom=" + this.f25009d + '}';
    }
}
