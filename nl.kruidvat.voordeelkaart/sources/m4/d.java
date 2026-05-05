package m4;

import androidx.compose.runtime.snapshots.g;
import b4.f;
import c4.e;
import com.adyen.threeds2.R;
import f2.h1;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import l30.j0;
import l30.s;
import l30.z;
import l4.i0;
import z30.l;

/* JADX INFO: compiled from: SnapshotObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aq\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\r0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u0016\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0010\u0010 \u0012\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lc4/e;", "Lm4/b;", "Landroidx/compose/runtime/snapshots/g;", "parent", "", "readonly", "Lkotlin/Function1;", "", "Ll30/j0;", "readObserver", "writeObserver", "Ll30/s;", "Lm4/a;", "", "f", "(Lc4/e;Landroidx/compose/runtime/snapshots/g;ZLz30/l;Lz30/l;)Ll30/s;", "a", "b", "g", "(Lz30/l;Lz30/l;)Lz30/l;", "result", "observerMap", "c", "(Lc4/e;Landroidx/compose/runtime/snapshots/g;Landroidx/compose/runtime/snapshots/g;Ljava/util/Map;)V", "snapshot", "e", "(Landroidx/compose/runtime/snapshots/g;)V", "Lf2/h1;", "Ll4/i0;", "changes", "d", "(Landroidx/compose/runtime/snapshots/g;Lf2/h1;)V", "Lc4/e;", "getObservers$annotations", "()V", "observers", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e<? extends b> f49192a;

    public static final void c(e<? extends b> eVar, g gVar, g gVar2, Map<b, a> map) {
        int size = eVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = eVar.get(i11);
            bVar.c(gVar2, gVar, map != null ? map.get(bVar) : null);
        }
    }

    public static final void d(g gVar, h1<i0> h1Var) {
        Set<? extends Object> setD;
        e<? extends b> eVar = f49192a;
        if (eVar == null || eVar.isEmpty()) {
            return;
        }
        if (h1Var == null || (setD = f.a(h1Var)) == null) {
            setD = a1.d();
        }
        int size = eVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            eVar.get(i11).b(gVar, setD);
        }
    }

    public static final void e(g gVar) {
        e<? extends b> eVar = f49192a;
        if (eVar != null) {
            int size = eVar.size();
            for (int i11 = 0; i11 < size; i11++) {
                eVar.get(i11).d(gVar);
            }
        }
    }

    public static final s<a, Map<b, a>> f(e<? extends b> eVar, g gVar, boolean z11, l<Object, j0> lVar, l<Object, j0> lVar2) {
        int size = eVar.size();
        LinkedHashMap linkedHashMap = null;
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = eVar.get(i11);
            a aVarA = bVar.a(gVar, z11);
            if (aVarA != null) {
                lVar = g(aVarA.a(), lVar);
                lVar2 = g(aVarA.b(), lVar2);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(bVar, aVarA);
            }
        }
        return z.a(new a(lVar, lVar2), linkedHashMap);
    }

    private static final l<Object, j0> g(final l<Object, j0> lVar, final l<Object, j0> lVar2) {
        return (lVar == null || lVar2 == null) ? lVar == null ? lVar2 : lVar : new l() { // from class: m4.c
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d.h(lVar, lVar2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(l lVar, l lVar2, Object obj) {
        lVar.invoke(obj);
        lVar2.invoke(obj);
        return j0.f45804a;
    }
}
