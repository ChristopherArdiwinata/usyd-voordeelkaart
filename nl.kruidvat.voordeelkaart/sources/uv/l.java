package uv;

import com.google.firebase.firestore.local.b1;
import java.util.Map;
import java.util.Set;
import pv.r;
import pv.v;

/* JADX INFO: compiled from: RemoteEvent.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f76582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, q> f76583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, b1> f76584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<pv.k, r> f76585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<pv.k> f76586e;

    public l(v vVar, Map<Integer, q> map, Map<Integer, b1> map2, Map<pv.k, r> map3, Set<pv.k> set) {
        this.f76582a = vVar;
        this.f76583b = map;
        this.f76584c = map2;
        this.f76585d = map3;
        this.f76586e = set;
    }

    public Map<pv.k, r> a() {
        return this.f76585d;
    }

    public Set<pv.k> b() {
        return this.f76586e;
    }

    public v c() {
        return this.f76582a;
    }

    public Map<Integer, q> d() {
        return this.f76583b;
    }

    public Map<Integer, b1> e() {
        return this.f76584c;
    }

    public String toString() {
        return "RemoteEvent{snapshotVersion=" + this.f76582a + ", targetChanges=" + this.f76583b + ", targetMismatches=" + this.f76584c + ", documentUpdates=" + this.f76585d + ", resolvedLimboDocuments=" + this.f76586e + '}';
    }
}
