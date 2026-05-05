package androidx.constraintlayout.core.parser;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: CLKey.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ArrayList<String> f5315g;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f5315g = arrayList;
        arrayList.add("ConstraintSets");
        f5315g.add("Variables");
        f5315g.add("Generate");
        f5315g.add("Transitions");
        f5315g.add("KeyFrames");
        f5315g.add("KeyAttributes");
        f5315g.add("KeyPositions");
        f5315g.add("KeyCycles");
    }

    public c(char[] cArr) {
        super(cArr);
    }

    public static b R(String str, b bVar) {
        c cVar = new c(str.toCharArray());
        cVar.o(0L);
        cVar.n(str.length() - 1);
        cVar.V(bVar);
        return cVar;
    }

    public String T() {
        return b();
    }

    public b U() {
        if (this.f5309f.size() > 0) {
            return this.f5309f.get(0);
        }
        return null;
    }

    public void V(b bVar) {
        if (this.f5309f.size() > 0) {
            this.f5309f.set(0, bVar);
        } else {
            this.f5309f.add(bVar);
        }
    }

    @Override // androidx.constraintlayout.core.parser.a, androidx.constraintlayout.core.parser.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c) || Objects.equals(T(), ((c) obj).T())) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.parser.a, androidx.constraintlayout.core.parser.b
    public int hashCode() {
        return super.hashCode();
    }
}
