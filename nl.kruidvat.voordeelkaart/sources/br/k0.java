package br;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
abstract class k0 implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Set f10872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Map f10873b;

    k0() {
    }

    @Override // br.u1
    public final Set b() {
        Set set = this.f10872a;
        if (set != null) {
            return set;
        }
        Set setD = d();
        this.f10872a = setD;
        return setD;
    }

    abstract Map c();

    abstract Set d();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u1) {
            return k().equals(((u1) obj).k());
        }
        return false;
    }

    public final int hashCode() {
        return k().hashCode();
    }

    @Override // br.u1
    public final Map k() {
        Map map = this.f10873b;
        if (map != null) {
            return map;
        }
        Map mapC = c();
        this.f10873b = mapC;
        return mapC;
    }

    public final String toString() {
        return k().toString();
    }
}
