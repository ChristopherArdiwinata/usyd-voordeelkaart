package ar;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends c implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient f f9028b;

    j() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final f f() {
        f fVar = this.f9028b;
        if (fVar != null) {
            return fVar;
        }
        f fVarG = g();
        this.f9028b = fVarG;
        return fVarG;
    }

    f g() {
        Object[] array = toArray();
        int i11 = f.f9018c;
        return f.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return r.a(this);
    }
}
