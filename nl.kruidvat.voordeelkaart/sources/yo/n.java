package yo;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: AnnotatedMethodMap.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Iterable<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<b0, l> f91034a;

    public n() {
    }

    public l a(String str, Class<?>[] clsArr) {
        Map<b0, l> map = this.f91034a;
        if (map == null) {
            return null;
        }
        return map.get(new b0(str, clsArr));
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        Map<b0, l> map = this.f91034a;
        return map == null ? Collections.emptyIterator() : map.values().iterator();
    }

    public n(Map<b0, l> map) {
        this.f91034a = map;
    }
}
