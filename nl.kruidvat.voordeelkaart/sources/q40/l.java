package q40;

import java.util.Map;
import k60.e1;
import k60.t0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import p40.g1;

/* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m40.j f62451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t50.c f62452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<t50.f, y50.g<?>> f62453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f62454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l30.m f62455e;

    /* JADX WARN: Multi-variable type inference failed */
    public l(m40.j builtIns, t50.c fqName, Map<t50.f, ? extends y50.g<?>> allValueArguments, boolean z11) {
        s.i(builtIns, "builtIns");
        s.i(fqName, "fqName");
        s.i(allValueArguments, "allValueArguments");
        this.f62451a = builtIns;
        this.f62452b = fqName;
        this.f62453c = allValueArguments;
        this.f62454d = z11;
        this.f62455e = l30.n.a(l30.q.PUBLICATION, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 c(l lVar) {
        return lVar.f62451a.p(lVar.e()).o();
    }

    @Override // q40.c
    public Map<t50.f, y50.g<?>> a() {
        return this.f62453c;
    }

    @Override // q40.c
    public t50.c e() {
        return this.f62452b;
    }

    @Override // q40.c
    public g1 g() {
        g1 NO_SOURCE = g1.f60915a;
        s.h(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // q40.c
    public t0 getType() {
        Object value = this.f62455e.getValue();
        s.h(value, "getValue(...)");
        return (t0) value;
    }

    public /* synthetic */ l(m40.j jVar, t50.c cVar, Map map, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, cVar, map, (i11 & 8) != 0 ? false : z11);
    }
}
