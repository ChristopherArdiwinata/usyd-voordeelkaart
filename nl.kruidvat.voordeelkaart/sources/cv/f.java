package cv;

import cv.h;

/* JADX INFO: compiled from: LLRBBlackValueNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class f<K, V> extends j<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22795e;

    f(K k11, V v11, h<K, V> hVar, h<K, V> hVar2) {
        super(k11, v11, hVar, hVar2);
        this.f22795e = -1;
    }

    @Override // cv.h
    public boolean e() {
        return false;
    }

    @Override // cv.j
    protected j<K, V> j(K k11, V v11, h<K, V> hVar, h<K, V> hVar2) {
        if (k11 == null) {
            k11 = getKey();
        }
        if (v11 == null) {
            v11 = getValue();
        }
        if (hVar == null) {
            hVar = a();
        }
        if (hVar2 == null) {
            hVar2 = c();
        }
        return new f(k11, v11, hVar, hVar2);
    }

    @Override // cv.j
    protected h.a l() {
        return h.a.BLACK;
    }

    @Override // cv.j
    void s(h<K, V> hVar) {
        if (this.f22795e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        super.s(hVar);
    }

    @Override // cv.h
    public int size() {
        if (this.f22795e == -1) {
            this.f22795e = a().size() + 1 + c().size();
        }
        return this.f22795e;
    }
}
