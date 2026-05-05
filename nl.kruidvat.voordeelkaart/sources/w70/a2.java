package w70;

import com.adyen.threeds2.R;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t*\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, d2 = {"Lu70/f;", "", "", "a", "(Lu70/f;)Ljava/util/Set;", "", "", "b", "(Ljava/util/List;)[Lu70/f;", "Lg40/d;", "", "f", "(Lg40/d;)Ljava/lang/Void;", "d", "(Lg40/d;)Ljava/lang/String;", "className", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Lg40/p;", "", "c", "(Lg40/p;)Lg40/d;", "Lg40/r;", "g", "(Lg40/r;)Lg40/p;", "[Lu70/f;", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u70.f[] f83260a = new u70.f[0];

    public static final Set<String> a(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        if (fVar instanceof n) {
            return ((n) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.getElementsCount());
        int elementsCount = fVar.getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            hashSet.add(fVar.e(i11));
        }
        return hashSet;
    }

    public static final u70.f[] b(List<? extends u70.f> list) {
        u70.f[] fVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (fVarArr = (u70.f[]) list.toArray(new u70.f[0])) == null) ? f83260a : fVarArr;
    }

    public static final g40.d<Object> c(g40.p pVar) {
        kotlin.jvm.internal.s.i(pVar, "<this>");
        g40.e eVarD = pVar.d();
        if (eVarD instanceof g40.d) {
            return (g40.d) eVarD;
        }
        if (!(eVarD instanceof g40.q)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + eVarD);
        }
        throw new IllegalArgumentException("Captured type parameter " + eVarD + " from generic non-reified function. Such functionality cannot be supported because " + eVarD + " is erased, either specify serializer explicitly or make calling function inline with reified " + eVarD + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static final String d(g40.d<?> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        String strU = dVar.u();
        if (strU == null) {
            strU = "<local class name not available>";
        }
        return e(strU);
    }

    public static final String e(String className) {
        kotlin.jvm.internal.s.i(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    public static final Void f(g40.d<?> dVar) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        throw new SerializationException(d(dVar));
    }

    public static final g40.p g(g40.r rVar) {
        kotlin.jvm.internal.s.i(rVar, "<this>");
        g40.p pVarC = rVar.c();
        if (pVarC != null) {
            return pVarC;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + rVar.c()).toString());
    }
}
