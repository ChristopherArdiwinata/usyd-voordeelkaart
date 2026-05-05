package g60;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p40.g1;

/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q50.d f31394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q50.a f31395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z30.l<t50.b, g1> f31396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<t50.b, o50.c> f31397d;

    /* JADX WARN: Multi-variable type inference failed */
    public n0(o50.n proto, q50.d nameResolver, q50.a metadataVersion, z30.l<? super t50.b, ? extends g1> classSource) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(classSource, "classSource");
        this.f31394a = nameResolver;
        this.f31395b = metadataVersion;
        this.f31396c = classSource;
        List<o50.c> listF = proto.F();
        kotlin.jvm.internal.s.h(listF, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(listF, 10)), 16));
        for (Object obj : listF) {
            linkedHashMap.put(m0.a(this.f31394a, ((o50.c) obj).D0()), obj);
        }
        this.f31397d = linkedHashMap;
    }

    @Override // g60.j
    public i a(t50.b classId) {
        kotlin.jvm.internal.s.i(classId, "classId");
        o50.c cVar = this.f31397d.get(classId);
        if (cVar == null) {
            return null;
        }
        return new i(this.f31394a, cVar, this.f31395b, this.f31396c.invoke(classId));
    }

    public final Collection<t50.b> b() {
        return this.f31397d.keySet();
    }
}
