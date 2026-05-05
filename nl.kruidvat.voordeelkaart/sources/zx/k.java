package zx;

import java.io.Serializable;

/* JADX INFO: compiled from: Pattern.java */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient m f93772c;

    k(String str, int i11, m mVar) {
        if (str == null) {
            throw new NullPointerException("pattern is null");
        }
        if (mVar == null) {
            throw new NullPointerException("re2 is null");
        }
        this.f93770a = str;
        this.f93771b = i11;
        this.f93772c = mVar;
    }

    public static k a(String str) {
        return b(str, str, 0);
    }

    private static k b(String str, String str2, int i11) {
        return new k(str2, i11, m.a(str, (i11 & 8) != 0 ? 84 : 212, (i11 & 16) != 0));
    }

    public h c(CharSequence charSequence) {
        return new h(this, charSequence);
    }

    public boolean d(String str) {
        return c(str).c();
    }

    m e() {
        return this.f93772c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f93771b == kVar.f93771b && this.f93770a.equals(kVar.f93770a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f93770a.hashCode() * 31) + this.f93771b;
    }

    public String toString() {
        return this.f93770a;
    }
}
