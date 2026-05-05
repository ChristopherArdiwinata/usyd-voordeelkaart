package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes4.dex */
final class a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a1 f18712c = new a1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, e1<?>> f18714b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f1 f18713a = new h0();

    private a1() {
    }

    public static a1 a() {
        return f18712c;
    }

    public e1<?> b(Class<?> cls, e1<?> e1Var) {
        z.b(cls, "messageType");
        z.b(e1Var, "schema");
        return this.f18714b.putIfAbsent(cls, e1Var);
    }

    public <T> e1<T> c(Class<T> cls) {
        z.b(cls, "messageType");
        e1<T> e1VarCreateSchema = (e1) this.f18714b.get(cls);
        if (e1VarCreateSchema == null) {
            e1VarCreateSchema = this.f18713a.createSchema(cls);
            e1<T> e1Var = (e1<T>) b(cls, e1VarCreateSchema);
            if (e1Var != null) {
                return e1Var;
            }
        }
        return e1VarCreateSchema;
    }

    public <T> e1<T> d(T t11) {
        return c(t11.getClass());
    }
}
