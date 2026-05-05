package c70;

import a70.g;
import com.adyen.threeds2.R;
import e70.DeltaCounter;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: PersistentHashMapBuilder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0014\u0010\u0015\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R@\u0010&\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\nR$\u0010,\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020'8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+RB\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010;\u001a\u0004\u0018\u00018\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010A\u001a\u00020 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\"\"\u0004\b?\u0010@R*\u0010C\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020 8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010=\u001a\u0004\b5\u0010\"\"\u0004\bB\u0010@R&\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010E0D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010FR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00010I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010J¨\u0006L"}, d2 = {"Lc70/f;", "K", "V", "La70/g$a;", "Lkotlin/collections/i;", "Lc70/d;", "map", "<init>", "(Lc70/d;)V", "f", "()Lc70/d;", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "Ll30/j0;", "putAll", "(Ljava/util/Map;)V", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "clear", "()V", "", "other", "equals", "", "hashCode", "()I", "a", "Lc70/d;", "g", "builtMap", "Le70/f;", "b", "Le70/f;", "l", "()Le70/f;", "ownership", "Lc70/t;", "c", "Lc70/t;", "j", "()Lc70/t;", "n", "(Lc70/t;)V", "node", "d", "Ljava/lang/Object;", "getOperationResult$kotlinx_collections_immutable", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "operationResult", "e", "I", "h", "m", "(I)V", "modCount", "p", "size", "", "", "()Ljava/util/Set;", "entries", "keys", "", "()Ljava/util/Collection;", "values", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f<K, V> extends kotlin.collections.i<K, V> implements g.a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c70.d<K, V> builtMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e70.f ownership;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private t<K, V> node;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private V operationResult;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int modCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: compiled from: PersistentHashMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f12490a = new a();

        a() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v11, Object obj) {
            return Boolean.valueOf(kotlin.jvm.internal.s.e(v11, obj));
        }
    }

    /* JADX INFO: compiled from: PersistentHashMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12491a = new b();

        b() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v11, Object obj) {
            return Boolean.valueOf(kotlin.jvm.internal.s.e(v11, obj));
        }
    }

    /* JADX INFO: compiled from: PersistentHashMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f12492a = new c();

        c() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v11, d70.a<? extends Object> b11) {
            kotlin.jvm.internal.s.i(b11, "b");
            return Boolean.valueOf(kotlin.jvm.internal.s.e(v11, b11.e()));
        }
    }

    /* JADX INFO: compiled from: PersistentHashMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.p<V, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f12493a = new d();

        d() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v11, d70.a<? extends Object> b11) {
            kotlin.jvm.internal.s.i(b11, "b");
            return Boolean.valueOf(kotlin.jvm.internal.s.e(v11, b11.e()));
        }
    }

    public f(c70.d<K, V> map) {
        kotlin.jvm.internal.s.i(map, "map");
        this.builtMap = map;
        this.ownership = new e70.f();
        this.node = map.r();
        this.size = map.size();
    }

    @Override // kotlin.collections.i
    public Set<Map.Entry<K, V>> b() {
        return new h(this);
    }

    @Override // kotlin.collections.i
    public Set<K> c() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        t tVarA = t.INSTANCE.a();
        kotlin.jvm.internal.s.g(tVarA, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        n(tVarA);
        p(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.node.g(key != null ? key.hashCode() : 0, key, 0);
    }

    @Override // kotlin.collections.i
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.i
    public Collection<V> e() {
        return new l(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Map)) {
            return false;
        }
        Map<?, ?> map = (Map) other;
        if (size() != map.size()) {
            return false;
        }
        return map instanceof c70.d ? this.node.k(((c70.d) other).r(), a.f12490a) : map instanceof f ? this.node.k(((f) other).node, b.f12491a) : map instanceof d70.c ? this.node.k(((d70.c) other).q().r(), c.f12492a) : map instanceof d70.d ? this.node.k(((d70.d) other).g().node, d.f12493a) : e70.e.f25040a.b(this, map);
    }

    @Override // a70.g.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c70.d<K, V> build() {
        c70.d<K, V> dVar = this.builtMap;
        if (dVar != null) {
            return dVar;
        }
        c70.d<K, V> dVar2 = new c70.d<>(this.node, size());
        this.builtMap = dVar2;
        this.ownership = new e70.f();
        return dVar2;
    }

    public final c70.d<K, V> g() {
        return this.builtMap;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        return this.node.l(key != null ? key.hashCode() : 0, key, 0);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getModCount() {
        return this.modCount;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return e70.e.f25040a.c(this);
    }

    public final t<K, V> j() {
        return this.node;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final e70.f getOwnership() {
        return this.ownership;
    }

    public final void m(int i11) {
        this.modCount = i11;
    }

    public final void n(t<K, V> value) {
        kotlin.jvm.internal.s.i(value, "value");
        if (value != this.node) {
            this.node = value;
            this.builtMap = null;
        }
    }

    public final void o(V v11) {
        this.operationResult = v11;
    }

    public void p(int i11) {
        this.size = i11;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        this.operationResult = null;
        n(this.node.y(key != null ? key.hashCode() : 0, key, value, 0, this));
        return this.operationResult;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        kotlin.jvm.internal.s.i(from, "from");
        if (from.isEmpty()) {
            return;
        }
        c70.d<K, V> dVarBuild = from instanceof c70.d ? (c70.d) from : null;
        if (dVarBuild == null) {
            f fVar = from instanceof f ? (f) from : null;
            dVarBuild = fVar != null ? fVar.build() : null;
        }
        if (dVarBuild == null) {
            super.putAll(from);
            return;
        }
        DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
        int size = size();
        t<K, V> tVar = this.node;
        t<K, V> tVarR = dVarBuild.r();
        kotlin.jvm.internal.s.g(tVarR, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        n(tVar.z(tVarR, 0, deltaCounter, this));
        int size2 = (dVarBuild.size() + size) - deltaCounter.getCount();
        if (size != size2) {
            p(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        this.operationResult = null;
        t tVarB = this.node.B(key != null ? key.hashCode() : 0, key, 0, this);
        if (tVarB == null) {
            tVarB = t.INSTANCE.a();
            kotlin.jvm.internal.s.g(tVarB, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        n(tVarB);
        return this.operationResult;
    }

    @Override // java.util.Map
    public final boolean remove(Object key, Object value) {
        int size = size();
        t tVarC = this.node.C(key != null ? key.hashCode() : 0, key, value, 0, this);
        if (tVarC == null) {
            tVarC = t.INSTANCE.a();
            kotlin.jvm.internal.s.g(tVarC, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        n(tVarC);
        return size != size();
    }
}
