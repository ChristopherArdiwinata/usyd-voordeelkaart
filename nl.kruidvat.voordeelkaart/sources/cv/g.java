package cv;

import cv.h;
import java.util.Comparator;

/* JADX INFO: compiled from: LLRBEmptyNode.java */
/* JADX INFO: loaded from: classes4.dex */
public class g<K, V> implements h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f22796a = new g();

    private g() {
    }

    public static <K, V> g<K, V> b() {
        return f22796a;
    }

    @Override // cv.h
    public boolean e() {
        return false;
    }

    @Override // cv.h
    public h<K, V> f(K k11, V v11, Comparator<K> comparator) {
        return new i(k11, v11);
    }

    @Override // cv.h
    public K getKey() {
        return null;
    }

    @Override // cv.h
    public V getValue() {
        return null;
    }

    @Override // cv.h
    public boolean isEmpty() {
        return true;
    }

    @Override // cv.h
    public int size() {
        return 0;
    }

    @Override // cv.h
    public h<K, V> a() {
        return this;
    }

    @Override // cv.h
    public h<K, V> c() {
        return this;
    }

    @Override // cv.h
    public h<K, V> h() {
        return this;
    }

    @Override // cv.h
    public h<K, V> g(K k11, Comparator<K> comparator) {
        return this;
    }

    @Override // cv.h
    public h<K, V> d(K k11, V v11, h.a aVar, h<K, V> hVar, h<K, V> hVar2) {
        return this;
    }
}
