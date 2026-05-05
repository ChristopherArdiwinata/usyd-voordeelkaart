package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes4.dex */
final class h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h1 f20328c = new h1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, m1<?>> f20330b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1 f20329a = new m0();

    private h1() {
    }

    public static h1 a() {
        return f20328c;
    }

    public m1<?> b(Class<?> cls, m1<?> m1Var) {
        b0.b(cls, "messageType");
        b0.b(m1Var, "schema");
        return this.f20330b.putIfAbsent(cls, m1Var);
    }

    public <T> m1<T> c(Class<T> cls) {
        b0.b(cls, "messageType");
        m1<T> m1VarCreateSchema = (m1) this.f20330b.get(cls);
        if (m1VarCreateSchema == null) {
            m1VarCreateSchema = this.f20329a.createSchema(cls);
            m1<T> m1Var = (m1<T>) b(cls, m1VarCreateSchema);
            if (m1Var != null) {
                return m1Var;
            }
        }
        return m1VarCreateSchema;
    }

    public <T> m1<T> d(T t11) {
        return c(t11.getClass());
    }
}
