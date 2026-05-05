package jn;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a<f<?>, Object> f42419b = new fo.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(@NonNull f<T> fVar, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        fVar.g(obj, messageDigest);
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        for (int i11 = 0; i11 < this.f42419b.getSize(); i11++) {
            f(this.f42419b.g(i11), this.f42419b.l(i11), messageDigest);
        }
    }

    public <T> T c(@NonNull f<T> fVar) {
        return this.f42419b.containsKey(fVar) ? (T) this.f42419b.get(fVar) : fVar.c();
    }

    public void d(@NonNull g gVar) {
        this.f42419b.h(gVar.f42419b);
    }

    @NonNull
    public <T> g e(@NonNull f<T> fVar, @NonNull T t11) {
        this.f42419b.put(fVar, t11);
        return this;
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f42419b.equals(((g) obj).f42419b);
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        return this.f42419b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f42419b + '}';
    }
}
