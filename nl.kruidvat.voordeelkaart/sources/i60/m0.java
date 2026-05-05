package i60;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.a1;
import q50.j;

/* JADX INFO: compiled from: DeserializedPackageMemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public class m0 extends w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p40.n0 f36766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f36767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t50.c f36768i;

    public m0(p40.n0 packageDescriptor, o50.m proto, q50.d nameResolver, q50.a metadataVersion, s sVar, g60.n components, String debugName, z30.a<? extends Collection<t50.f>> classNames) {
        kotlin.jvm.internal.s.i(packageDescriptor, "packageDescriptor");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(components, "components");
        kotlin.jvm.internal.s.i(debugName, "debugName");
        kotlin.jvm.internal.s.i(classNames, "classNames");
        o50.u uVarR = proto.R();
        kotlin.jvm.internal.s.h(uVarR, "getTypeTable(...)");
        q50.h hVar = new q50.h(uVarR);
        j.a aVar = q50.j.f62522b;
        o50.x xVarS = proto.S();
        kotlin.jvm.internal.s.h(xVarS, "getVersionRequirementTable(...)");
        g60.p pVarA = components.a(packageDescriptor, nameResolver, hVar, aVar.a(xVarS), metadataVersion, sVar);
        List<o50.j> listK = proto.K();
        kotlin.jvm.internal.s.h(listK, "getFunctionList(...)");
        List<o50.o> listN = proto.N();
        kotlin.jvm.internal.s.h(listN, "getPropertyList(...)");
        List<o50.s> listQ = proto.Q();
        kotlin.jvm.internal.s.h(listQ, "getTypeAliasList(...)");
        super(pVarA, listK, listN, listQ, classNames);
        this.f36766g = packageDescriptor;
        this.f36767h = debugName;
        this.f36768i = packageDescriptor.e();
    }

    @Override // d60.l, d60.n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        Collection<p40.m> collectionM = m(kindFilter, nameFilter, x40.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<r40.b> iterableL = s().c().l();
        ArrayList arrayList = new ArrayList();
        Iterator<r40.b> it = iterableL.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList, it.next().b(this.f36768i));
        }
        return kotlin.collections.u.P0(collectionM, arrayList);
    }

    public void C(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        w40.a.b(s().c().p(), location, this.f36766g, name);
    }

    @Override // i60.w, d60.l, d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        C(name, location);
        return super.g(name, location);
    }

    @Override // i60.w
    protected void j(Collection<p40.m> result, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(result, "result");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
    }

    @Override // i60.w
    protected t50.b p(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return new t50.b(this.f36768i, name);
    }

    public String toString() {
        return this.f36767h;
    }

    @Override // i60.w
    protected Set<t50.f> v() {
        return a1.d();
    }

    @Override // i60.w
    protected Set<t50.f> w() {
        return a1.d();
    }

    @Override // i60.w
    protected Set<t50.f> x() {
        return a1.d();
    }

    @Override // i60.w
    protected boolean z(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        if (super.z(name)) {
            return true;
        }
        Iterable<r40.b> iterableL = s().c().l();
        if ((iterableL instanceof Collection) && ((Collection) iterableL).isEmpty()) {
            return false;
        }
        Iterator<r40.b> it = iterableL.iterator();
        while (it.hasNext()) {
            if (it.next().a(this.f36768i, name)) {
                return true;
            }
        }
        return false;
    }
}
