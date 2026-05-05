package d50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends b<q40.c> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e0 javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        kotlin.jvm.internal.s.i(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    private final List<String> B(y50.g<?> gVar) {
        if (!(gVar instanceof y50.b)) {
            return gVar instanceof y50.k ? kotlin.collections.u.e(((y50.k) gVar).c().d()) : kotlin.collections.u.n();
        }
        List<? extends y50.g<?>> listB = ((y50.b) gVar).b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList, B((y50.g) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d50.b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Iterable<q40.c> m(q40.c cVar) {
        q40.h annotations;
        kotlin.jvm.internal.s.i(cVar, "<this>");
        p40.e eVarL = a60.e.l(cVar);
        return (eVarL == null || (annotations = eVarL.getAnnotations()) == null) ? kotlin.collections.u.n() : annotations;
    }

    @Override // d50.b
    public boolean o() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d50.b
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<String> c(q40.c cVar, boolean z11) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        Map<t50.f, y50.g<?>> mapA = cVar.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<t50.f, y50.g<?>> entry : mapA.entrySet()) {
            kotlin.collections.u.D(arrayList, (!z11 || kotlin.jvm.internal.s.e(entry.getKey(), j0.f23132c)) ? B(entry.getValue()) : kotlin.collections.u.n());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d50.b
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public t50.c k(q40.c cVar) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        return cVar.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d50.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object l(q40.c cVar) {
        kotlin.jvm.internal.s.i(cVar, "<this>");
        p40.e eVarL = a60.e.l(cVar);
        kotlin.jvm.internal.s.f(eVarL);
        return eVarL;
    }
}
