package k50;

/* JADX INFO: compiled from: javaLoading.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p {
    private static final boolean a(r rVar) {
        t50.c cVarE;
        b0 b0Var = (b0) kotlin.collections.u.V0(rVar.i());
        x type = b0Var != null ? b0Var.getType() : null;
        j jVar = type instanceof j ? (j) type : null;
        if (jVar == null) {
            return false;
        }
        i iVarD = jVar.d();
        return (iVarD instanceof g) && (cVarE = ((g) iVarD).e()) != null && kotlin.jvm.internal.s.e(cVarE.a(), "java.lang.Object");
    }

    private static final boolean b(r rVar) {
        String strB = rVar.getName().b();
        int iHashCode = strB.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode == -1295482945) {
                if (strB.equals("equals")) {
                    return a(rVar);
                }
                return false;
            }
            if (iHashCode != 147696667 || !strB.equals("hashCode")) {
                return false;
            }
        } else if (!strB.equals("toString")) {
            return false;
        }
        return rVar.i().isEmpty();
    }

    public static final boolean c(q qVar) {
        kotlin.jvm.internal.s.i(qVar, "<this>");
        return qVar.N().I() && (qVar instanceof r) && b((r) qVar);
    }
}
