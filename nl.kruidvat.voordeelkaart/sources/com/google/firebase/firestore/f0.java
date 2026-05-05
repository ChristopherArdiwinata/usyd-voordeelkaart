package com.google.firebase.firestore;

import com.google.firebase.firestore.i;
import com.google.protobuf.d1;
import cx.a;
import cx.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import nv.l0;
import nv.m0;
import nv.n0;
import nv.o0;
import qv.a;

/* JADX INFO: compiled from: UserDataReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.f f19078a;

    public f0(pv.f fVar) {
        this.f19078a = fVar;
    }

    private pv.s a(Object obj, m0 m0Var) {
        if (obj.getClass().isArray()) {
            throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was an array");
        }
        cx.x xVarD = d(vv.l.c(obj), m0Var);
        if (xVarD.E0()) {
            return new pv.s(xVarD);
        }
        throw new IllegalArgumentException("Invalid data. Data must be a Map<String, Object> or a suitable POJO object, but it was of type: " + vv.a0.q(obj));
    }

    private List<cx.x> c(List<Object> list) {
        l0 l0Var = new l0(o0.Argument);
        ArrayList arrayList = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(b(list.get(i11), l0Var.f().c(i11)));
        }
        return arrayList;
    }

    private cx.x d(Object obj, m0 m0Var) {
        if (obj instanceof Map) {
            return f((Map) obj, m0Var);
        }
        if (obj instanceof i) {
            k((i) obj, m0Var);
            return null;
        }
        if (m0Var.g() != null) {
            m0Var.a(m0Var.g());
        }
        if (!(obj instanceof List)) {
            return j(obj, m0Var);
        }
        if (!m0Var.h() || m0Var.f() == o0.ArrayArgument) {
            return e((List) obj, m0Var);
        }
        throw m0Var.e("Nested arrays are not supported");
    }

    private <T> cx.x e(List<T> list, m0 m0Var) {
        a.b bVarJ0 = cx.a.j0();
        Iterator<T> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            cx.x xVarD = d(it.next(), m0Var.c(i11));
            if (xVarD == null) {
                xVarD = cx.x.I0().N(d1.NULL_VALUE).build();
            }
            bVarJ0.C(xVarD);
            i11++;
        }
        return cx.x.I0().B(bVarJ0).build();
    }

    private <K, V> cx.x f(Map<K, V> map, m0 m0Var) {
        if (map.isEmpty()) {
            if (m0Var.g() != null && !m0Var.g().isEmpty()) {
                m0Var.a(m0Var.g());
            }
            return cx.x.I0().M(cx.q.Z()).build();
        }
        q.b bVarJ0 = cx.q.j0();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!(entry.getKey() instanceof String)) {
                throw m0Var.e(String.format("Non-String Map key (%s) is not allowed", entry.getValue()));
            }
            String str = (String) entry.getKey();
            cx.x xVarD = d(entry.getValue(), m0Var.d(str));
            if (xVarD != null) {
                bVarJ0.D(str, xVarD);
            }
        }
        return cx.x.I0().L(bVarJ0).build();
    }

    private void k(i iVar, m0 m0Var) {
        if (!m0Var.i()) {
            throw m0Var.e(String.format("%s() can only be used with set() and update()", iVar.a()));
        }
        if (m0Var.g() == null) {
            throw m0Var.e(String.format("%s() is not currently supported inside arrays", iVar.a()));
        }
        if (iVar instanceof i.c) {
            if (m0Var.f() == o0.MergeSet) {
                m0Var.a(m0Var.g());
                return;
            } else {
                if (m0Var.f() != o0.Update) {
                    throw m0Var.e("FieldValue.delete() can only be used with update() and set() with SetOptions.merge()");
                }
                vv.b.c(m0Var.g().p() > 0, "FieldValue.delete() at the top level should have already been handled.", new Object[0]);
                throw m0Var.e("FieldValue.delete() can only appear at the top level of your update data");
            }
        }
        if (iVar instanceof i.e) {
            m0Var.b(m0Var.g(), qv.n.d());
            return;
        }
        if (iVar instanceof i.b) {
            m0Var.b(m0Var.g(), new a.b(c(((i.b) iVar).c())));
        } else if (iVar instanceof i.a) {
            m0Var.b(m0Var.g(), new a.C0989a(c(((i.a) iVar).c())));
        } else {
            if (!(iVar instanceof i.d)) {
                throw vv.b.a("Unknown FieldValue type: %s", vv.a0.q(iVar));
            }
            m0Var.b(m0Var.g(), new qv.j(h(((i.d) iVar).c())));
        }
    }

    public cx.x b(Object obj, m0 m0Var) {
        return d(vv.l.c(obj), m0Var);
    }

    public n0 g(Object obj, qv.d dVar) {
        l0 l0Var = new l0(o0.MergeSet);
        pv.s sVarA = a(obj, l0Var.f());
        if (dVar == null) {
            return l0Var.g(sVarA);
        }
        for (pv.q qVar : dVar.c()) {
            if (!l0Var.d(qVar)) {
                throw new IllegalArgumentException("Field '" + qVar.toString() + "' is specified in your field mask but not in your input data.");
            }
        }
        return l0Var.h(sVarA, dVar);
    }

    public cx.x h(Object obj) {
        return i(obj, false);
    }

    public cx.x i(Object obj, boolean z11) {
        l0 l0Var = new l0(z11 ? o0.ArrayArgument : o0.Argument);
        cx.x xVarB = b(obj, l0Var.f());
        vv.b.c(xVarB != null, "Parsed data should not be null.", new Object[0]);
        vv.b.c(l0Var.e().isEmpty(), "Field transforms should have been disallowed.", new Object[0]);
        return xVarB;
    }

    public cx.x j(Object obj, final m0 m0Var) {
        if (obj == null) {
            return pv.w.NULL_VALUE;
        }
        if (obj.getClass().isArray()) {
            throw m0Var.e("Arrays are not supported; use a List instead");
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            Objects.requireNonNull(m0Var);
            m(eVar, new ct.g() { // from class: com.google.firebase.firestore.e0
                @Override // ct.g
                public final Object apply(Object obj2) {
                    return m0Var.e((String) obj2);
                }
            });
            return pv.w.A(eVar);
        }
        if (obj instanceof rv.e) {
            throw m0Var.e("Pipeline expressions are not supported user objects");
        }
        try {
            return pv.w.t(obj);
        } catch (IllegalArgumentException unused) {
            throw m0Var.e("Unsupported type: " + vv.a0.q(obj));
        }
    }

    public n0 l(Object obj) {
        l0 l0Var = new l0(o0.Set);
        return l0Var.i(a(obj, l0Var.f()));
    }

    public void m(e eVar, ct.g<String, RuntimeException> gVar) {
        pv.f fVarE = eVar.c().e();
        if (!fVarE.equals(this.f19078a)) {
            throw gVar.apply(String.format("Document reference is for database %s/%s but should be for database %s/%s", fVarE.d(), fVarE.c(), this.f19078a.d(), this.f19078a.c()));
        }
    }
}
