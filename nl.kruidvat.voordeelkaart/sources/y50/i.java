package y50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.t0;
import p40.h0;

/* JADX INFO: compiled from: ConstantValueFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f90023a = new i();

    private i() {
    }

    private final b c(List<?> list, h0 h0Var, m40.m mVar) {
        List listK1 = kotlin.collections.u.k1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listK1.iterator();
        while (it.hasNext()) {
            g gVarF = f(this, it.next(), null, 2, null);
            if (gVarF != null) {
                arrayList.add(gVarF);
            }
        }
        if (h0Var == null) {
            return new b(arrayList, new h(mVar));
        }
        e1 e1VarP = h0Var.f().P(mVar);
        kotlin.jvm.internal.s.h(e1VarP, "getPrimitiveArrayKotlinType(...)");
        return new a0(arrayList, e1VarP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 d(m40.m mVar, h0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        e1 e1VarP = it.f().P(mVar);
        kotlin.jvm.internal.s.h(e1VarP, "getPrimitiveArrayKotlinType(...)");
        return e1VarP;
    }

    public static /* synthetic */ g f(i iVar, Object obj, h0 h0Var, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            h0Var = null;
        }
        return iVar.e(obj, h0Var);
    }

    public final b b(List<? extends g<?>> value, t0 type) {
        kotlin.jvm.internal.s.i(value, "value");
        kotlin.jvm.internal.s.i(type, "type");
        return new a0(value, type);
    }

    public final g<?> e(Object obj, h0 h0Var) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new x(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new u(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new y((String) obj);
        }
        if (obj instanceof byte[]) {
            return c(kotlin.collections.n.c1((byte[]) obj), h0Var, m40.m.BYTE);
        }
        if (obj instanceof short[]) {
            return c(kotlin.collections.n.j1((short[]) obj), h0Var, m40.m.SHORT);
        }
        if (obj instanceof int[]) {
            return c(kotlin.collections.n.g1((int[]) obj), h0Var, m40.m.INT);
        }
        if (obj instanceof long[]) {
            return c(kotlin.collections.n.h1((long[]) obj), h0Var, m40.m.LONG);
        }
        if (obj instanceof char[]) {
            return c(kotlin.collections.n.d1((char[]) obj), h0Var, m40.m.CHAR);
        }
        if (obj instanceof float[]) {
            return c(kotlin.collections.n.f1((float[]) obj), h0Var, m40.m.FLOAT);
        }
        if (obj instanceof double[]) {
            return c(kotlin.collections.n.e1((double[]) obj), h0Var, m40.m.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return c(kotlin.collections.n.k1((boolean[]) obj), h0Var, m40.m.BOOLEAN);
        }
        if (obj == null) {
            return new v();
        }
        return null;
    }
}
