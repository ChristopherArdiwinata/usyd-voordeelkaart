package qv;

import pv.r;
import pv.v;

/* JADX INFO: compiled from: Precondition.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f63811c = new m(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f63812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f63813b;

    private m(v vVar, Boolean bool) {
        vv.b.c(vVar == null || bool == null, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.f63812a = vVar;
        this.f63813b = bool;
    }

    public static m a(boolean z11) {
        return new m(null, Boolean.valueOf(z11));
    }

    public static m f(v vVar) {
        return new m(vVar, null);
    }

    public Boolean b() {
        return this.f63813b;
    }

    public v c() {
        return this.f63812a;
    }

    public boolean d() {
        return this.f63812a == null && this.f63813b == null;
    }

    public boolean e(r rVar) {
        if (this.f63812a != null) {
            return rVar.g() && rVar.getVersion().equals(this.f63812a);
        }
        Boolean bool = this.f63813b;
        if (bool != null) {
            return bool.booleanValue() == rVar.g();
        }
        vv.b.c(d(), "Precondition should be empty", new Object[0]);
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            v vVar = this.f63812a;
            if (vVar == null ? mVar.f63812a != null : !vVar.equals(mVar.f63812a)) {
                return false;
            }
            Boolean bool = this.f63813b;
            Boolean bool2 = mVar.f63813b;
            if (bool != null) {
                return bool.equals(bool2);
            }
            if (bool2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        v vVar = this.f63812a;
        int iHashCode = (vVar != null ? vVar.hashCode() : 0) * 31;
        Boolean bool = this.f63813b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        if (d()) {
            return "Precondition{<none>}";
        }
        if (this.f63812a != null) {
            return "Precondition{updateTime=" + this.f63812a + "}";
        }
        if (this.f63813b == null) {
            throw vv.b.a("Invalid Precondition", new Object[0]);
        }
        return "Precondition{exists=" + this.f63813b + "}";
    }
}
