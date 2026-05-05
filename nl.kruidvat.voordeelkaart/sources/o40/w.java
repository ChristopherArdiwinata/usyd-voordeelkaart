package o40;

import g60.b0;
import g60.x;
import g60.z;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.h0;
import p40.m0;
import x40.c;

/* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends g60.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f56219f = new a(null);

    /* JADX INFO: compiled from: JvmBuiltInsPackageFragmentProvider.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j60.n storageManager, m50.v finder, h0 moduleDescriptor, m0 notFoundClasses, r40.a additionalClassPartsProvider, r40.c platformDependentDeclarationFilter, g60.o deserializationConfiguration, l60.p kotlinTypeChecker, c60.a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(finder, "finder");
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.s.i(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.s.i(deserializationConfiguration, "deserializationConfiguration");
        kotlin.jvm.internal.s.i(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.s.i(samConversionResolver, "samConversionResolver");
        g60.q qVar = new g60.q(this);
        h60.a aVar = h60.a.f34657r;
        g60.f fVar = new g60.f(moduleDescriptor, notFoundClasses, aVar);
        b0.a aVar2 = b0.a.f31314a;
        g60.w DO_NOTHING = g60.w.f31448a;
        kotlin.jvm.internal.s.h(DO_NOTHING, "DO_NOTHING");
        k(new g60.n(storageManager, moduleDescriptor, deserializationConfiguration, qVar, fVar, this, aVar2, DO_NOTHING, c.a.f85808a, x.a.f31450a, kotlin.collections.u.q(new n40.a(storageManager, moduleDescriptor), new g(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, g60.m.f31370a.a(), additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.e(), kotlinTypeChecker, samConversionResolver, null, z.f31465a, 262144, null));
    }

    @Override // g60.c
    protected g60.r e(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        InputStream inputStreamC = h().c(fqName);
        if (inputStreamC != null) {
            return h60.c.f34659o.a(fqName, j(), i(), inputStreamC, false);
        }
        return null;
    }
}
