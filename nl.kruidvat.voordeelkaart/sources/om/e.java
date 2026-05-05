package om;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f58280c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f58281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f58282b;

    public e(String... strArr) {
        this.f58281a = Arrays.asList(strArr);
    }

    private boolean b() {
        return this.f58281a.get(r0.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    public e a(String str) {
        e eVar = new e(this);
        eVar.f58281a.add(str);
        return eVar;
    }

    public boolean c(String str, int i11) {
        if (i11 >= this.f58281a.size()) {
            return false;
        }
        boolean z11 = i11 == this.f58281a.size() - 1;
        String str2 = this.f58281a.get(i11);
        if (!str2.equals("**")) {
            return (z11 || (i11 == this.f58281a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z11 && this.f58281a.get(i11 + 1).equals(str)) {
            return i11 == this.f58281a.size() + (-2) || (i11 == this.f58281a.size() + (-3) && b());
        }
        if (z11) {
            return true;
        }
        int i12 = i11 + 1;
        if (i12 < this.f58281a.size() - 1) {
            return false;
        }
        return this.f58281a.get(i12).equals(str);
    }

    public f d() {
        return this.f58282b;
    }

    public int e(String str, int i11) {
        if (f(str)) {
            return 0;
        }
        if (this.f58281a.get(i11).equals("**")) {
            return (i11 != this.f58281a.size() - 1 && this.f58281a.get(i11 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f58281a.equals(eVar.f58281a)) {
                return false;
            }
            f fVar = this.f58282b;
            f fVar2 = eVar.f58282b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public boolean g(String str, int i11) {
        if (f(str)) {
            return true;
        }
        if (i11 >= this.f58281a.size()) {
            return false;
        }
        return this.f58281a.get(i11).equals(str) || this.f58281a.get(i11).equals("**") || this.f58281a.get(i11).equals("*");
    }

    public boolean h(String str, int i11) {
        return "__container".equals(str) || i11 < this.f58281a.size() - 1 || this.f58281a.get(i11).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f58281a.hashCode() * 31;
        f fVar = this.f58282b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public e i(f fVar) {
        e eVar = new e(this);
        eVar.f58282b = fVar;
        return eVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f58281a);
        sb2.append(",resolved=");
        sb2.append(this.f58282b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private e(e eVar) {
        this.f58281a = new ArrayList(eVar.f58281a);
        this.f58282b = eVar.f58282b;
    }
}
