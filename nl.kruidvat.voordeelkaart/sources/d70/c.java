package d70;

import a70.g;
import com.adyen.threeds2.R;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PersistentOrderedMap.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u00018B5\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\u0010\u001b\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R,\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010%R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0010R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u0001048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Ld70/c;", "K", "V", "Lkotlin/collections/f;", "La70/g;", "", "firstKey", "lastKey", "Lc70/d;", "Ld70/a;", "hashMap", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Lc70/d;)V", "La70/e;", "", "o", "()La70/e;", "", "e", "()Ljava/util/Set;", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "m", "putAll", "(Ljava/util/Map;)La70/g;", "La70/g$a;", "builder", "()La70/g$a;", "other", "equals", "", "hashCode", "()I", "b", "Ljava/lang/Object;", "p", "()Ljava/lang/Object;", "c", "s", "d", "Lc70/d;", "q", "()Lc70/d;", "g", "size", "r", "keys", "La70/b;", "t", "()La70/b;", "values", "a", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c<K, V> extends kotlin.collections.f<K, V> implements a70.g<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f23363f;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object firstKey;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lastKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c70.d<K, a<V>> hashMap;

    /* JADX INFO: renamed from: d70.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentOrderedMap.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ld70/c$a;", "", "<init>", "()V", "K", "V", "Ld70/c;", "a", "()Ld70/c;", "", "EMPTY", "Ld70/c;", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <K, V> c<K, V> a() {
            c<K, V> cVar = c.f23363f;
            s.g(cVar, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
            return cVar;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PersistentOrderedMap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.p<a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23367a = new b();

        b() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a<V> a11, a<? extends Object> b11) {
            s.i(a11, "a");
            s.i(b11, "b");
            return Boolean.valueOf(s.e(a11.e(), b11.e()));
        }
    }

    /* JADX INFO: renamed from: d70.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PersistentOrderedMap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0325c implements z30.p<a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0325c f23368a = new C0325c();

        C0325c() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a<V> a11, a<? extends Object> b11) {
            s.i(a11, "a");
            s.i(b11, "b");
            return Boolean.valueOf(s.e(a11.e(), b11.e()));
        }
    }

    /* JADX INFO: compiled from: PersistentOrderedMap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.p<a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f23369a = new d();

        d() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a<V> a11, Object obj) {
            s.i(a11, "a");
            return Boolean.valueOf(s.e(a11.e(), obj));
        }
    }

    /* JADX INFO: compiled from: PersistentOrderedMap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.p<a<V>, ?, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f23370a = new e();

        e() {
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a<V> a11, Object obj) {
            s.i(a11, "a");
            return Boolean.valueOf(s.e(a11.e(), obj));
        }
    }

    static {
        e70.c cVar = e70.c.f25038a;
        f23363f = new c(cVar, cVar, c70.d.INSTANCE.a());
    }

    public c(Object obj, Object obj2, c70.d<K, a<V>> hashMap) {
        s.i(hashMap, "hashMap");
        this.firstKey = obj;
        this.lastKey = obj2;
        this.hashMap = hashMap;
    }

    private final a70.e<Map.Entry<K, V>> o() {
        return new l(this);
    }

    @Override // a70.g
    public g.a<K, V> builder() {
        return new d70.d(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.hashMap.containsKey(key);
    }

    @Override // kotlin.collections.f
    public final Set<Map.Entry<K, V>> e() {
        return o();
    }

    @Override // kotlin.collections.f, java.util.Map
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Map)) {
            return false;
        }
        Map map = (Map) other;
        if (size() != map.size()) {
            return false;
        }
        return map instanceof c ? this.hashMap.r().k(((c) other).hashMap.r(), b.f23367a) : map instanceof d70.d ? this.hashMap.r().k(((d70.d) other).g().j(), C0325c.f23368a) : map instanceof c70.d ? this.hashMap.r().k(((c70.d) other).r(), d.f23369a) : map instanceof c70.f ? this.hashMap.r().k(((c70.f) other).j(), e.f23370a) : super.equals(other);
    }

    @Override // kotlin.collections.f
    /* JADX INFO: renamed from: g */
    public int getSize() {
        return this.hashMap.size();
    }

    @Override // java.util.Map
    public V get(Object key) {
        a<V> aVar = this.hashMap.get(key);
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    @Override // kotlin.collections.f, java.util.Map
    public int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Object getFirstKey() {
        return this.firstKey;
    }

    @Override // java.util.Map, a70.g
    public a70.g<K, V> putAll(Map<? extends K, ? extends V> m11) {
        s.i(m11, "m");
        if (m11.isEmpty()) {
            return this;
        }
        s.g(this, "null cannot be cast to non-null type kotlinx.collections.immutable.PersistentMap<K of kotlinx.collections.immutable.ExtensionsKt.mutate, V of kotlinx.collections.immutable.ExtensionsKt.mutate>");
        g.a<K, V> aVarBuilder = builder();
        aVarBuilder.putAll(m11);
        return aVarBuilder.build();
    }

    public final c70.d<K, a<V>> q() {
        return this.hashMap;
    }

    @Override // kotlin.collections.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a70.e<K> f() {
        return new n(this);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Object getLastKey() {
        return this.lastKey;
    }

    @Override // kotlin.collections.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public a70.b<V> h() {
        return new q(this);
    }
}
