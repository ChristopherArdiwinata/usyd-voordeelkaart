package s50;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import o50.j;
import o50.m;
import o50.o;
import o50.r;
import o50.v;
import q50.b;
import r50.a;
import s50.d;

/* JADX INFO: compiled from: JvmProtoBufUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f67334a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.reflect.jvm.internal.impl.protobuf.f f67335b;

    static {
        kotlin.reflect.jvm.internal.impl.protobuf.f fVarD = kotlin.reflect.jvm.internal.impl.protobuf.f.d();
        r50.a.a(fVarD);
        s.h(fVarD, "apply(...)");
        f67335b = fVarD;
    }

    private h() {
    }

    public static /* synthetic */ d.a d(h hVar, o oVar, q50.d dVar, q50.h hVar2, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return hVar.c(oVar, dVar, hVar2, z11);
    }

    public static final boolean f(o proto) {
        s.i(proto, "proto");
        b.C0970b c0970bA = c.f67317a.a();
        Object objO = proto.o(r50.a.f64506e);
        s.h(objO, "getExtension(...)");
        Boolean boolD = c0970bA.d(((Number) objO).intValue());
        s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    private final String g(r rVar, q50.d dVar) {
        if (rVar.h0()) {
            return b.b(dVar.b(rVar.S()));
        }
        return null;
    }

    public static final l30.s<e, o50.c> h(byte[] bytes, String[] strings) {
        s.i(bytes, "bytes");
        s.i(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new l30.s<>(f67334a.k(byteArrayInputStream, strings), o50.c.o1(byteArrayInputStream, f67335b));
    }

    public static final l30.s<e, o50.c> i(String[] data, String[] strings) {
        s.i(data, "data");
        s.i(strings, "strings");
        byte[] bArrE = a.e(data);
        s.h(bArrE, "decodeBytes(...)");
        return h(bArrE, strings);
    }

    public static final l30.s<e, j> j(String[] data, String[] strings) {
        s.i(data, "data");
        s.i(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.e(data));
        return new l30.s<>(f67334a.k(byteArrayInputStream, strings), j.T0(byteArrayInputStream, f67335b));
    }

    private final e k(InputStream inputStream, String[] strArr) throws IOException {
        a.e eVarY = a.e.y(inputStream, f67335b);
        s.h(eVarY, "parseDelimitedFrom(...)");
        return new e(eVarY, strArr);
    }

    public static final l30.s<e, m> l(byte[] bytes, String[] strings) {
        s.i(bytes, "bytes");
        s.i(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new l30.s<>(f67334a.k(byteArrayInputStream, strings), m.Z(byteArrayInputStream, f67335b));
    }

    public static final l30.s<e, m> m(String[] data, String[] strings) {
        s.i(data, "data");
        s.i(strings, "strings");
        byte[] bArrE = a.e(data);
        s.h(bArrE, "decodeBytes(...)");
        return l(bArrE, strings);
    }

    public final kotlin.reflect.jvm.internal.impl.protobuf.f a() {
        return f67335b;
    }

    public final d.b b(o50.e proto, q50.d nameResolver, q50.h typeTable) {
        String strC0;
        s.i(proto, "proto");
        s.i(nameResolver, "nameResolver");
        s.i(typeTable, "typeTable");
        h.f<o50.e, a.c> constructorSignature = r50.a.f64502a;
        s.h(constructorSignature, "constructorSignature");
        a.c cVar = (a.c) q50.f.a(proto, constructorSignature);
        String string = (cVar == null || !cVar.t()) ? "<init>" : nameResolver.getString(cVar.r());
        if (cVar == null || !cVar.s()) {
            List<v> listR = proto.R();
            s.h(listR, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.y(listR, 10));
            for (v vVar : listR) {
                h hVar = f67334a;
                s.f(vVar);
                String strG = hVar.g(q50.g.r(vVar, typeTable), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList.add(strG);
            }
            strC0 = u.C0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strC0 = nameResolver.getString(cVar.q());
        }
        return new d.b(string, strC0);
    }

    public final d.a c(o proto, q50.d nameResolver, q50.h typeTable, boolean z11) {
        String strG;
        s.i(proto, "proto");
        s.i(nameResolver, "nameResolver");
        s.i(typeTable, "typeTable");
        h.f<o, a.d> propertySignature = r50.a.f64505d;
        s.h(propertySignature, "propertySignature");
        a.d dVar = (a.d) q50.f.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        a.b bVarU = dVar.B() ? dVar.u() : null;
        if (bVarU == null && z11) {
            return null;
        }
        int iI0 = (bVarU == null || !bVarU.t()) ? proto.I0() : bVarU.r();
        if (bVarU == null || !bVarU.s()) {
            strG = g(q50.g.o(proto, typeTable), nameResolver);
            if (strG == null) {
                return null;
            }
        } else {
            strG = nameResolver.getString(bVarU.q());
        }
        return new d.a(nameResolver.getString(iI0), strG);
    }

    public final d.b e(j proto, q50.d nameResolver, q50.h typeTable) {
        String string;
        s.i(proto, "proto");
        s.i(nameResolver, "nameResolver");
        s.i(typeTable, "typeTable");
        h.f<j, a.c> methodSignature = r50.a.f64503b;
        s.h(methodSignature, "methodSignature");
        a.c cVar = (a.c) q50.f.a(proto, methodSignature);
        int iS0 = (cVar == null || !cVar.t()) ? proto.s0() : cVar.r();
        if (cVar == null || !cVar.s()) {
            List listR = u.r(q50.g.l(proto, typeTable));
            List<v> listE0 = proto.E0();
            s.h(listE0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(u.y(listE0, 10));
            for (v vVar : listE0) {
                s.f(vVar);
                arrayList.add(q50.g.r(vVar, typeTable));
            }
            List listP0 = u.P0(listR, arrayList);
            ArrayList arrayList2 = new ArrayList(u.y(listP0, 10));
            Iterator it = listP0.iterator();
            while (it.hasNext()) {
                String strG = f67334a.g((r) it.next(), nameResolver);
                if (strG == null) {
                    return null;
                }
                arrayList2.add(strG);
            }
            String strG2 = g(q50.g.n(proto, typeTable), nameResolver);
            if (strG2 == null) {
                return null;
            }
            string = u.C0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strG2;
        } else {
            string = nameResolver.getString(cVar.q());
        }
        return new d.b(nameResolver.getString(iS0), string);
    }
}
