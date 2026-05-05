package ro;

import java.util.Iterator;
import java.util.Map;
import ro.n;

/* JADX INFO: compiled from: JsonNode.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m extends n.a implements Iterable<m> {
    protected m() {
    }

    public Iterator<m> d() {
        return ip.h.n();
    }

    public Iterator<Map.Entry<String, m>> f() {
        return ip.h.n();
    }

    public abstract dp.m g();

    public boolean h() {
        return false;
    }

    public final boolean i() {
        return g() == dp.m.NULL;
    }

    @Override // java.lang.Iterable
    public final Iterator<m> iterator() {
        return d();
    }

    public int size() {
        return 0;
    }
}
