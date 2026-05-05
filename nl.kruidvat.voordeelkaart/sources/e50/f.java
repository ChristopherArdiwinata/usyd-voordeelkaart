package e50;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.t0;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;
import p40.h0;
import p40.s1;
import q40.q;
import q40.r;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24961a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, EnumSet<r>> f24962b = r0.l(z.a("PACKAGE", EnumSet.noneOf(r.class)), z.a("TYPE", EnumSet.of(r.CLASS, r.FILE)), z.a("ANNOTATION_TYPE", EnumSet.of(r.ANNOTATION_CLASS)), z.a("TYPE_PARAMETER", EnumSet.of(r.TYPE_PARAMETER)), z.a("FIELD", EnumSet.of(r.FIELD)), z.a("LOCAL_VARIABLE", EnumSet.of(r.LOCAL_VARIABLE)), z.a("PARAMETER", EnumSet.of(r.VALUE_PARAMETER)), z.a("CONSTRUCTOR", EnumSet.of(r.CONSTRUCTOR)), z.a("METHOD", EnumSet.of(r.FUNCTION, r.PROPERTY_GETTER, r.PROPERTY_SETTER)), z.a("TYPE_USE", EnumSet.of(r.TYPE)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, q> f24963c = r0.l(z.a("RUNTIME", q.RUNTIME), z.a("CLASS", q.BINARY), z.a("SOURCE", q.SOURCE));

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 e(h0 module) {
        t0 type;
        s.i(module, "module");
        s1 s1VarB = a.b(d.f24955a.d(), module.f().p(p.a.H));
        return (s1VarB == null || (type = s1VarB.getType()) == null) ? m60.l.d(m60.k.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }

    public final y50.g<?> b(k50.b bVar) {
        k50.m mVar = bVar instanceof k50.m ? (k50.m) bVar : null;
        if (mVar != null) {
            Map<String, q> map = f24963c;
            t50.f fVarD = mVar.d();
            q qVar = map.get(fVarD != null ? fVarD.b() : null);
            if (qVar != null) {
                t50.b bVarC = t50.b.f71088d.c(p.a.K);
                t50.f fVarI = t50.f.i(qVar.name());
                s.h(fVarI, "identifier(...)");
                return new y50.k(bVarC, fVarI);
            }
        }
        return null;
    }

    public final Set<r> c(String str) {
        EnumSet<r> enumSet = f24962b.get(str);
        return enumSet != null ? enumSet : a1.d();
    }

    public final y50.g<?> d(List<? extends k50.b> arguments) {
        s.i(arguments, "arguments");
        ArrayList<k50.m> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof k50.m) {
                arrayList.add(obj);
            }
        }
        ArrayList<r> arrayList2 = new ArrayList();
        for (k50.m mVar : arrayList) {
            f fVar = f24961a;
            t50.f fVarD = mVar.d();
            u.D(arrayList2, fVar.c(fVarD != null ? fVarD.b() : null));
        }
        ArrayList arrayList3 = new ArrayList(u.y(arrayList2, 10));
        for (r rVar : arrayList2) {
            t50.b bVarC = t50.b.f71088d.c(p.a.J);
            t50.f fVarI = t50.f.i(rVar.name());
            s.h(fVarI, "identifier(...)");
            arrayList3.add(new y50.k(bVarC, fVarI));
        }
        return new y50.b(arrayList3, e.f24960a);
    }
}
