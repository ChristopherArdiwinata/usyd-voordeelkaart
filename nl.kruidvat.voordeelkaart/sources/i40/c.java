package i40;

import com.adyen.threeds2.R;
import g40.p;
import g40.q;
import j40.f0;
import j40.i3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\"\"\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lg40/p;", "Lg40/d;", "b", "(Lg40/p;)Lg40/d;", "getJvmErasure$annotations", "(Lg40/p;)V", "jvmErasure", "Lg40/e;", "a", "(Lg40/e;)Lg40/d;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final g40.d<?> a(g40.e eVar) {
        Object obj;
        g40.d<?> dVarB;
        s.i(eVar, "<this>");
        if (eVar instanceof g40.d) {
            return (g40.d) eVar;
        }
        if (!(eVar instanceof q)) {
            throw new i3("Cannot calculate JVM erasure for type: " + eVar);
        }
        List<p> upperBounds = ((q) eVar).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            g40.e eVarD = ((p) next).getClassifier();
            f0 f0Var = eVarD instanceof f0 ? (f0) eVarD : null;
            if (f0Var != null && f0Var.Z() != y40.b.INTERFACE && f0Var.Z() != y40.b.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        p pVar = (p) obj;
        if (pVar == null) {
            pVar = (p) u.u0(upperBounds);
        }
        return (pVar == null || (dVarB = b(pVar)) == null) ? o0.c(Object.class) : dVarB;
    }

    public static final g40.d<?> b(p pVar) {
        g40.d<?> dVarA;
        s.i(pVar, "<this>");
        g40.e eVarD = pVar.getClassifier();
        if (eVarD != null && (dVarA = a(eVarD)) != null) {
            return dVarA;
        }
        throw new i3("Cannot calculate JVM erasure for type: " + pVar);
    }
}
