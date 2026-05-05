package ep;

import java.util.Collections;
import java.util.List;
import ro.y;

/* JADX INFO: compiled from: BeanSerializerBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c[] f26674i = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.c f26675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected y f26676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<c> f26677c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected c[] f26678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected a f26679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Object f26680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected yo.k f26681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected fp.i f26682h;

    public e(ro.c cVar) {
        this.f26675a = cVar;
    }

    public ro.o<?> a() {
        c[] cVarArr;
        if (this.f26681g != null && this.f26676b.E(ro.q.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            this.f26681g.i(this.f26676b.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        a aVar = this.f26679e;
        if (aVar != null) {
            aVar.a(this.f26676b);
        }
        List<c> list = this.f26677c;
        if (list == null || list.isEmpty()) {
            if (this.f26679e == null && this.f26682h == null) {
                return null;
            }
            cVarArr = f26674i;
        } else {
            List<c> list2 = this.f26677c;
            cVarArr = (c[]) list2.toArray(new c[list2.size()]);
            if (this.f26676b.E(ro.q.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (c cVar : cVarArr) {
                    cVar.m(this.f26676b);
                }
            }
        }
        c[] cVarArr2 = this.f26678d;
        if (cVarArr2 == null || cVarArr2.length == this.f26677c.size()) {
            return new d(this.f26675a.z(), this, cVarArr, this.f26678d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f26677c.size()), Integer.valueOf(this.f26678d.length)));
    }

    public d b() {
        return d.J(this.f26675a.z(), this);
    }

    public a c() {
        return this.f26679e;
    }

    public ro.c d() {
        return this.f26675a;
    }

    public Object e() {
        return this.f26680f;
    }

    public fp.i f() {
        return this.f26682h;
    }

    public List<c> g() {
        return this.f26677c;
    }

    public yo.k h() {
        return this.f26681g;
    }

    public void i(a aVar) {
        this.f26679e = aVar;
    }

    protected void j(y yVar) {
        this.f26676b = yVar;
    }

    public void k(Object obj) {
        this.f26680f = obj;
    }

    public void l(c[] cVarArr) {
        if (cVarArr != null && cVarArr.length != this.f26677c.size()) {
            throw new IllegalArgumentException(String.format("Trying to set %d filtered properties; must match length of non-filtered `properties` (%d)", Integer.valueOf(cVarArr.length), Integer.valueOf(this.f26677c.size())));
        }
        this.f26678d = cVarArr;
    }

    public void m(fp.i iVar) {
        this.f26682h = iVar;
    }

    public void n(List<c> list) {
        this.f26677c = list;
    }

    public void o(yo.k kVar) {
        if (this.f26681g == null) {
            this.f26681g = kVar;
            return;
        }
        throw new IllegalArgumentException("Multiple type ids specified with " + this.f26681g + " and " + kVar);
    }
}
