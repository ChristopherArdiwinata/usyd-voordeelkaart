package e50;

import java.util.Collection;
import java.util.Map;
import k60.e1;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import p40.g1;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public class c implements f50.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f24949f = {o0.h(new f0(c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.c f24950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g1 f24951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.i f24952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k50.b f24953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24954e;

    public c(g50.k c11, k50.a aVar, t50.c fqName) {
        g1 NO_SOURCE;
        Collection<k50.b> collectionC;
        s.i(c11, "c");
        s.i(fqName, "fqName");
        this.f24950a = fqName;
        if (aVar == null || (NO_SOURCE = c11.a().t().a(aVar)) == null) {
            NO_SOURCE = g1.f60915a;
            s.h(NO_SOURCE, "NO_SOURCE");
        }
        this.f24951b = NO_SOURCE;
        this.f24952c = c11.e().f(new b(c11, this));
        this.f24953d = (aVar == null || (collectionC = aVar.c()) == null) ? null : (k50.b) u.t0(collectionC);
        boolean z11 = false;
        if (aVar != null && aVar.f()) {
            z11 = true;
        }
        this.f24954e = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 h(g50.k kVar, c cVar) {
        e1 e1VarO = kVar.d().f().p(cVar.e()).o();
        s.h(e1VarO, "getDefaultType(...)");
        return e1VarO;
    }

    @Override // q40.c
    public Map<t50.f, y50.g<?>> a() {
        return r0.i();
    }

    protected final k50.b c() {
        return this.f24953d;
    }

    @Override // q40.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e1 getType() {
        return (e1) j60.m.a(this.f24952c, this, f24949f[0]);
    }

    @Override // q40.c
    public t50.c e() {
        return this.f24950a;
    }

    @Override // f50.g
    public boolean f() {
        return this.f24954e;
    }

    @Override // q40.c
    public g1 g() {
        return this.f24951b;
    }
}
