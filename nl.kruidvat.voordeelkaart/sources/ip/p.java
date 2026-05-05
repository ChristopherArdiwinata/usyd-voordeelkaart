package ip;

import java.io.Serializable;
import java.util.Map;
import java.util.function.BiConsumer;
import jp.c;

/* JADX INFO: compiled from: LRUMap.java */
/* JADX INFO: loaded from: classes4.dex */
public class p<K, V> implements r<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f39946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f39947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final transient jp.c<K, V> f39948c;

    public p(int i11, int i12) {
        this.f39946a = i11;
        this.f39947b = i12;
        this.f39948c = new c.C0600c().c(i11).d(i12).b(4).a();
    }

    public void a(BiConsumer<K, V> biConsumer) {
        for (Map.Entry<K, V> entry : this.f39948c.entrySet()) {
            biConsumer.accept(entry.getKey(), entry.getValue());
        }
    }

    public V b(K k11, V v11) {
        return this.f39948c.put(k11, v11);
    }

    public int c() {
        return this.f39948c.size();
    }

    @Override // ip.r
    public V get(Object obj) {
        return this.f39948c.get(obj);
    }

    @Override // ip.r
    public V putIfAbsent(K k11, V v11) {
        return this.f39948c.putIfAbsent(k11, v11);
    }
}
