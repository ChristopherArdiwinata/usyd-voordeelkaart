package cr;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class pc extends la implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient mc f22329b;

    pc() {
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

    public final mc f() {
        mc mcVar = this.f22329b;
        if (mcVar != null) {
            return mcVar;
        }
        mc mcVarG = g();
        this.f22329b = mcVarG;
        return mcVarG;
    }

    mc g() {
        return mc.g(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return b.a(this);
    }
}
