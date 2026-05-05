package g60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p40.g1;

/* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u extends r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q50.a f31438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i60.s f31439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q50.e f31440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n0 f31441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private o50.n f31442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d60.k f31443m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(t50.c fqName, j60.n storageManager, p40.h0 module, o50.n proto, q50.a metadataVersion, i60.s sVar) {
        super(fqName, storageManager, module);
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        this.f31438h = metadataVersion;
        this.f31439i = sVar;
        o50.q qVarK = proto.K();
        kotlin.jvm.internal.s.h(qVarK, "getStrings(...)");
        o50.p pVarJ = proto.J();
        kotlin.jvm.internal.s.h(pVarJ, "getQualifiedNames(...)");
        q50.e eVar = new q50.e(qVarK, pVarJ);
        this.f31440j = eVar;
        this.f31441k = new n0(proto, eVar, metadataVersion, new s(this));
        this.f31442l = proto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 N0(u uVar, t50.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        i60.s sVar = uVar.f31439i;
        if (sVar != null) {
            return sVar;
        }
        g1 NO_SOURCE = g1.f60915a;
        kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection P0(u uVar) {
        Collection<t50.b> collectionB = uVar.F0().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionB) {
            t50.b bVar = (t50.b) obj;
            if (!bVar.j() && !l.f31362c.a().contains(bVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((t50.b) it.next()).h());
        }
        return arrayList2;
    }

    @Override // g60.r
    public void K0(n components) {
        kotlin.jvm.internal.s.i(components, "components");
        o50.n nVar = this.f31442l;
        if (nVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f31442l = null;
        o50.m mVarI = nVar.I();
        kotlin.jvm.internal.s.h(mVarI, "getPackage(...)");
        this.f31443m = new i60.m0(this, mVarI, this.f31440j, this.f31438h, this.f31439i, components, "scope of " + this, new t(this));
    }

    @Override // g60.r
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public n0 F0() {
        return this.f31441k;
    }

    @Override // p40.n0
    public d60.k m() {
        d60.k kVar = this.f31443m;
        if (kVar != null) {
            return kVar;
        }
        kotlin.jvm.internal.s.y("_memberScope");
        return null;
    }
}
