package cv;

import cv.h;

/* JADX INFO: compiled from: LLRBRedValueNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class i<K, V> extends j<K, V> {
    i(K k11, V v11) {
        super(k11, v11, g.b(), g.b());
    }

    @Override // cv.h
    public boolean e() {
        return true;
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
        return new i(k11, v11, hVar, hVar2);
    }

    @Override // cv.j
    protected h.a l() {
        return h.a.RED;
    }

    @Override // cv.h
    public int size() {
        return a().size() + 1 + c().size();
    }

    i(K k11, V v11, h<K, V> hVar, h<K, V> hVar2) {
        super(k11, v11, hVar, hVar2);
    }
}
