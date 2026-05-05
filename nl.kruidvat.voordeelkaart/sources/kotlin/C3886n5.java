package kotlin;

import com.adyen.threeds2.R;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.n;
import l4.SnapshotStateList;
import l4.SnapshotStateMap;

/* JADX INFO: renamed from: z3.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnapshotState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n\"\u00028\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"T", "value", "Lz3/f5;", "policy", "Lz3/i2;", "d", "(Ljava/lang/Object;Lz3/f5;)Lz3/i2;", "Ll4/u;", "a", "()Ll4/u;", "", "elements", "b", "([Ljava/lang/Object;)Ll4/u;", "", "g", "(Ljava/util/Collection;)Ll4/u;", "K", "V", "Ll4/w;", "c", "()Ll4/w;", "newValue", "Lz3/t5;", "f", "(Ljava/lang/Object;Lz3/q;I)Lz3/t5;", "runtime"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/compose/runtime/SnapshotStateKt")
final /* synthetic */ class C3886n5 {
    public static final <T> SnapshotStateList<T> a() {
        return new SnapshotStateList<>();
    }

    public static final <T> SnapshotStateList<T> b(T... tArr) {
        SnapshotStateList<T> uVar = new SnapshotStateList<>();
        uVar.addAll(n.i1(tArr));
        return uVar;
    }

    public static final <K, V> SnapshotStateMap<K, V> c() {
        return new SnapshotStateMap<>();
    }

    public static final <T> InterfaceC3848i2<T> d(T t11, InterfaceC3830f5<T> interfaceC3830f5) {
        return C3893o5.a(t11, interfaceC3830f5);
    }

    public static /* synthetic */ InterfaceC3848i2 e(Object obj, InterfaceC3830f5 interfaceC3830f5, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            interfaceC3830f5 = C3837g5.r();
        }
        return C3837g5.i(obj, interfaceC3830f5);
    }

    public static final <T> InterfaceC3928t5<T> f(T t11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1058319986, i11, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:340)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = e(t11, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        interfaceC3848i2.setValue(t11);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3848i2;
    }

    public static final <T> SnapshotStateList<T> g(Collection<? extends T> collection) {
        SnapshotStateList<T> uVar = new SnapshotStateList<>();
        uVar.addAll(collection);
        return uVar;
    }
}
