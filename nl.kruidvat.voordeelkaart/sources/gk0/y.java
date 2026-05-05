package gk0;

import gk0.r;
import java.util.Objects;
import ve0.b0;
import ve0.d0;
import ve0.e0;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes6.dex */
public final class y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ve0.d0 f32724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f32725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f32726c;

    private y(ve0.d0 d0Var, T t11, e0 e0Var) {
        this.f32724a = d0Var;
        this.f32725b = t11;
        this.f32726c = e0Var;
    }

    public static <T> y<T> c(int i11, e0 e0Var) {
        Objects.requireNonNull(e0Var, "body == null");
        if (i11 >= 400) {
            return d(e0Var, new d0.a().b(new r.c(e0Var.getF80721c(), e0Var.getF80722d())).g(i11).m("Response.error()").p(ve0.a0.HTTP_1_1).r(new b0.a().k("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 400: " + i11);
    }

    public static <T> y<T> d(e0 e0Var, ve0.d0 d0Var) {
        Objects.requireNonNull(e0Var, "body == null");
        Objects.requireNonNull(d0Var, "rawResponse == null");
        if (d0Var.x0()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new y<>(d0Var, null, e0Var);
    }

    public static <T> y<T> j(int i11, T t11) {
        if (i11 >= 200 && i11 < 300) {
            return l(t11, new d0.a().g(i11).m("Response.success()").p(ve0.a0.HTTP_1_1).r(new b0.a().k("http://localhost/").b()).c());
        }
        throw new IllegalArgumentException("code < 200 or >= 300: " + i11);
    }

    public static <T> y<T> k(T t11) {
        return l(t11, new d0.a().g(200).m("OK").p(ve0.a0.HTTP_1_1).r(new b0.a().k("http://localhost/").b()).c());
    }

    public static <T> y<T> l(T t11, ve0.d0 d0Var) {
        Objects.requireNonNull(d0Var, "rawResponse == null");
        if (d0Var.x0()) {
            return new y<>(d0Var, t11, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f32725b;
    }

    public int b() {
        return this.f32724a.getCode();
    }

    public e0 e() {
        return this.f32726c;
    }

    public ve0.u f() {
        return this.f32724a.getHeaders();
    }

    public boolean g() {
        return this.f32724a.x0();
    }

    public String h() {
        return this.f32724a.getMessage();
    }

    public ve0.d0 i() {
        return this.f32724a;
    }

    public String toString() {
        return this.f32724a.toString();
    }
}
