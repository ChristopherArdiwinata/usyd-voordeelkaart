package u40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m50.n;
import m50.w;
import m50.x;
import n50.a;
import s40.p;
import t50.b;

/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f75081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f75082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<t50.b, d60.k> f75083c;

    public a(n resolver, g kotlinClassFinder) {
        s.i(resolver, "resolver");
        s.i(kotlinClassFinder, "kotlinClassFinder");
        this.f75081a = resolver;
        this.f75082b = kotlinClassFinder;
        this.f75083c = new ConcurrentHashMap<>();
    }

    public final d60.k a(f fileClass) {
        Collection collectionE;
        s.i(fileClass, "fileClass");
        ConcurrentHashMap<t50.b, d60.k> concurrentHashMap = this.f75083c;
        t50.b bVarA = fileClass.a();
        d60.k kVar = concurrentHashMap.get(bVarA);
        if (kVar == null) {
            t50.c cVarF = fileClass.a().f();
            if (fileClass.e().c() == a.EnumC0778a.MULTIFILE_CLASS) {
                List<String> listF = fileClass.e().f();
                collectionE = new ArrayList();
                for (String str : listF) {
                    b.a aVar = t50.b.f71088d;
                    t50.c cVarE = b60.d.d(str).e();
                    s.h(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    x xVarB = w.b(this.f75082b, aVar.c(cVarE), this.f75081a.f().g().d());
                    if (xVarB != null) {
                        collectionE.add(xVarB);
                    }
                }
            } else {
                collectionE = u.e(fileClass);
            }
            p pVar = new p(this.f75081a.f().q(), cVarF);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                d60.k kVarC = this.f75081a.c(pVar, (x) it.next());
                if (kVarC != null) {
                    arrayList.add(kVarC);
                }
            }
            List listK1 = u.k1(arrayList);
            d60.k kVarA = d60.b.f23233d.a("package " + cVarF + " (" + fileClass + ')', listK1);
            d60.k kVarPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, kVarA);
            kVar = kVarPutIfAbsent == null ? kVarA : kVarPutIfAbsent;
        }
        s.h(kVar, "getOrPut(...)");
        return kVar;
    }
}
