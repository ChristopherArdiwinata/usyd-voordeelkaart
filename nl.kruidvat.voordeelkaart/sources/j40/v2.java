package j40;

import com.adyen.threeds2.R;
import j40.q2;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import k40.i;
import kotlin.Metadata;

/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\f\u001a\u0004\u0018\u00010\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lj40/q2$a;", "", "isGetter", "Lk40/h;", "b", "(Lj40/q2$a;Z)Lk40/h;", "Lp40/y0;", "g", "(Lp40/y0;)Z", "", "f", "(Lj40/q2$a;)Ljava/lang/Object;", "boundReceiver", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v2 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final k40.h<?> b(j40.q2.a<?, ?> r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.v2.b(j40.q2$a, boolean):k40.h");
    }

    private static final k40.i<Field> c(q2.a<?, ?> aVar, boolean z11, Field field) {
        return (g(aVar.g0().f0()) || !Modifier.isStatic(field.getModifiers())) ? z11 ? aVar.d0() ? new i.f.a(field, f(aVar)) : new i.f.c(field) : aVar.d0() ? new i.g.a(field, e(aVar), f(aVar)) : new i.g.c(field, e(aVar)) : d(aVar) ? z11 ? aVar.d0() ? new i.f.b(field) : new i.f.d(field) : aVar.d0() ? new i.g.b(field, e(aVar)) : new i.g.d(field, e(aVar)) : z11 ? new i.f.e(field) : new i.g.e(field, e(aVar));
    }

    private static final boolean d(q2.a<?, ?> aVar) {
        return aVar.g0().f0().getAnnotations().v0(y3.j());
    }

    private static final boolean e(q2.a<?, ?> aVar) {
        return !k60.l2.l(aVar.g0().f0().getType());
    }

    public static final Object f(q2.a<?, ?> aVar) {
        kotlin.jvm.internal.s.i(aVar, "<this>");
        return aVar.g0().k0();
    }

    private static final boolean g(p40.y0 y0Var) {
        p40.m mVarB = y0Var.b();
        kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
        if (!w50.i.x(mVarB)) {
            return false;
        }
        p40.m mVarB2 = mVarB.b();
        if (w50.i.C(mVarB2) || w50.i.t(mVarB2)) {
            return (y0Var instanceof i60.n0) && s50.h.f(((i60.n0) y0Var).c0());
        }
        return true;
    }
}
