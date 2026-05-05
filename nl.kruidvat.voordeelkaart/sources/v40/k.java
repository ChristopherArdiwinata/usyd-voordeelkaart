package v40;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public static final g a(Annotation[] annotationArr, t50.c fqName) {
        Annotation annotation;
        kotlin.jvm.internal.s.i(annotationArr, "<this>");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        int length = annotationArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i11];
            if (kotlin.jvm.internal.s.e(f.e(y30.a.b(y30.a.a(annotation))).a(), fqName)) {
                break;
            }
            i11++;
        }
        if (annotation != null) {
            return new g(annotation);
        }
        return null;
    }

    public static final List<g> b(Annotation[] annotationArr) {
        kotlin.jvm.internal.s.i(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new g(annotation));
        }
        return arrayList;
    }
}
