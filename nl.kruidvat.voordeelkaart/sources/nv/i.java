package nv;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FieldFilter.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f55309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cx.x f55310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pv.q f55311c;

    /* JADX INFO: compiled from: FieldFilter.java */
    public enum a {
        LESS_THAN("<"),
        LESS_THAN_OR_EQUAL("<="),
        EQUAL("=="),
        NOT_EQUAL("!="),
        GREATER_THAN(">"),
        GREATER_THAN_OR_EQUAL(">="),
        ARRAY_CONTAINS("array_contains"),
        ARRAY_CONTAINS_ANY("array_contains_any"),
        IN("in"),
        NOT_IN("not_in");

        private final String text;

        a(String str) {
            this.text = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.text;
        }
    }

    protected i(pv.q qVar, a aVar, cx.x xVar) {
        this.f55311c = qVar;
        this.f55309a = aVar;
        this.f55310b = xVar;
    }

    public static i c(pv.q qVar, a aVar, cx.x xVar) {
        if (!qVar.x()) {
            return aVar == a.ARRAY_CONTAINS ? new b(qVar, xVar) : aVar == a.IN ? new q(qVar, xVar) : aVar == a.ARRAY_CONTAINS_ANY ? new nv.a(qVar, xVar) : aVar == a.NOT_IN ? new w(qVar, xVar) : new i(qVar, aVar, xVar);
        }
        if (aVar == a.IN) {
            return new s(qVar, xVar);
        }
        if (aVar == a.NOT_IN) {
            return new t(qVar, xVar);
        }
        vv.b.c((aVar == a.ARRAY_CONTAINS || aVar == a.ARRAY_CONTAINS_ANY) ? false : true, aVar.toString() + "queries don't make sense on document keys", new Object[0]);
        return new r(qVar, aVar, xVar);
    }

    @Override // nv.j
    public String a() {
        return d().c() + e().toString() + pv.w.c(f());
    }

    @Override // nv.j
    public List<i> b() {
        return Collections.singletonList(this);
    }

    public pv.q d() {
        return this.f55311c;
    }

    public a e() {
        return this.f55309a;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f55309a == iVar.f55309a && this.f55311c.equals(iVar.f55311c) && this.f55310b.equals(iVar.f55310b)) {
                return true;
            }
        }
        return false;
    }

    public cx.x f() {
        return this.f55310b;
    }

    public boolean g() {
        return Arrays.asList(a.LESS_THAN, a.LESS_THAN_OR_EQUAL, a.GREATER_THAN, a.GREATER_THAN_OR_EQUAL, a.NOT_EQUAL, a.NOT_IN).contains(this.f55309a);
    }

    public int hashCode() {
        return ((((1147 + this.f55309a.hashCode()) * 31) + this.f55311c.hashCode()) * 31) + this.f55310b.hashCode();
    }

    public String toString() {
        return a();
    }
}
