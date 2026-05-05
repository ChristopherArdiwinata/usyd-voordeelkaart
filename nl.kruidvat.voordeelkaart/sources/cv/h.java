package cv;

import java.util.Comparator;

/* JADX INFO: compiled from: LLRBNode.java */
/* JADX INFO: loaded from: classes4.dex */
public interface h<K, V> {

    /* JADX INFO: compiled from: LLRBNode.java */
    public enum a {
        RED,
        BLACK
    }

    h<K, V> a();

    h<K, V> c();

    h<K, V> d(K k11, V v11, a aVar, h<K, V> hVar, h<K, V> hVar2);

    boolean e();

    h<K, V> f(K k11, V v11, Comparator<K> comparator);

    h<K, V> g(K k11, Comparator<K> comparator);

    K getKey();

    V getValue();

    h<K, V> h();

    boolean isEmpty();

    int size();
}
