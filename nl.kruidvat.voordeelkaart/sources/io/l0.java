package io;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ObjectIdGenerators.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0<T> extends k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Class<?> f39835a;

    protected l0(Class<?> cls) {
        this.f39835a = cls;
    }

    @Override // io.k0
    public boolean a(k0<?> k0Var) {
        return k0Var.getClass() == getClass() && k0Var.d() == this.f39835a;
    }

    @Override // io.k0
    public Class<?> d() {
        return this.f39835a;
    }
}
