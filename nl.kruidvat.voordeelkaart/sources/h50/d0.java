package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n50.a;
import p40.g1;
import t50.b;

/* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends s40.h0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f34507o = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(d0.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(d0.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k50.u f34508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g50.k f34509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q50.c f34510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j60.i f34511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f34512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j60.i<List<t50.c>> f34513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q40.h f34514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final j60.i f34515n;

    /* JADX INFO: compiled from: LazyJavaPackageFragment.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34516a;

        static {
            int[] iArr = new int[a.EnumC0778a.values().length];
            try {
                iArr[a.EnumC0778a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.EnumC0778a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34516a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g50.k outerContext, k50.u jPackage) {
        super(outerContext.d(), jPackage.e());
        kotlin.jvm.internal.s.i(outerContext, "outerContext");
        kotlin.jvm.internal.s.i(jPackage, "jPackage");
        this.f34508g = jPackage;
        g50.k kVarF = g50.c.f(outerContext, this, null, 0, 6, null);
        this.f34509h = kVarF;
        this.f34510i = outerContext.a().b().f().g().d();
        this.f34511j = kVarF.e().f(new a0(this));
        this.f34512k = new f(kVarF, jPackage, this);
        this.f34513l = kVarF.e().d(new b0(this), kotlin.collections.u.n());
        this.f34514m = kVarF.a().i().a() ? q40.h.f62446x0.b() : g50.h.a(kVarF, jPackage);
        this.f34515n = kVarF.e().f(new c0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map L0(d0 d0Var) {
        List<String> listA = d0Var.f34509h.a().o().a(d0Var.e().a());
        ArrayList arrayList = new ArrayList();
        for (String str : listA) {
            b.a aVar = t50.b.f71088d;
            t50.c cVarE = b60.d.d(str).e();
            kotlin.jvm.internal.s.h(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            m50.x xVarB = m50.w.b(d0Var.f34509h.a().j(), aVar.c(cVarE), d0Var.f34510i);
            l30.s sVarA = xVarB != null ? l30.z.a(str, xVarB) : null;
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return kotlin.collections.r0.s(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap Q0(d0 d0Var) {
        HashMap map = new HashMap();
        for (Map.Entry<String, m50.x> entry : d0Var.N0().entrySet()) {
            String key = entry.getKey();
            m50.x value = entry.getValue();
            b60.d dVarD = b60.d.d(key);
            kotlin.jvm.internal.s.h(dVarD, "byInternalName(...)");
            n50.a aVarE = value.e();
            int i11 = a.f34516a[aVarE.c().ordinal()];
            if (i11 == 1) {
                String strE = aVarE.e();
                if (strE != null) {
                    map.put(dVarD, b60.d.d(strE));
                }
            } else if (i11 == 2) {
                map.put(dVarD, dVarD);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List R0(d0 d0Var) {
        Collection<k50.u> collectionV = d0Var.f34508g.v();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionV, 10));
        Iterator<T> it = collectionV.iterator();
        while (it.hasNext()) {
            arrayList.add(((k50.u) it.next()).e());
        }
        return arrayList;
    }

    public final p40.e M0(k50.g jClass) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        return this.f34512k.i().k0(jClass);
    }

    public final Map<String, m50.x> N0() {
        return (Map) j60.m.a(this.f34511j, this, f34507o[0]);
    }

    @Override // p40.n0
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public f m() {
        return this.f34512k;
    }

    public final List<t50.c> P0() {
        return this.f34513l.invoke();
    }

    @Override // s40.h0, s40.n, p40.p
    public g1 g() {
        return new m50.y(this);
    }

    @Override // q40.b, q40.a
    public q40.h getAnnotations() {
        return this.f34514m;
    }

    @Override // s40.h0, s40.m
    public String toString() {
        return "Lazy Java package fragment: " + e() + " of module " + this.f34509h.a().m();
    }
}
