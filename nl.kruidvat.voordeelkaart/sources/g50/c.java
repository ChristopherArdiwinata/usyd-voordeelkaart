package g50;

import d50.f0;
import k50.z;
import kotlin.jvm.internal.s;
import l30.q;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final k c(k kVar, p typeParameterResolver) {
        s.i(kVar, "<this>");
        s.i(typeParameterResolver, "typeParameterResolver");
        return new k(kVar.a(), typeParameterResolver, kVar.c());
    }

    private static final k d(k kVar, p40.m mVar, z zVar, int i11, l30.m<f0> mVar2) {
        return new k(kVar.a(), zVar != null ? new m(kVar, mVar, zVar, i11) : kVar.f(), mVar2);
    }

    public static final k e(k kVar, p40.g containingDeclaration, z zVar, int i11) {
        s.i(kVar, "<this>");
        s.i(containingDeclaration, "containingDeclaration");
        return d(kVar, containingDeclaration, zVar, i11, l30.n.a(q.NONE, new a(kVar, containingDeclaration)));
    }

    public static /* synthetic */ k f(k kVar, p40.g gVar, z zVar, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            zVar = null;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return e(kVar, gVar, zVar, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 g(k kVar, p40.g gVar) {
        return j(kVar, gVar.getAnnotations());
    }

    public static final k h(k kVar, p40.m containingDeclaration, z typeParameterOwner, int i11) {
        s.i(kVar, "<this>");
        s.i(containingDeclaration, "containingDeclaration");
        s.i(typeParameterOwner, "typeParameterOwner");
        return d(kVar, containingDeclaration, typeParameterOwner, i11, kVar.c());
    }

    public static /* synthetic */ k i(k kVar, p40.m mVar, z zVar, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return h(kVar, mVar, zVar, i11);
    }

    public static final f0 j(k kVar, q40.h additionalAnnotations) {
        s.i(kVar, "<this>");
        s.i(additionalAnnotations, "additionalAnnotations");
        return kVar.a().a().d(kVar.b(), additionalAnnotations);
    }

    public static final k k(k kVar, q40.h additionalAnnotations) {
        s.i(kVar, "<this>");
        s.i(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? kVar : new k(kVar.a(), kVar.f(), l30.n.a(q.NONE, new b(kVar, additionalAnnotations)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 l(k kVar, q40.h hVar) {
        return j(kVar, hVar);
    }

    public static final k m(k kVar, d components) {
        s.i(kVar, "<this>");
        s.i(components, "components");
        return new k(components, kVar.f(), kVar.c());
    }
}
