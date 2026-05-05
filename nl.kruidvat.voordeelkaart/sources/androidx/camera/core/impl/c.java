package androidx.camera.core.impl;

import androidx.camera.core.impl.k;

/* JADX INFO: compiled from: AutoValue_Config_Option.java */
/* JADX INFO: loaded from: classes.dex */
final class c<T> extends k.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f3905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3906c;

    c(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f3904a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f3905b = cls;
        this.f3906c = obj;
    }

    @Override // androidx.camera.core.impl.k.a
    public String c() {
        return this.f3904a;
    }

    @Override // androidx.camera.core.impl.k.a
    public Object d() {
        return this.f3906c;
    }

    @Override // androidx.camera.core.impl.k.a
    public Class<T> e() {
        return this.f3905b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k.a) {
            k.a aVar = (k.a) obj;
            if (this.f3904a.equals(aVar.c()) && this.f3905b.equals(aVar.e()) && ((obj2 = this.f3906c) != null ? obj2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f3904a.hashCode() ^ 1000003) * 1000003) ^ this.f3905b.hashCode()) * 1000003;
        Object obj = this.f3906c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f3904a + ", valueClass=" + this.f3905b + ", token=" + this.f3906c + "}";
    }
}
