package ao;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends a<i> {
    @NonNull
    public static i v0(@NonNull Class<?> cls) {
        return new i().d(cls);
    }

    @NonNull
    public static i w0(@NonNull ln.a aVar) {
        return new i().e(aVar);
    }

    @NonNull
    public static i x0(@NonNull jn.e eVar) {
        return new i().j0(eVar);
    }

    @Override // ao.a
    public boolean equals(Object obj) {
        return (obj instanceof i) && super.equals(obj);
    }

    @Override // ao.a
    public int hashCode() {
        return super.hashCode();
    }
}
