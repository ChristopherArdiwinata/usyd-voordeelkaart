package k70;

import com.adyen.threeds2.R;
import f70.x2;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lp30/h;", "context", "", "g", "(Lp30/h;)Ljava/lang/Object;", "countOrElement", "i", "(Lp30/h;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", "Ll30/j0;", "f", "(Lp30/h;Ljava/lang/Object;)V", "Lk70/e0;", "a", "Lk70/e0;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lp30/h$b;", "b", "Lz30/p;", "countAll", "Lf70/x2;", "c", "findOne", "Lk70/r0;", "d", "updateState", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f43397a = new e0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z30.p<Object, h.b, Object> f43398b = new z30.p() { // from class: k70.i0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return l0.d(obj, (h.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z30.p<x2<?>, h.b, x2<?>> f43399c = new z30.p() { // from class: k70.j0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return l0.e((x2) obj, (h.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z30.p<r0, h.b, r0> f43400d = new z30.p() { // from class: k70.k0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return l0.h((r0) obj, (h.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, h.b bVar) {
        if (!(bVar instanceof x2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2<?> e(x2<?> x2Var, h.b bVar) {
        if (x2Var != null) {
            return x2Var;
        }
        if (bVar instanceof x2) {
            return (x2) bVar;
        }
        return null;
    }

    public static final void f(p30.h hVar, Object obj) {
        if (obj == f43397a) {
            return;
        }
        if (obj instanceof r0) {
            ((r0) obj).b(hVar);
            return;
        }
        Object objFold = hVar.fold(null, f43399c);
        kotlin.jvm.internal.s.g(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((x2) objFold).r0(hVar, obj);
    }

    public static final Object g(p30.h hVar) {
        Object objFold = hVar.fold(0, f43398b);
        kotlin.jvm.internal.s.f(objFold);
        return objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 h(r0 r0Var, h.b bVar) {
        if (bVar instanceof x2) {
            x2<?> x2Var = (x2) bVar;
            r0Var.a(x2Var, x2Var.C0(r0Var.context));
        }
        return r0Var;
    }

    public static final Object i(p30.h hVar, Object obj) {
        if (obj == null) {
            obj = g(hVar);
        }
        if (obj == 0) {
            return f43397a;
        }
        if (obj instanceof Integer) {
            return hVar.fold(new r0(hVar, ((Number) obj).intValue()), f43400d);
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((x2) obj).C0(hVar);
    }
}
