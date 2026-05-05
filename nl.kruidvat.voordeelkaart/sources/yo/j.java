package yo;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yo.j0;
import yo.v;

/* JADX INFO: compiled from: AnnotatedFieldCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class j extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hp.p f91007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v.a f91008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f91009f;

    /* JADX INFO: compiled from: AnnotatedFieldCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0 f91010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Field f91011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public q f91012c = q.e();

        public a(j0 j0Var, Field field) {
            this.f91010a = j0Var;
            this.f91011b = field;
        }

        public i a() {
            return new i(this.f91010a, this.f91011b, this.f91012c.b());
        }
    }

    j(ro.b bVar, hp.p pVar, v.a aVar, boolean z11) {
        super(bVar);
        this.f91007d = pVar;
        this.f91008e = bVar == null ? null : aVar;
        this.f91009f = z11;
    }

    private void i(Class<?> cls, Class<?> cls2, Map<String, a> map) {
        a aVar;
        Iterator<Class<?>> it = ip.h.x(cls, cls2, true).iterator();
        while (it.hasNext()) {
            for (Field field : it.next().getDeclaredFields()) {
                if (k(field) && (aVar = map.get(field.getName())) != null) {
                    aVar.f91012c = d(aVar.f91012c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    private Map<String, a> j(j0 j0Var, ro.k kVar, Map<String, a> map) {
        v.a aVar;
        Class<?> clsA;
        ro.k kVarS = kVar.s();
        if (kVarS == null) {
            return map;
        }
        Class<?> clsQ = kVar.q();
        Map<String, a> mapJ = j(new j0.a(this.f91007d, kVarS.j()), kVarS, map);
        for (Field field : clsQ.getDeclaredFields()) {
            if (k(field)) {
                if (mapJ == null) {
                    mapJ = new LinkedHashMap<>();
                }
                a aVar2 = new a(j0Var, field);
                if (this.f91009f) {
                    aVar2.f91012c = d(aVar2.f91012c, field.getDeclaredAnnotations());
                }
                mapJ.put(field.getName(), aVar2);
            }
        }
        if (mapJ != null && (aVar = this.f91008e) != null && (clsA = aVar.a(clsQ)) != null) {
            i(clsA, clsQ, mapJ);
        }
        return mapJ;
    }

    private boolean k(Field field) {
        return (field.isSynthetic() || Modifier.isStatic(field.getModifiers())) ? false : true;
    }

    public static List<i> m(ro.b bVar, j0 j0Var, v.a aVar, hp.p pVar, ro.k kVar, boolean z11) {
        return new j(bVar, pVar, aVar, z11).l(j0Var, kVar);
    }

    List<i> l(j0 j0Var, ro.k kVar) {
        Map<String, a> mapJ = j(j0Var, kVar, null);
        if (mapJ == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(mapJ.size());
        Iterator<a> it = mapJ.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        return arrayList;
    }
}
