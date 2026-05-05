package c50;

import a50.i;
import a50.j;
import a50.k;
import a50.l;
import a50.n;
import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import o50.o;
import o50.r;
import o50.t;
import r50.a;
import s50.d;
import y40.p;
import y40.u;
import y40.v;
import y40.w;
import y40.y;

/* JADX INFO: compiled from: JvmMetadataExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements n {
    @Override // a50.n
    public i a() {
        return null;
    }

    @Override // a50.n
    public a50.d b() {
        return null;
    }

    @Override // a50.n
    public void c(p kmEnumEntry, o50.h proto, z40.e c11) {
        s.i(kmEnumEntry, "kmEnumEntry");
        s.i(proto, "proto");
        s.i(c11, "c");
        for (o50.b bVar : proto.D()) {
            List<y40.d> listA = kmEnumEntry.a();
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
    }

    @Override // a50.n
    public void d(w kmTypeParameter, t proto, z40.e c11) {
        s.i(kmTypeParameter, "kmTypeParameter");
        s.i(proto, "proto");
        s.i(c11, "c");
        h hVarF = c.f(kmTypeParameter);
        for (o50.b bVar : (List) proto.o(r50.a.f64509h)) {
            List<y40.d> listA = hVarF.a();
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
    }

    @Override // a50.n
    public a50.b e() {
        return new a();
    }

    @Override // a50.n
    public void f(y40.f kmClass, o50.c proto, z40.e c11) {
        String strB;
        s.i(kmClass, "kmClass");
        s.i(proto, "proto");
        s.i(c11, "c");
        a aVarA = c.a(kmClass);
        List<o50.b> listM0 = proto.m0();
        s.h(listM0, "getAnnotationList(...)");
        List<y40.d> listD = kmClass.d();
        for (o50.b bVar : listM0) {
            s.f(bVar);
            listD.add(z40.f.b(bVar, c11.e()));
        }
        h.f<o50.c, Integer> anonymousObjectOriginName = r50.a.f64512k;
        s.h(anonymousObjectOriginName, "anonymousObjectOriginName");
        Integer num = (Integer) q50.f.a(proto, anonymousObjectOriginName);
        if (num != null) {
            aVarA.c(c11.b(num.intValue()));
        }
        for (o oVar : (List) proto.o(r50.a.f64511j)) {
            List<y40.s> listB = aVarA.b();
            s.f(oVar);
            listB.add(z40.g.q(oVar, c11));
        }
        h.f<o50.c, Integer> classModuleName = r50.a.f64510i;
        s.h(classModuleName, "classModuleName");
        Integer num2 = (Integer) q50.f.a(proto, classModuleName);
        if (num2 == null || (strB = c11.b(num2.intValue())) == null) {
            strB = "main";
        }
        aVarA.e(strB);
        h.f<o50.c, Integer> jvmClassFlags = r50.a.f64513l;
        s.h(jvmClassFlags, "jvmClassFlags");
        Integer num3 = (Integer) q50.f.a(proto, jvmClassFlags);
        if (num3 != null) {
            aVarA.d(num3.intValue());
        }
    }

    @Override // a50.n
    public a50.c g() {
        return new b();
    }

    @Override // a50.n
    public void h(u kmType, r proto, z40.e c11) {
        s.i(kmType, "kmType");
        s.i(proto, "proto");
        s.i(c11, "c");
        g gVarE = c.e(kmType);
        Object objO = proto.o(r50.a.f64508g);
        s.h(objO, "getExtension(...)");
        gVarE.b(((Boolean) objO).booleanValue());
        for (o50.b bVar : (List) proto.o(r50.a.f64507f)) {
            List<y40.d> listA = gVarE.a();
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
    }

    @Override // a50.n
    public a50.h i() {
        return new f();
    }

    @Override // a50.n
    public j j() {
        return new g();
    }

    @Override // a50.n
    public void k(y40.r kmFunction, o50.j proto, z40.e c11) {
        s.i(kmFunction, "kmFunction");
        s.i(proto, "proto");
        s.i(c11, "c");
        d dVarC = c.c(kmFunction);
        List<o50.b> listB0 = proto.b0();
        s.h(listB0, "getAnnotationList(...)");
        List<y40.d> listA = kmFunction.a();
        for (o50.b bVar : listB0) {
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
        List<o50.b> listQ0 = proto.q0();
        s.h(listQ0, "getExtensionReceiverAnnotationList(...)");
        List<y40.d> listC = kmFunction.c();
        for (o50.b bVar2 : listQ0) {
            s.f(bVar2);
            listC.add(z40.f.b(bVar2, c11.e()));
        }
        d.b bVarE = s50.h.f67334a.e(proto, c11.e(), c11.g());
        dVarC.b(bVarE != null ? b50.c.b(bVarE) : null);
        h.f<o50.j, Integer> lambdaClassOriginName = r50.a.f64504c;
        s.h(lambdaClassOriginName, "lambdaClassOriginName");
        Integer num = (Integer) q50.f.a(proto, lambdaClassOriginName);
        if (num != null) {
            dVarC.a(c11.b(num.intValue()));
        }
    }

    @Override // a50.n
    public void l(y40.s kmProperty, o proto, z40.e c11) {
        s.i(kmProperty, "kmProperty");
        s.i(proto, "proto");
        s.i(c11, "c");
        f fVarD = c.d(kmProperty);
        List<o50.b> listI0 = proto.i0();
        s.h(listI0, "getAnnotationList(...)");
        List<y40.d> listA = kmProperty.a();
        for (o50.b bVar : listI0) {
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
        List<o50.b> listG0 = proto.G0();
        s.h(listG0, "getGetterAnnotationList(...)");
        List<y40.d> listA2 = kmProperty.h().a();
        for (o50.b bVar2 : listG0) {
            s.f(bVar2);
            listA2.add(z40.f.b(bVar2, c11.e()));
        }
        y40.t tVarI = kmProperty.i();
        if (tVarI != null) {
            List<o50.b> listQ0 = proto.Q0();
            s.h(listQ0, "getSetterAnnotationList(...)");
            List<y40.d> listA3 = tVarI.a();
            for (o50.b bVar3 : listQ0) {
                s.f(bVar3);
                listA3.add(z40.f.b(bVar3, c11.e()));
            }
        }
        List<o50.b> listC0 = proto.C0();
        s.h(listC0, "getExtensionReceiverAnnotationList(...)");
        List<y40.d> listE = kmProperty.e();
        for (o50.b bVar4 : listC0) {
            s.f(bVar4);
            listE.add(z40.f.b(bVar4, c11.e()));
        }
        List<o50.b> listL0 = proto.l0();
        s.h(listL0, "getBackingFieldAnnotationList(...)");
        List<y40.d> listB = kmProperty.b();
        for (o50.b bVar5 : listL0) {
            s.f(bVar5);
            listB.add(z40.f.b(bVar5, c11.e()));
        }
        List<o50.b> listZ0 = proto.z0();
        s.h(listZ0, "getDelegateFieldAnnotationList(...)");
        List<y40.d> listD = kmProperty.d();
        for (o50.b bVar6 : listZ0) {
            s.f(bVar6);
            listD.add(z40.f.b(bVar6, c11.e()));
        }
        d.a aVarD = s50.h.d(s50.h.f67334a, proto, c11.e(), c11.g(), false, 8, null);
        h.f<o, a.d> propertySignature = r50.a.f64505d;
        s.h(propertySignature, "propertySignature");
        a.d dVar = (a.d) q50.f.a(proto, propertySignature);
        a.c cVarV = (dVar == null || !dVar.C()) ? null : dVar.v();
        a.c cVarX = (dVar == null || !dVar.D()) ? null : dVar.x();
        Object objO = proto.o(r50.a.f64506e);
        s.h(objO, "getExtension(...)");
        fVarD.c(((Number) objO).intValue());
        fVarD.a(aVarD != null ? b50.c.a(aVarD) : null);
        fVarD.b(cVarV != null ? new b50.d(c11.b(cVarV.r()), c11.b(cVarV.q())) : null);
        fVarD.d(cVarX != null ? new b50.d(c11.b(cVarX.r()), c11.b(cVarX.q())) : null);
        a.c cVarY = (dVar == null || !dVar.E()) ? null : dVar.y();
        fVarD.e(cVarY != null ? new b50.d(c11.b(cVarY.r()), c11.b(cVarY.q())) : null);
        a.c cVarT = (dVar == null || !dVar.z()) ? null : dVar.t();
        fVarD.f(cVarT != null ? new b50.d(c11.b(cVarT.r()), c11.b(cVarT.q())) : null);
    }

    @Override // a50.n
    public a50.g m() {
        return new d();
    }

    @Override // a50.n
    public void n(y40.i kmConstructor, o50.e proto, z40.e c11) {
        s.i(kmConstructor, "kmConstructor");
        s.i(proto, "proto");
        s.i(c11, "c");
        b bVarB = c.b(kmConstructor);
        List<o50.b> listJ = proto.J();
        s.h(listJ, "getAnnotationList(...)");
        List<y40.d> listA = kmConstructor.a();
        for (o50.b bVar : listJ) {
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
        d.b bVarB2 = s50.h.f67334a.b(proto, c11.e(), c11.g());
        bVarB.a(bVarB2 != null ? b50.c.b(bVarB2) : null);
    }

    @Override // a50.n
    public k o() {
        return new h();
    }

    @Override // a50.n
    public void p(v kmTypeAlias, o50.s proto, z40.e c11) {
        s.i(kmTypeAlias, "kmTypeAlias");
        s.i(proto, "proto");
        s.i(c11, "c");
    }

    @Override // a50.n
    public l q() {
        return null;
    }

    @Override // a50.n
    public void r(y kmValueParameter, o50.v proto, z40.e c11) {
        s.i(kmValueParameter, "kmValueParameter");
        s.i(proto, "proto");
        s.i(c11, "c");
        List<o50.b> listJ = proto.J();
        s.h(listJ, "getAnnotationList(...)");
        List<y40.d> listA = kmValueParameter.a();
        for (o50.b bVar : listJ) {
            s.f(bVar);
            listA.add(z40.f.b(bVar, c11.e()));
        }
    }
}
