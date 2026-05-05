package rn;

import androidx.annotation.NonNull;
import fo.k;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes3.dex */
public class b<T> implements ln.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f66086a;

    public b(@NonNull T t11) {
        this.f66086a = (T) k.e(t11);
    }

    @Override // ln.c
    public final int a() {
        return 1;
    }

    @Override // ln.c
    @NonNull
    public Class<T> d() {
        return (Class<T>) this.f66086a.getClass();
    }

    @Override // ln.c
    @NonNull
    public final T get() {
        return this.f66086a;
    }

    @Override // ln.c
    public void b() {
    }
}
