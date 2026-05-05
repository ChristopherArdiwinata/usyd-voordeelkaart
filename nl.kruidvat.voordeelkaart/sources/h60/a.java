package h60;

import java.util.List;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import o50.b;
import o50.e;
import o50.j;
import o50.m;
import o50.o;
import o50.r;
import o50.t;
import o50.v;

/* JADX INFO: compiled from: BuiltInSerializerProtocol.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends f60.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f34657r = new a();

    /* JADX WARN: Illegal instructions before constructor call */
    private a() {
        f fVarD = f.d();
        p50.b.a(fVarD);
        s.h(fVarD, "apply(...)");
        h.f<m, Integer> packageFqName = p50.b.f60989a;
        s.h(packageFqName, "packageFqName");
        h.f<e, List<o50.b>> constructorAnnotation = p50.b.f60991c;
        s.h(constructorAnnotation, "constructorAnnotation");
        h.f<o50.c, List<o50.b>> classAnnotation = p50.b.f60990b;
        s.h(classAnnotation, "classAnnotation");
        h.f<j, List<o50.b>> functionAnnotation = p50.b.f60992d;
        s.h(functionAnnotation, "functionAnnotation");
        h.f<o, List<o50.b>> propertyAnnotation = p50.b.f60993e;
        s.h(propertyAnnotation, "propertyAnnotation");
        h.f<o, List<o50.b>> propertyGetterAnnotation = p50.b.f60994f;
        s.h(propertyGetterAnnotation, "propertyGetterAnnotation");
        h.f<o, List<o50.b>> propertySetterAnnotation = p50.b.f60995g;
        s.h(propertySetterAnnotation, "propertySetterAnnotation");
        h.f<o50.h, List<o50.b>> enumEntryAnnotation = p50.b.f60997i;
        s.h(enumEntryAnnotation, "enumEntryAnnotation");
        h.f<o, b.C0873b.c> compileTimeValue = p50.b.f60996h;
        s.h(compileTimeValue, "compileTimeValue");
        h.f<v, List<o50.b>> parameterAnnotation = p50.b.f60998j;
        s.h(parameterAnnotation, "parameterAnnotation");
        h.f<r, List<o50.b>> typeAnnotation = p50.b.f60999k;
        s.h(typeAnnotation, "typeAnnotation");
        h.f<t, List<o50.b>> typeParameterAnnotation = p50.b.f61000l;
        s.h(typeParameterAnnotation, "typeParameterAnnotation");
        super(fVarD, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    private final String s(t50.c cVar) {
        if (cVar.c()) {
            return "default-package";
        }
        String strB = cVar.f().b();
        s.h(strB, "asString(...)");
        return strB;
    }

    public final String q(t50.c fqName) {
        s.i(fqName, "fqName");
        return s(fqName) + ".kotlin_builtins";
    }

    public final String r(t50.c fqName) {
        s.i(fqName, "fqName");
        return x60.r.O(fqName.a(), com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null) + '/' + q(fqName);
    }
}
