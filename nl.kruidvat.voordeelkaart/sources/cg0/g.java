package cg0;

import java.security.Permission;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class g extends Permission {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f12990a;

    public g(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.f12990a = hashSet;
        hashSet.add(str);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && this.f12990a.equals(((g) obj).f12990a);
    }

    @Override // java.security.Permission
    public String getActions() {
        return this.f12990a.toString();
    }

    public int hashCode() {
        return this.f12990a.hashCode();
    }

    @Override // java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof g)) {
            return false;
        }
        g gVar = (g) permission;
        return getName().equals(gVar.getName()) || this.f12990a.containsAll(gVar.f12990a);
    }
}
