package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lf70/o0;", "Lp30/h;", "context", "j", "(Lf70/o0;Lp30/h;)Lp30/h;", "addedContext", "k", "(Lp30/h;Lp30/h;)Lp30/h;", "", "h", "(Lp30/h;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(Lp30/h;Lp30/h;Z)Lp30/h;", "Lkotlin/coroutines/Continuation;", "", "oldValue", "Lf70/e3;", "m", "(Lkotlin/coroutines/Continuation;Lp30/h;Ljava/lang/Object;)Lf70/e3;", "Lkotlin/coroutines/jvm/internal/e;", "l", "(Lkotlin/coroutines/jvm/internal/e;)Lf70/e3;", "", "g", "(Lp30/h;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final p30.h d(p30.h hVar, p30.h hVar2, final boolean z11) {
        boolean zH = h(hVar);
        boolean zH2 = h(hVar2);
        if (!zH && !zH2) {
            return hVar.plus(hVar2);
        }
        final kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        n0Var.f45123a = hVar2;
        p30.i iVar = p30.i.f60821a;
        p30.h hVar3 = (p30.h) hVar.fold(iVar, new z30.p() { // from class: f70.g0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return i0.e(n0Var, z11, (p30.h) obj, (h.b) obj2);
            }
        });
        if (zH2) {
            n0Var.f45123a = ((p30.h) n0Var.f45123a).fold(iVar, new z30.p() { // from class: f70.h0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i0.f((p30.h) obj, (h.b) obj2);
                }
            });
        }
        return hVar3.plus((p30.h) n0Var.f45123a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, p30.h] */
    public static final p30.h e(kotlin.jvm.internal.n0 n0Var, boolean z11, p30.h hVar, h.b bVar) {
        if (!(bVar instanceof e0)) {
            return hVar.plus(bVar);
        }
        h.b bVar2 = ((p30.h) n0Var.f45123a).get(bVar.getKey());
        if (bVar2 == null) {
            return hVar.plus(z11 ? ((e0) bVar).p0() : (e0) bVar);
        }
        n0Var.f45123a = ((p30.h) n0Var.f45123a).minusKey(bVar.getKey());
        return hVar.plus(((e0) bVar).n0(bVar2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p30.h f(p30.h hVar, h.b bVar) {
        return bVar instanceof e0 ? hVar.plus(((e0) bVar).p0()) : hVar.plus(bVar);
    }

    public static final String g(p30.h hVar) {
        return null;
    }

    private static final boolean h(p30.h hVar) {
        return ((Boolean) hVar.fold(Boolean.FALSE, new z30.p() { // from class: f70.f0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(i0.i(((Boolean) obj).booleanValue(), (h.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z11, h.b bVar) {
        return z11 || (bVar instanceof e0);
    }

    public static final p30.h j(o0 o0Var, p30.h hVar) {
        p30.h hVarD = d(o0Var.getCoroutineContext(), hVar, true);
        return (hVarD == e1.a() || hVarD.get(p30.e.INSTANCE) != null) ? hVarD : hVarD.plus(e1.a());
    }

    public static final p30.h k(p30.h hVar, p30.h hVar2) {
        return !h(hVar2) ? hVar.plus(hVar2) : d(hVar, hVar2, false);
    }

    public static final e3<?> l(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof a1) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof e3) {
                return (e3) eVar;
            }
        }
        return null;
    }

    public static final e3<?> m(Continuation<?> continuation, p30.h hVar, Object obj) {
        if (!(continuation instanceof kotlin.coroutines.jvm.internal.e) || hVar.get(f3.f27489a) == null) {
            return null;
        }
        e3<?> e3VarL = l((kotlin.coroutines.jvm.internal.e) continuation);
        if (e3VarL != null) {
            e3VarL.j1(hVar, obj);
        }
        return e3VarL;
    }
}
