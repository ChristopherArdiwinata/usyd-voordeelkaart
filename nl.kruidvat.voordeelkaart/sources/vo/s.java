package vo;

import io.k0;
import io.o0;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: ObjectIdReader.java */
/* JADX INFO: loaded from: classes4.dex */
public class s implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.k f81463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ro.w f81464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k0<?> f81465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o0 f81466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.l<Object> f81467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final uo.u f81468f;

    protected s(ro.k kVar, ro.w wVar, k0<?> k0Var, ro.l<?> lVar, uo.u uVar, o0 o0Var) {
        this.f81463a = kVar;
        this.f81464b = wVar;
        this.f81465c = k0Var;
        this.f81466d = o0Var;
        this.f81467e = lVar;
        this.f81468f = uVar;
    }

    public static s a(ro.k kVar, ro.w wVar, k0<?> k0Var, ro.l<?> lVar, uo.u uVar, o0 o0Var) {
        return new s(kVar, wVar, k0Var, lVar, uVar, o0Var);
    }

    public ro.l<Object> b() {
        return this.f81467e;
    }

    public ro.k c() {
        return this.f81463a;
    }

    public boolean d(String str, com.fasterxml.jackson.core.g gVar) {
        return this.f81465c.e(str, gVar);
    }

    public boolean e() {
        return this.f81465c.g();
    }

    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return this.f81467e.e(gVar, gVar2);
    }
}
