package ro;

import java.io.IOException;

/* JADX INFO: compiled from: JsonSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o<T> {

    /* JADX INFO: compiled from: JsonSerializer.java */
    public static abstract class a extends o<Object> {
    }

    public Class<T> c() {
        return null;
    }

    public boolean d(a0 a0Var, T t11) {
        return t11 == null;
    }

    public boolean e() {
        return false;
    }

    public abstract void f(T t11, com.fasterxml.jackson.core.e eVar, a0 a0Var) throws IOException;

    /* JADX WARN: Multi-variable type inference failed */
    public void g(T t11, com.fasterxml.jackson.core.e eVar, a0 a0Var, bp.h hVar) throws IOException {
        Class clsC = c();
        if (clsC == null) {
            clsC = t11.getClass();
        }
        a0Var.p(clsC, String.format("Type id handling not implemented for type %s (by serializer of type %s)", clsC.getName(), getClass().getName()));
    }

    public boolean i() {
        return false;
    }

    public o<T> h(ip.s sVar) {
        return this;
    }
}
