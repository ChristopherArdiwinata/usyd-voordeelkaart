package d70;

import a70.g;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010'\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001a8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R,\u00100\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010+0*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u001fR&\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000103028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00028\u0000028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u00104R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Ld70/d;", "K", "V", "Lkotlin/collections/i;", "La70/g$a;", "Ld70/c;", "map", "<init>", "(Ld70/c;)V", "La70/g;", "build", "()La70/g;", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Ll30/j0;", "clear", "()V", "", "other", "equals", "", "hashCode", "()I", "a", "Ld70/c;", "builtMap", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "firstKey", "c", "lastKey", "Lc70/f;", "Ld70/a;", "d", "Lc70/f;", "g", "()Lc70/f;", "hashMapBuilder", "size", "", "", "()Ljava/util/Set;", "entries", "keys", "", "e", "()Ljava/util/Collection;", "values", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d<K, V> extends kotlin.collections.i<K, V> implements g.a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private d70.c<K, V> builtMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object firstKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object lastKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c70.f<K, d70.a<V>> hashMapBuilder;

    /* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.p<d70.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23375a = new a();

        a() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(d70.a<V> a11, d70.a<? extends Object> b11) {
            s.i(a11, "a");
            s.i(b11, "b");
            return Boolean.valueOf(s.e(a11.e(), b11.e()));
        }
    }

    /* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.p<d70.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23376a = new b();

        b() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(d70.a<V> a11, d70.a<? extends Object> b11) {
            s.i(a11, "a");
            s.i(b11, "b");
            return Boolean.valueOf(s.e(a11.e(), b11.e()));
        }
    }

    /* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.p<d70.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f23377a = new c();

        c() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(d70.a<V> a11, Object obj) {
            s.i(a11, "a");
            return Boolean.valueOf(s.e(a11.e(), obj));
        }
    }

    /* JADX INFO: renamed from: d70.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PersistentOrderedMapBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0326d implements z30.p<d70.a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0326d f23378a = new C0326d();

        C0326d() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(d70.a<V> a11, Object obj) {
            s.i(a11, "a");
            return Boolean.valueOf(s.e(a11.e(), obj));
        }
    }

    public d(d70.c<K, V> map) {
        s.i(map, "map");
        this.builtMap = map;
        this.firstKey = map.getFirstKey();
        this.lastKey = map.getLastKey();
        this.hashMapBuilder = map.q().builder();
    }

    @Override // kotlin.collections.i
    public Set<Map.Entry<K, V>> b() {
        return new e(this);
    }

    @Override // a70.g.a
    public a70.g<K, V> build() {
        d70.c<K, V> cVar = this.builtMap;
        if (cVar != null) {
            e70.a.a(this.hashMapBuilder.g() != null);
            e70.a.a(this.firstKey == cVar.getFirstKey());
            e70.a.a(this.lastKey == cVar.getLastKey());
            return cVar;
        }
        e70.a.a(this.hashMapBuilder.g() == null);
        d70.c<K, V> cVar2 = new d70.c<>(this.firstKey, this.lastKey, this.hashMapBuilder.build());
        this.builtMap = cVar2;
        return cVar2;
    }

    @Override // kotlin.collections.i
    public Set<K> c() {
        return new g(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (!this.hashMapBuilder.isEmpty()) {
            this.builtMap = null;
        }
        this.hashMapBuilder.clear();
        e70.c cVar = e70.c.f25038a;
        this.firstKey = cVar;
        this.lastKey = cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.hashMapBuilder.containsKey(key);
    }

    @Override // kotlin.collections.i
    /* JADX INFO: renamed from: d */
    public int getSize() {
        return this.hashMapBuilder.size();
    }

    @Override // kotlin.collections.i
    public Collection<V> e() {
        return new j(this);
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
        return map instanceof d70.c ? this.hashMapBuilder.j().k(((d70.c) other).q().r(), a.f23375a) : map instanceof d ? this.hashMapBuilder.j().k(((d) other).hashMapBuilder.j(), b.f23376a) : map instanceof c70.d ? this.hashMapBuilder.j().k(((c70.d) other).r(), c.f23377a) : map instanceof c70.f ? this.hashMapBuilder.j().k(((c70.f) other).j(), C0326d.f23378a) : e70.e.f25040a.b(this, map);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Object getFirstKey() {
        return this.firstKey;
    }

    public final c70.f<K, d70.a<V>> g() {
        return this.hashMapBuilder;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        d70.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return e70.e.f25040a.c(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        d70.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar != null) {
            if (aVar.e() == value) {
                return value;
            }
            this.builtMap = null;
            this.hashMapBuilder.put(key, aVar.h(value));
            return aVar.e();
        }
        this.builtMap = null;
        if (isEmpty()) {
            this.firstKey = key;
            this.lastKey = key;
            this.hashMapBuilder.put(key, new d70.a<>(value));
        } else {
            Object obj = this.lastKey;
            d70.a<V> aVar2 = this.hashMapBuilder.get(obj);
            s.f(aVar2);
            e70.a.a(!r2.a());
            this.hashMapBuilder.put((K) obj, aVar2.f(key));
            this.hashMapBuilder.put(key, new d70.a<>(value, obj));
            this.lastKey = key;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        d70.a<V> aVarRemove = this.hashMapBuilder.remove(key);
        if (aVarRemove == null) {
            return null;
        }
        this.builtMap = null;
        if (aVarRemove.b()) {
            d70.a<V> aVar = this.hashMapBuilder.get(aVarRemove.getPrevious());
            s.f(aVar);
            this.hashMapBuilder.put((K) aVarRemove.getPrevious(), aVar.f(aVarRemove.getNext()));
        } else {
            this.firstKey = aVarRemove.getNext();
        }
        if (aVarRemove.a()) {
            d70.a<V> aVar2 = this.hashMapBuilder.get(aVarRemove.getNext());
            s.f(aVar2);
            this.hashMapBuilder.put((K) aVarRemove.getNext(), aVar2.g(aVarRemove.getPrevious()));
        } else {
            this.lastKey = aVarRemove.getPrevious();
        }
        return aVarRemove.e();
    }

    @Override // java.util.Map
    public final boolean remove(Object key, Object value) {
        d70.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar == null || !s.e(aVar.e(), value)) {
            return false;
        }
        remove(key);
        return true;
    }
}
