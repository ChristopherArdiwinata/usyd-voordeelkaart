package yw;

/* JADX INFO: compiled from: InstanceFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<Object> f91228b = new c<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f91229a;

    private c(T t11) {
        this.f91229a = t11;
    }

    public static <T> b<T> a(T t11) {
        return new c(d.c(t11, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public T get() {
        return this.f91229a;
    }
}
