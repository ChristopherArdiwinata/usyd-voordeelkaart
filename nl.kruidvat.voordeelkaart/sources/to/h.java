package to;

import io.b0;
import io.k;
import io.r;
import java.io.Serializable;
import java.util.Map;
import yo.l0;

/* JADX INFO: compiled from: ConfigOverrides.java */
/* JADX INFO: loaded from: classes4.dex */
public class h implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<Class<?>, Object> f74000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected r.b f74001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b0.a f74002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected l0<?> f74003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Boolean f74004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Boolean f74005f;

    public h() {
        this(null, r.b.c(), b0.a.c(), l0.a.p(), null, null);
    }

    public k.d a(Class<?> cls) {
        g gVar;
        k.d dVarB;
        Map<Class<?>, Object> map = this.f74000a;
        if (map != null && (gVar = (g) map.get(cls)) != null && (dVarB = gVar.b()) != null) {
            return !dVarB.k() ? dVarB.q(this.f74005f) : dVarB;
        }
        Boolean bool = this.f74005f;
        return bool == null ? k.d.b() : k.d.c(bool.booleanValue());
    }

    public g b(Class<?> cls) {
        Map<Class<?>, Object> map = this.f74000a;
        if (map == null) {
            return null;
        }
        return (g) map.get(cls);
    }

    public r.b c() {
        return this.f74001b;
    }

    public Boolean d() {
        return this.f74004e;
    }

    public b0.a e() {
        return this.f74002c;
    }

    public l0<?> f() {
        return this.f74003d;
    }

    protected h(Map<Class<?>, Object> map, r.b bVar, b0.a aVar, l0<?> l0Var, Boolean bool, Boolean bool2) {
        this.f74000a = map;
        this.f74001b = bVar;
        this.f74002c = aVar;
        this.f74003d = l0Var;
        this.f74004e = bool;
        this.f74005f = bool2;
    }
}
