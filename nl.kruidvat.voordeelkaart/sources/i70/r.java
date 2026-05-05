package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\f\u0010\r\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u001c\u0010\u0006\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\"$\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"*\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"T", "Li70/g;", "e", "(Li70/g;)Li70/g;", "Lkotlin/Function2;", "", "areEquivalent", "f", "(Li70/g;Lz30/p;)Li70/g;", "K", "Lkotlin/Function1;", "keySelector", "g", "(Li70/g;Lz30/l;)Li70/g;", "", "h", "(Li70/g;Lz30/l;Lz30/p;)Li70/g;", "a", "Lz30/l;", "defaultKeySelector", "b", "Lz30/p;", "defaultAreEquivalent", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z30.l<Object, Object> f36956a = new z30.l() { // from class: i70.p
        @Override // z30.l
        public final Object invoke(Object obj) {
            return r.d(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.p<Object, Object, Boolean> f36957b = new z30.p() { // from class: i70.q
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(r.c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return kotlin.jvm.internal.s.e(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> g<T> e(g<? extends T> gVar) {
        return gVar instanceof p0 ? gVar : h(gVar, f36956a, f36957b);
    }

    public static final <T> g<T> f(g<? extends T> gVar, z30.p<? super T, ? super T, Boolean> pVar) {
        z30.l<Object, Object> lVar = f36956a;
        kotlin.jvm.internal.s.g(pVar, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        return h(gVar, lVar, (z30.p) kotlin.jvm.internal.u0.f(pVar, 2));
    }

    public static final <T, K> g<T> g(g<? extends T> gVar, z30.l<? super T, ? extends K> lVar) {
        return h(gVar, lVar, f36957b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> g<T> h(g<? extends T> gVar, z30.l<? super T, ? extends Object> lVar, z30.p<Object, Object, Boolean> pVar) {
        if (gVar instanceof e) {
            e eVar = (e) gVar;
            if (eVar.keySelector == lVar && eVar.areEquivalent == pVar) {
                return gVar;
            }
        }
        return new e(gVar, lVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }
}
