package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: compiled from: AdaptedFunctionReference.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements n, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f45098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f45099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f45100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f45101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f45104g;

    public a(int i11, Object obj, Class cls, String str, String str2, int i12) {
        this.f45098a = obj;
        this.f45099b = cls;
        this.f45100c = str;
        this.f45101d = str2;
        this.f45102e = (i12 & 1) == 1;
        this.f45103f = i11;
        this.f45104g = i12 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45102e == aVar.f45102e && this.f45103f == aVar.f45103f && this.f45104g == aVar.f45104g && s.e(this.f45098a, aVar.f45098a) && s.e(this.f45099b, aVar.f45099b) && this.f45100c.equals(aVar.f45100c) && this.f45101d.equals(aVar.f45101d);
    }

    @Override // kotlin.jvm.internal.n
    public int getArity() {
        return this.f45103f;
    }

    public int hashCode() {
        Object obj = this.f45098a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f45099b;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f45100c.hashCode()) * 31) + this.f45101d.hashCode()) * 31) + (this.f45102e ? 1231 : 1237)) * 31) + this.f45103f) * 31) + this.f45104g;
    }

    public String toString() {
        return o0.j(this);
    }
}
