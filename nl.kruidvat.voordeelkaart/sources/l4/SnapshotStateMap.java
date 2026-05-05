package l4;

import c4.f;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: renamed from: l4.w, reason: from toString */
/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0007\n\u0002\u0010\u001f\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001,B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\r\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u000f\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u0006J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\u00020\u00132\u0014\u0010'\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010\u001eJ\u0017\u0010+\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00028\u0001H\u0000¢\u0006\u0004\b+\u0010\u001bR$\u00100\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R,\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R \u00109\u001a\b\u0012\u0004\u0012\u00028\u0000018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b8\u00106R \u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010@R&\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078@X\u0080\u0004¢\u0006\f\u0012\u0004\bF\u0010\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Ll4/w;", "K", "V", "Ll4/i0;", "", "<init>", "()V", "Ll4/w$a;", "", "currentModification", "Lc4/f;", "newMap", "", "c", "(Ll4/w$a;ILc4/f;)Z", "d", "(Ll4/w$a;Lc4/f;)I", "Ll4/k0;", "value", "Ll30/j0;", "Q", "(Ll4/k0;)V", "", "n", "()Ljava/util/Map;", "key", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "", "toString", "()Ljava/lang/String;", "clear", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "from", "putAll", "(Ljava/util/Map;)V", "remove", "m", "a", "Ll4/k0;", "C", "()Ll4/k0;", "firstStateRecord", "", "", "b", "Ljava/util/Set;", "e", "()Ljava/util/Set;", "entries", "f", "keys", "", "Ljava/util/Collection;", "l", "()Ljava/util/Collection;", "values", "j", "()I", "size", "g", "modification", "h", "()Ll4/w$a;", "getReadable$runtime$annotations", "readable", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SnapshotStateMap<K, V> implements i0, Map<K, V>, a40.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private k0 firstStateRecord;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Set<Map.Entry<K, V>> entries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Set<K> keys;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Collection<V> values;

    /* JADX INFO: renamed from: l4.w$a */
    /* JADX INFO: compiled from: SnapshotStateMap.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B)\b\u0000\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00032\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001e\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Ll4/w$a;", "K", "V", "Ll4/k0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Lc4/f;", "map", "<init>", "(JLc4/f;)V", "value", "Ll30/j0;", "c", "(Ll4/k0;)V", "d", "()Ll4/k0;", "e", "(J)Ll4/k0;", "Lc4/f;", "j", "()Lc4/f;", "l", "(Lc4/f;)V", "", "I", "k", "()I", "m", "(I)V", "modification", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<K, V> extends k0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private c4.f<K, ? extends V> map;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int modification;

        public a(long j11, c4.f<K, ? extends V> fVar) {
            super(j11);
            this.map = fVar;
        }

        @Override // l4.k0
        public void c(k0 value) {
            kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) value;
            synchronized (x.f45887a) {
                this.map = aVar.map;
                this.modification = aVar.modification;
                l30.j0 j0Var = l30.j0.f45804a;
            }
        }

        @Override // l4.k0
        public k0 d() {
            return new a(androidx.compose.runtime.snapshots.j.K().getSnapshotId(), this.map);
        }

        @Override // l4.k0
        public k0 e(long snapshotId) {
            return new a(snapshotId, this.map);
        }

        public final c4.f<K, V> j() {
            return this.map;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getModification() {
            return this.modification;
        }

        public final void l(c4.f<K, ? extends V> fVar) {
            this.map = fVar;
        }

        public final void m(int i11) {
            this.modification = i11;
        }
    }

    public SnapshotStateMap() {
        c4.f fVarA = c4.a.a();
        androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.j.K();
        a aVar = new a(gVarK.getSnapshotId(), fVarA);
        if (!(gVarK instanceof androidx.compose.runtime.snapshots.a)) {
            aVar.h(new a(h.c(1), fVarA));
        }
        this.firstStateRecord = aVar;
        this.entries = new m(this);
        this.keys = new n(this);
        this.values = new p(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c(a<K, V> aVar, int i11, c4.f<K, ? extends V> fVar) {
        boolean z11;
        synchronized (x.f45887a) {
            if (aVar.getModification() == i11) {
                aVar.l(fVar);
                z11 = true;
                aVar.m(aVar.getModification() + 1);
            } else {
                z11 = false;
            }
        }
        return z11;
    }

    private final int d(a<K, V> aVar, c4.f<K, ? extends V> fVar) {
        int modification;
        synchronized (x.f45887a) {
            aVar.l(fVar);
            modification = aVar.getModification();
            aVar.m(modification + 1);
        }
        return modification;
    }

    @Override // l4.i0
    /* JADX INFO: renamed from: C, reason: from getter */
    public k0 getFirstStateRecord() {
        return this.firstStateRecord;
    }

    @Override // l4.i0
    public void Q(k0 value) {
        kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.firstStateRecord = (a) value;
    }

    @Override // java.util.Map
    public void clear() {
        androidx.compose.runtime.snapshots.g gVarC;
        k0 firstStateRecord = getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) androidx.compose.runtime.snapshots.j.I((a) firstStateRecord);
        aVar.j();
        c4.f<K, ? extends V> fVarA = c4.a.a();
        if (fVarA != aVar.j()) {
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                d((a) androidx.compose.runtime.snapshots.j.n0(aVar2, this, gVarC), fVarA);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return h().j().containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return h().j().containsValue(value);
    }

    public Set<Map.Entry<K, V>> e() {
        return this.entries;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return e();
    }

    public Set<K> f() {
        return this.keys;
    }

    public final int g() {
        return h().getModification();
    }

    @Override // java.util.Map
    public V get(Object key) {
        return h().j().get(key);
    }

    public final a<K, V> h() {
        k0 firstStateRecord = getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) androidx.compose.runtime.snapshots.j.c0((a) firstStateRecord, this);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return h().j().isEmpty();
    }

    public int j() {
        return h().j().size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return f();
    }

    public Collection<V> l() {
        return this.values;
    }

    public final boolean m(V value) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.s.e(((Map.Entry) next).getValue(), value)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    public final Map<K, V> n() {
        return h().j();
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        c4.f<K, V> fVarJ;
        int modification;
        V vPut;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zC;
        do {
            synchronized (x.f45887a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) androidx.compose.runtime.snapshots.j.I((a) firstStateRecord);
                fVarJ = aVar.j();
                modification = aVar.getModification();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(fVarJ);
            f.a<K, V> aVarBuilder2 = fVarJ.builder2();
            vPut = aVarBuilder2.put(key, value);
            c4.f<K, V> fVarBuild2 = aVarBuilder2.build2();
            if (kotlin.jvm.internal.s.e(fVarBuild2, fVarJ)) {
                break;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zC = c((a) androidx.compose.runtime.snapshots.j.n0(aVar2, this, gVarC), modification, fVarBuild2);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zC);
        return vPut;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        c4.f<K, V> fVarJ;
        int modification;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zC;
        do {
            synchronized (x.f45887a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) androidx.compose.runtime.snapshots.j.I((a) firstStateRecord);
                fVarJ = aVar.j();
                modification = aVar.getModification();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(fVarJ);
            f.a<K, V> aVarBuilder2 = fVarJ.builder2();
            aVarBuilder2.putAll(from);
            c4.f<K, V> fVarBuild2 = aVarBuilder2.build2();
            if (kotlin.jvm.internal.s.e(fVarBuild2, fVarJ)) {
                return;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zC = c((a) androidx.compose.runtime.snapshots.j.n0(aVar2, this, gVarC), modification, fVarBuild2);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zC);
    }

    @Override // java.util.Map
    public V remove(Object key) {
        c4.f<K, V> fVarJ;
        int modification;
        V vRemove;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zC;
        do {
            synchronized (x.f45887a) {
                k0 firstStateRecord = getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) androidx.compose.runtime.snapshots.j.I((a) firstStateRecord);
                fVarJ = aVar.j();
                modification = aVar.getModification();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(fVarJ);
            f.a<K, V> aVarBuilder2 = fVarJ.builder2();
            vRemove = aVarBuilder2.remove(key);
            c4.f<K, V> fVarBuild2 = aVarBuilder2.build2();
            if (kotlin.jvm.internal.s.e(fVarBuild2, fVarJ)) {
                break;
            }
            k0 firstStateRecord2 = getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zC = c((a) androidx.compose.runtime.snapshots.j.n0(aVar2, this, gVarC), modification, fVarBuild2);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, this);
        } while (!zC);
        return vRemove;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return j();
    }

    public String toString() {
        k0 firstStateRecord = getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) androidx.compose.runtime.snapshots.j.I((a) firstStateRecord)).j() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return l();
    }
}
