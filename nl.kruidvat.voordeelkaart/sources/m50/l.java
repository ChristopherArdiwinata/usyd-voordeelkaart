package m50;

import d50.v;
import e50.i;
import g50.e;
import g60.o;
import java.util.List;
import l50.m1;
import p40.j1;
import p40.m0;
import x40.c;

/* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: compiled from: DeserializationComponentsForJava.kt */
    public static final class a implements d50.a0 {
        a() {
        }

        @Override // d50.a0
        public List<k50.a> a(t50.b classId) {
            kotlin.jvm.internal.s.i(classId, "classId");
            return null;
        }
    }

    public static final k a(p40.h0 module, j60.n storageManager, m0 notFoundClasses, g50.j lazyJavaPackageFragmentProvider, v reflectKotlinClassFinder, n deserializedDescriptorResolver, g60.w errorReporter, q50.c metadataVersion) {
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        kotlin.jvm.internal.s.i(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        kotlin.jvm.internal.s.i(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        kotlin.jvm.internal.s.i(errorReporter, "errorReporter");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        return new k(storageManager, module, o.a.f31398a, new o(reflectKotlinClassFinder, deserializedDescriptorResolver), i.a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, metadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, c.a.f85808a, g60.m.f31370a.a(), l60.p.f46364b.a(), new n60.a(kotlin.collections.u.e(k60.y.f43297a)));
    }

    public static final g50.j b(d50.u javaClassFinder, p40.h0 module, j60.n storageManager, m0 notFoundClasses, v reflectKotlinClassFinder, n deserializedDescriptorResolver, g60.w errorReporter, j50.b javaSourceElementFactory, g50.n singleModuleClassResolver, d0 packagePartProvider) {
        kotlin.jvm.internal.s.i(javaClassFinder, "javaClassFinder");
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        kotlin.jvm.internal.s.i(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        kotlin.jvm.internal.s.i(errorReporter, "errorReporter");
        kotlin.jvm.internal.s.i(javaSourceElementFactory, "javaSourceElementFactory");
        kotlin.jvm.internal.s.i(singleModuleClassResolver, "singleModuleClassResolver");
        kotlin.jvm.internal.s.i(packagePartProvider, "packagePartProvider");
        d50.e0 e0VarB = d50.e0.f23104d.b(new l30.k(1, 9));
        e50.o DO_NOTHING = e50.o.f24975a;
        kotlin.jvm.internal.s.h(DO_NOTHING, "DO_NOTHING");
        e50.j EMPTY = e50.j.f24968a;
        kotlin.jvm.internal.s.h(EMPTY, "EMPTY");
        i.a aVar = i.a.f24967a;
        c60.b bVar = new c60.b(storageManager, kotlin.collections.u.n());
        j1.a aVar2 = j1.a.f60920a;
        c.a aVar3 = c.a.f85808a;
        m40.o oVar = new m40.o(module, notFoundClasses);
        d50.d dVar = new d50.d(e0VarB);
        e.a aVar4 = e.a.f31286a;
        return new g50.j(new g50.d(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, bVar, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, oVar, dVar, new m1(new l50.h(aVar4)), v.a.f23218a, aVar4, l60.p.f46364b.a(), e0VarB, new a(), null, 8388608, null));
    }
}
