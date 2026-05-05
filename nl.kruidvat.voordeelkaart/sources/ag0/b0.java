package ag0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class b0 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f2252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2253b = new HashMap();

    public b0(Collection<a0> collection) {
        for (a0 a0Var : collection) {
            z zVarC = a0Var.c();
            ArrayList arrayList = (ArrayList) this.f2253b.get(zVarC);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.f2253b.put(zVarC, arrayList);
            }
            arrayList.add(a0Var);
        }
        this.f2252a = new ArrayList(collection);
    }

    public Collection<a0> a() {
        return new ArrayList(this.f2252a);
    }

    @Override // java.lang.Iterable
    public Iterator<a0> iterator() {
        return a().iterator();
    }
}
