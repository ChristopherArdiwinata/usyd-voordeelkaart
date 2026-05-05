package l4;

import c4.f;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l4.SnapshotStateMap;

/* JADX INFO: compiled from: SnapshotStateMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Ll4/p;", "K", "V", "Ll4/o;", "Ll4/w;", "map", "<init>", "(Ll4/w;)V", "element", "", "d", "(Ljava/lang/Object;)Ljava/lang/Void;", "", "elements", "f", "(Ljava/util/Collection;)Ljava/lang/Void;", "Ll4/h0;", "g", "()Ll4/h0;", "", "remove", "(Ljava/lang/Object;)Z", "removeAll", "(Ljava/util/Collection;)Z", "retainAll", "contains", "containsAll", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class p<K, V> extends o<K, V, V> {
    public p(SnapshotStateMap<K, V> snapshotStateMap) {
        super(snapshotStateMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) d(obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) f(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object element) {
        return b().containsValue(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> elements) {
        Collection<?> collection = elements;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!b().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    public Void d(V element) {
        x.b();
        throw new KotlinNothingValueException();
    }

    public Void f(Collection<? extends V> elements) {
        x.b();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public h0<K, V> iterator() {
        return new h0<>(b(), ((c4.d) b().h().j().entrySet()).iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object element) {
        return b().m(element);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> elements) {
        c4.f<K, V> fVarJ;
        int modification;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zC;
        Set setP1 = kotlin.collections.u.p1(elements);
        SnapshotStateMap<K, V> snapshotStateMapB = b();
        boolean z11 = false;
        do {
            synchronized (x.f45887a) {
                k0 firstStateRecord = snapshotStateMapB.getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                SnapshotStateMap.a aVar = (SnapshotStateMap.a) androidx.compose.runtime.snapshots.j.I((SnapshotStateMap.a) firstStateRecord);
                fVarJ = aVar.j();
                modification = aVar.getModification();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(fVarJ);
            f.a<K, V> aVarBuilder2 = fVarJ.builder2();
            for (Map.Entry<K, V> entry : snapshotStateMapB.entrySet()) {
                if (setP1.contains(entry.getValue())) {
                    aVarBuilder2.remove(entry.getKey());
                    z11 = true;
                }
            }
            l30.j0 j0Var2 = l30.j0.f45804a;
            c4.f<K, V> fVarBuild2 = aVarBuilder2.build2();
            if (kotlin.jvm.internal.s.e(fVarBuild2, fVarJ)) {
                break;
            }
            k0 firstStateRecord2 = snapshotStateMapB.getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            SnapshotStateMap.a aVar2 = (SnapshotStateMap.a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zC = snapshotStateMapB.c((SnapshotStateMap.a) androidx.compose.runtime.snapshots.j.n0(aVar2, snapshotStateMapB, gVarC), modification, fVarBuild2);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, snapshotStateMapB);
        } while (!zC);
        return z11;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> elements) {
        c4.f<K, V> fVarJ;
        int modification;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zC;
        Set setP1 = kotlin.collections.u.p1(elements);
        SnapshotStateMap<K, V> snapshotStateMapB = b();
        boolean z11 = false;
        do {
            synchronized (x.f45887a) {
                k0 firstStateRecord = snapshotStateMapB.getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                SnapshotStateMap.a aVar = (SnapshotStateMap.a) androidx.compose.runtime.snapshots.j.I((SnapshotStateMap.a) firstStateRecord);
                fVarJ = aVar.j();
                modification = aVar.getModification();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(fVarJ);
            f.a<K, V> aVarBuilder2 = fVarJ.builder2();
            for (Map.Entry<K, V> entry : snapshotStateMapB.entrySet()) {
                if (!setP1.contains(entry.getValue())) {
                    aVarBuilder2.remove(entry.getKey());
                    z11 = true;
                }
            }
            l30.j0 j0Var2 = l30.j0.f45804a;
            c4.f<K, V> fVarBuild2 = aVarBuilder2.build2();
            if (kotlin.jvm.internal.s.e(fVarBuild2, fVarJ)) {
                break;
            }
            k0 firstStateRecord2 = snapshotStateMapB.getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            SnapshotStateMap.a aVar2 = (SnapshotStateMap.a) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zC = snapshotStateMapB.c((SnapshotStateMap.a) androidx.compose.runtime.snapshots.j.n0(aVar2, snapshotStateMapB, gVarC), modification, fVarBuild2);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, snapshotStateMapB);
        } while (!zC);
        return z11;
    }
}
