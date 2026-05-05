package ro;

import com.fasterxml.jackson.core.JacksonException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ObjectReader.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends com.fasterxml.jackson.core.j implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final f f66149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final uo.l f66150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.d f66151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f66152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final k f66153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final l<Object> f66154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Object f66155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final ConcurrentHashMap<k, l<Object>> f66156h;

    protected t(s sVar, f fVar, k kVar, Object obj, com.fasterxml.jackson.core.c cVar, j jVar) {
        this.f66149a = fVar;
        this.f66150b = sVar.f66147k;
        this.f66156h = sVar.f66148l;
        this.f66151c = sVar.f66137a;
        this.f66153e = kVar;
        this.f66155g = obj;
        this.f66152d = fVar.m0();
        this.f66154f = b(kVar);
    }

    @Override // com.fasterxml.jackson.core.j
    public void a(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        throw new UnsupportedOperationException("Not implemented for ObjectReader");
    }

    protected l<Object> b(k kVar) {
        if (kVar == null || !this.f66149a.l0(h.EAGER_DESERIALIZER_FETCH)) {
            return null;
        }
        l<Object> lVarN = this.f66156h.get(kVar);
        if (lVarN == null) {
            try {
                lVarN = c().N(kVar);
                if (lVarN != null) {
                    this.f66156h.put(kVar, lVarN);
                }
            } catch (JacksonException unused) {
            }
        }
        return lVarN;
    }

    protected uo.l c() {
        return this.f66150b.Z0(this.f66149a);
    }
}
