package gp;

import ro.d;

/* JADX INFO: compiled from: MapProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends ep.n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ro.d f32880i = new d.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final bp.h f32881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.d f32882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object f32883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Object f32884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected ro.o<Object> f32885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ro.o<Object> f32886h;

    public t(bp.h hVar, ro.d dVar) {
        super(dVar == null ? ro.v.f66173j : dVar.i());
        this.f32881c = hVar;
        this.f32882d = dVar == null ? f32880i : dVar;
    }

    @Override // ro.d
    public yo.k a() {
        return this.f32882d.a();
    }

    public void f(Object obj, Object obj2, ro.o<Object> oVar, ro.o<Object> oVar2) {
        this.f32883e = obj;
        this.f32884f = obj2;
        this.f32885g = oVar;
        this.f32886h = oVar2;
    }

    @Override // ro.d
    public ro.w getFullName() {
        return new ro.w(getName());
    }

    @Override // ro.d, ip.t
    public String getName() {
        Object obj = this.f32883e;
        return obj instanceof String ? (String) obj : String.valueOf(obj);
    }

    @Override // ro.d
    public ro.k getType() {
        return this.f32882d.getType();
    }
}
