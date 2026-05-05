package h60;

import g60.b0;
import g60.f;
import g60.m;
import g60.o;
import g60.q;
import g60.w;
import g60.x;
import j60.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.u;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import p40.h0;
import p40.m0;
import p40.o0;
import p40.r0;
import x40.c;
import z30.l;

/* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements m40.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f34658b = new d();

    /* JADX INFO: compiled from: BuiltInsLoaderImpl.kt */
    static final /* synthetic */ class a extends p implements l<String, InputStream> {
        a(Object obj) {
            super(1, obj, d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke(String p02) {
            s.i(p02, "p0");
            return ((d) this.receiver).a(p02);
        }
    }

    @Override // m40.b
    public o0 a(n storageManager, h0 builtInsModule, Iterable<? extends r40.b> classDescriptorFactories, r40.c platformDependentDeclarationFilter, r40.a additionalClassPartsProvider, boolean z11) {
        s.i(storageManager, "storageManager");
        s.i(builtInsModule, "builtInsModule");
        s.i(classDescriptorFactories, "classDescriptorFactories");
        s.i(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        s.i(additionalClassPartsProvider, "additionalClassPartsProvider");
        return b(storageManager, builtInsModule, m40.p.K, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z11, new a(this.f34658b));
    }

    public final o0 b(n nVar, h0 h0Var, Set<t50.c> packageFqNames, Iterable<? extends r40.b> classDescriptorFactories, r40.c platformDependentDeclarationFilter, r40.a additionalClassPartsProvider, boolean z11, l<? super String, ? extends InputStream> loadResource) {
        c cVarA;
        n storageManager = nVar;
        h0 module = h0Var;
        s.i(storageManager, "storageManager");
        s.i(module, "module");
        s.i(packageFqNames, "packageFqNames");
        s.i(classDescriptorFactories, "classDescriptorFactories");
        s.i(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        s.i(additionalClassPartsProvider, "additionalClassPartsProvider");
        s.i(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList();
        for (t50.c cVar : packageFqNames) {
            InputStream inputStreamInvoke = loadResource.invoke(h60.a.f34657r.r(cVar));
            if (inputStreamInvoke != null) {
                h0 h0Var2 = module;
                cVarA = c.f34659o.a(cVar, nVar, h0Var2, inputStreamInvoke, z11);
                storageManager = nVar;
                module = h0Var2;
            } else {
                cVarA = null;
            }
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        r0 r0Var = new r0(arrayList);
        m0 m0Var = new m0(storageManager, module);
        o.a aVar = o.a.f31398a;
        q qVar = new q(r0Var);
        h60.a aVar2 = h60.a.f34657r;
        f fVar = new f(module, m0Var, aVar2);
        b0.a aVar3 = b0.a.f31314a;
        w DO_NOTHING = w.f31448a;
        s.h(DO_NOTHING, "DO_NOTHING");
        g60.n nVar2 = new g60.n(storageManager, h0Var, aVar, qVar, fVar, r0Var, aVar3, DO_NOTHING, c.a.f85808a, x.a.f31450a, classDescriptorFactories, m0Var, m.f31370a.a(), additionalClassPartsProvider, platformDependentDeclarationFilter, aVar2.e(), null, new c60.b(storageManager, u.n()), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).K0(nVar2);
        }
        return r0Var;
    }
}
