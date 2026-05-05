package l4;

import c4.e;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a9\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\u000e\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0014\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001a\"\u0018\u0010#\u001a\u00060 j\u0002`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"\"$\u0010&\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"0\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018@X\u0080\u0004¢\u0006\f\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"T", "Ll4/u;", "Lkotlin/Function1;", "", "", "block", "k", "(Ll4/u;Lz30/l;)Z", "Ll4/d0;", "", "currentModification", "Lc4/e;", "newList", "structural", "f", "(Ll4/d0;ILc4/e;Z)Z", "list", "Ll4/k0;", "l", "(Ll4/u;Lc4/e;)Ll4/k0;", "size", "init", "a", "(ILz30/l;)Ll4/u;", "", "j", "()Ljava/lang/Void;", "index", "Ll30/j0;", "m", "(II)V", "i", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "sync", "h", "(Ll4/u;)I", "structure", "g", "(Ll4/u;)Ll4/d0;", "getReadable$annotations", "(Ll4/u;)V", "readable", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f45880a = new Object();

    public static final <T> SnapshotStateList<T> a(int i11, z30.l<? super Integer, ? extends T> lVar) {
        if (i11 == 0) {
            return new SnapshotStateList<>();
        }
        e.a aVarBuilder = c4.a.b().builder();
        for (int i12 = 0; i12 < i11; i12++) {
            aVarBuilder.add(lVar.invoke(Integer.valueOf(i12)));
        }
        return new SnapshotStateList<>(aVarBuilder.build());
    }

    public static final <T> boolean f(d0<T> d0Var, int i11, c4.e<? extends T> eVar, boolean z11) {
        boolean z12;
        synchronized (f45880a) {
            try {
                if (d0Var.getModification() == i11) {
                    d0Var.m(eVar);
                    z12 = true;
                    if (z11) {
                        d0Var.o(d0Var.getStructuralChange() + 1);
                    }
                    d0Var.n(d0Var.getModification() + 1);
                } else {
                    z12 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    public static final <T> d0<T> g(SnapshotStateList<T> snapshotStateList) {
        k0 firstStateRecord = snapshotStateList.getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (d0) androidx.compose.runtime.snapshots.j.c0((d0) firstStateRecord, snapshotStateList);
    }

    public static final <T> int h(SnapshotStateList<T> snapshotStateList) {
        k0 firstStateRecord = snapshotStateList.getFirstStateRecord();
        kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord)).getStructuralChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void j() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final <T> boolean k(SnapshotStateList<T> snapshotStateList, z30.l<? super List<T>, Boolean> lVar) {
        int iK;
        c4.e<T> eVarJ;
        Boolean boolInvoke;
        androidx.compose.runtime.snapshots.g gVarC;
        boolean zF;
        do {
            synchronized (f45880a) {
                k0 firstStateRecord = snapshotStateList.getFirstStateRecord();
                kotlin.jvm.internal.s.g(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                d0 d0Var = (d0) androidx.compose.runtime.snapshots.j.I((d0) firstStateRecord);
                iK = d0Var.getModification();
                eVarJ = d0Var.j();
                l30.j0 j0Var = l30.j0.f45804a;
            }
            kotlin.jvm.internal.s.f(eVarJ);
            e.a<T> aVarBuilder = eVarJ.builder();
            boolInvoke = lVar.invoke(aVarBuilder);
            c4.e<T> eVarBuild = aVarBuilder.build();
            if (kotlin.jvm.internal.s.e(eVarBuild, eVarJ)) {
                break;
            }
            k0 firstStateRecord2 = snapshotStateList.getFirstStateRecord();
            kotlin.jvm.internal.s.g(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            d0 d0Var2 = (d0) firstStateRecord2;
            synchronized (androidx.compose.runtime.snapshots.j.M()) {
                gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                zF = f((d0) androidx.compose.runtime.snapshots.j.n0(d0Var2, snapshotStateList, gVarC), iK, eVarBuild, true);
            }
            androidx.compose.runtime.snapshots.j.V(gVarC, snapshotStateList);
        } while (!zF);
        return boolInvoke.booleanValue();
    }

    public static final <T> k0 l(SnapshotStateList<T> snapshotStateList, c4.e<? extends T> eVar) {
        androidx.compose.runtime.snapshots.g gVarK = androidx.compose.runtime.snapshots.j.K();
        d0 d0Var = new d0(gVarK.getSnapshotId(), eVar);
        if (!(gVarK instanceof androidx.compose.runtime.snapshots.a)) {
            d0Var.h(new d0(h.c(1), eVar));
        }
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(int i11, int i12) {
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException("index (" + i11 + ") is out of bound of [0, " + i12 + ')');
        }
    }
}
