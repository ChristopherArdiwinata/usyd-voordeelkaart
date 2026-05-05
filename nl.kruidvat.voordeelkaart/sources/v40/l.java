package v40;

import java.util.ArrayList;
import java.util.List;
import v40.h;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends h implements k50.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f80081c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t50.f fVar, Object[] values) {
        super(fVar, null);
        kotlin.jvm.internal.s.i(values, "values");
        this.f80081c = values;
    }

    @Override // k50.e
    public List<h> getElements() {
        Object[] objArr = this.f80081c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            h.a aVar = h.f80075b;
            kotlin.jvm.internal.s.f(obj);
            arrayList.add(aVar.a(obj, null));
        }
        return arrayList;
    }
}
