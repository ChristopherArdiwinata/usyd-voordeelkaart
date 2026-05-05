package st;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import jt.v;
import jt.w;
import jt.x;

/* JADX INFO: compiled from: ChunkedMacWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class h implements w<g, g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f69402a = new h();

    /* JADX INFO: compiled from: ChunkedMacWrapper.java */
    private static class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v<g> f69403a;

        private b(v<g> vVar) {
            this.f69403a = vVar;
        }
    }

    private h() {
    }

    static void d() throws GeneralSecurityException {
        x.n(f69402a);
    }

    @Override // jt.w
    public Class<g> a() {
        return g.class;
    }

    @Override // jt.w
    public Class<g> c() {
        return g.class;
    }

    @Override // jt.w
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g b(v<g> vVar) throws GeneralSecurityException {
        if (vVar == null) {
            throw new GeneralSecurityException("primitive set must be non-null");
        }
        if (vVar.e() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator<List<v.c<g>>> it = vVar.c().iterator();
        while (it.hasNext()) {
            Iterator<v.c<g>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
        return new b(vVar);
    }
}
