package pv;

import androidx.annotation.NonNull;
import cx.x;

/* JADX INFO: compiled from: MutableDocument.java */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f61968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f61969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f61970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v f61971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private v f61972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s f61973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f61974h;

    /* JADX INFO: compiled from: MutableDocument.java */
    private enum a {
        HAS_LOCAL_MUTATIONS,
        HAS_COMMITTED_MUTATIONS,
        SYNCED
    }

    /* JADX INFO: compiled from: MutableDocument.java */
    private enum b {
        INVALID,
        FOUND_DOCUMENT,
        NO_DOCUMENT,
        UNKNOWN_DOCUMENT
    }

    private r(k kVar) {
        this.f61968b = kVar;
        this.f61971e = v.f61980b;
    }

    public static r p(k kVar, v vVar, s sVar) {
        return new r(kVar).i(vVar, sVar);
    }

    public static r q(k kVar) {
        b bVar = b.INVALID;
        v vVar = v.f61980b;
        return new r(kVar, bVar, vVar, vVar, new s(), a.SYNCED);
    }

    public static r r(k kVar, v vVar) {
        return new r(kVar).j(vVar);
    }

    public static r s(k kVar, v vVar) {
        return new r(kVar).k(vVar);
    }

    @Override // pv.h
    @NonNull
    public r a() {
        return new r(this.f61968b, this.f61969c, this.f61970d, this.f61971e, this.f61973g.clone(), this.f61974h);
    }

    @Override // pv.h
    public boolean b() {
        return this.f61974h.equals(a.HAS_COMMITTED_MUTATIONS);
    }

    @Override // pv.h
    public x d(q qVar) {
        return getData().k(qVar);
    }

    @Override // pv.h
    public boolean e() {
        return this.f61969c.equals(b.NO_DOCUMENT);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f61968b.equals(rVar.f61968b) && this.f61970d.equals(rVar.f61970d) && this.f61969c.equals(rVar.f61969c) && this.f61974h.equals(rVar.f61974h)) {
            return this.f61973g.equals(rVar.f61973g);
        }
        return false;
    }

    @Override // pv.h
    public boolean f() {
        return this.f61969c.equals(b.UNKNOWN_DOCUMENT);
    }

    @Override // pv.h
    public boolean g() {
        return this.f61969c.equals(b.FOUND_DOCUMENT);
    }

    @Override // pv.h
    public s getData() {
        return this.f61973g;
    }

    @Override // pv.h
    public k getKey() {
        return this.f61968b;
    }

    @Override // pv.h
    public v getVersion() {
        return this.f61970d;
    }

    @Override // pv.h
    public v h() {
        return this.f61971e;
    }

    public int hashCode() {
        return this.f61968b.hashCode();
    }

    public r i(v vVar, s sVar) {
        this.f61970d = vVar;
        this.f61969c = b.FOUND_DOCUMENT;
        this.f61973g = sVar;
        this.f61974h = a.SYNCED;
        return this;
    }

    public r j(v vVar) {
        this.f61970d = vVar;
        this.f61969c = b.NO_DOCUMENT;
        this.f61973g = new s();
        this.f61974h = a.SYNCED;
        return this;
    }

    public r k(v vVar) {
        this.f61970d = vVar;
        this.f61969c = b.UNKNOWN_DOCUMENT;
        this.f61973g = new s();
        this.f61974h = a.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public v l() {
        return this.f61972f;
    }

    public boolean m() {
        return this.f61974h.equals(a.HAS_LOCAL_MUTATIONS);
    }

    public boolean n() {
        return m() || b();
    }

    public boolean o() {
        return !this.f61969c.equals(b.INVALID);
    }

    public r t() {
        this.f61974h = a.HAS_COMMITTED_MUTATIONS;
        return this;
    }

    public String toString() {
        return "Document{key=" + this.f61968b + ", version=" + this.f61970d + ", readTime=" + this.f61971e + ", type=" + this.f61969c + ", documentState=" + this.f61974h + ", value=" + this.f61973g + '}';
    }

    public r u() {
        this.f61974h = a.HAS_LOCAL_MUTATIONS;
        this.f61970d = v.f61980b;
        return this;
    }

    public r v(v vVar) {
        this.f61971e = vVar;
        return this;
    }

    private r(k kVar, b bVar, v vVar, v vVar2, s sVar, a aVar) {
        this.f61968b = kVar;
        this.f61970d = vVar;
        this.f61971e = vVar2;
        this.f61969c = bVar;
        this.f61974h = aVar;
        this.f61973g = sVar;
    }
}
