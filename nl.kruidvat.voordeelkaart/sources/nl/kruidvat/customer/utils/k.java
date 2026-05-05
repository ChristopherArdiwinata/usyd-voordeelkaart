package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l4.SnapshotStateList;

/* JADX INFO: compiled from: ComposableSnapshotUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u00028\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "T", "", "elements", "Ll4/u;", "d", "([Ljava/lang/Object;Lz3/q;I)Ll4/u;", "Lk4/v;", "f", "()Lk4/v;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final <T> SnapshotStateList<T> d(final T[] elements, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(elements, "elements");
        if (C3804c0.m()) {
            C3804c0.q(670703930, i11, -1, "nl.kruidvat.customer.utils.rememberMutableStateListOf (ComposableSnapshotUtils.kt:9)");
        }
        Object[] objArr = new Object[0];
        k4.v vVarF = f();
        boolean zG = interfaceC3901q.G(elements);
        Object objE = interfaceC3901q.E();
        if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: nl.kruidvat.customer.utils.h
                @Override // z30.a
                public final Object invoke() {
                    return k.e(elements);
                }
            };
            interfaceC3901q.w(objE);
        }
        SnapshotStateList<T> snapshotStateList = (SnapshotStateList) k4.d.e(objArr, vVarF, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return snapshotStateList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapshotStateList e(Object[] objArr) {
        return C3837g5.s(kotlin.collections.n.i1(objArr));
    }

    private static final <T> k4.v<SnapshotStateList<T>, Object> f() {
        return k4.b.b(new z30.p() { // from class: nl.kruidvat.customer.utils.i
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return k.g((k4.z) obj, (SnapshotStateList) obj2);
            }
        }, new z30.l() { // from class: nl.kruidvat.customer.utils.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k.h((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(k4.z listSaver, SnapshotStateList stateList) {
        kotlin.jvm.internal.s.i(listSaver, "$this$listSaver");
        kotlin.jvm.internal.s.i(stateList, "stateList");
        return stateList.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapshotStateList h(List it) {
        kotlin.jvm.internal.s.i(it, "it");
        return C3837g5.s(it);
    }
}
