package ro;

import java.io.Serializable;

/* JADX INFO: compiled from: PropertyName.java */
/* JADX INFO: loaded from: classes4.dex */
public class w implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f66183d = new w("", null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f66184e = new w(new String(""), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f66185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f66186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.fasterxml.jackson.core.l f66187c;

    public w(String str) {
        this(str, null);
    }

    public static w a(String str) {
        return (str == null || str.isEmpty()) ? f66183d : new w(qo.g.f63534b.b(str), null);
    }

    public static w b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.isEmpty()) ? f66183d : new w(qo.g.f63534b.b(str), str2);
    }

    public String c() {
        return this.f66185a;
    }

    public boolean d() {
        return this.f66186b != null;
    }

    public boolean e() {
        return !this.f66185a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        w wVar = (w) obj;
        String str = this.f66185a;
        if (str == null) {
            if (wVar.f66185a != null) {
                return false;
            }
        } else if (!str.equals(wVar.f66185a)) {
            return false;
        }
        String str2 = this.f66186b;
        return str2 == null ? wVar.f66186b == null : str2.equals(wVar.f66186b);
    }

    public boolean f(String str) {
        return this.f66185a.equals(str);
    }

    public w g() {
        String strB;
        return (this.f66185a.isEmpty() || (strB = qo.g.f63534b.b(this.f66185a)) == this.f66185a) ? this : new w(strB, this.f66186b);
    }

    public boolean h() {
        return this.f66186b == null && this.f66185a.isEmpty();
    }

    public int hashCode() {
        String str = this.f66186b;
        return str == null ? this.f66185a.hashCode() : str.hashCode() ^ this.f66185a.hashCode();
    }

    public com.fasterxml.jackson.core.l i(to.q<?> qVar) {
        com.fasterxml.jackson.core.l lVar = this.f66187c;
        if (lVar != null) {
            return lVar;
        }
        com.fasterxml.jackson.core.l kVar = qVar == null ? new ko.k(this.f66185a) : qVar.d(this.f66185a);
        this.f66187c = kVar;
        return kVar;
    }

    public w j(String str) {
        if (str == null) {
            str = "";
        }
        return str.equals(this.f66185a) ? this : new w(str, this.f66186b);
    }

    public String toString() {
        if (this.f66186b == null) {
            return this.f66185a;
        }
        return "{" + this.f66186b + "}" + this.f66185a;
    }

    public w(String str, String str2) {
        this.f66185a = ip.h.a0(str);
        this.f66186b = str2;
    }
}
