package i20;

import java.io.File;

/* JADX INFO: compiled from: MemoryUsageSetting.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f36481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f36483e;

    private b(boolean z11, boolean z12, long j11, long j12) {
        boolean z13 = false;
        boolean z14 = !z12 || z11;
        j11 = z11 ? j11 : -1L;
        j12 = j12 <= 0 ? -1L : j12;
        j11 = j11 < -1 ? -1L : j11;
        if (!z14 || j11 != 0) {
            z13 = z14;
        } else if (!z12) {
            j11 = j12;
            z13 = z14;
        }
        if (z13 && j12 > -1 && (j11 == -1 || j11 > j12)) {
            j12 = j11;
        }
        this.f36479a = z13;
        this.f36480b = z12;
        this.f36481c = j11;
        this.f36482d = j12;
    }

    public static b f() {
        return g(-1L);
    }

    public static b g(long j11) {
        return new b(true, false, j11, j11);
    }

    public long a() {
        return this.f36481c;
    }

    public long b() {
        return this.f36482d;
    }

    public File c() {
        return this.f36483e;
    }

    public boolean d() {
        return this.f36481c >= 0;
    }

    public boolean e() {
        return this.f36482d > 0;
    }

    public boolean h() {
        return this.f36479a;
    }

    public boolean i() {
        return this.f36480b;
    }

    public String toString() {
        String str;
        if (!this.f36479a) {
            if (!e()) {
                return "Scratch file only with no size restriction";
            }
            return "Scratch file only with max. of " + this.f36482d + " bytes";
        }
        if (!this.f36480b) {
            if (!d()) {
                return "Main memory only with no size restriction";
            }
            return "Main memory only with max. of " + this.f36481c + " bytes";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Mixed mode with max. of ");
        sb2.append(this.f36481c);
        sb2.append(" main memory bytes");
        if (e()) {
            str = " and max. of " + this.f36482d + " storage bytes";
        } else {
            str = " and unrestricted scratch file size";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
