package e50;

import java.util.Map;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f24973h = {o0.h(new f0(n.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.i f24974g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k50.a annotation, g50.k c11) {
        super(c11, annotation, p.a.H);
        s.i(annotation, "annotation");
        s.i(c11, "c");
        this.f24974g = c11.e().f(new m(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j(n nVar) {
        k50.b bVarC = nVar.c();
        y50.g<?> gVarD = bVarC instanceof k50.e ? f.f24961a.d(((k50.e) nVar.c()).getElements()) : bVarC instanceof k50.m ? f.f24961a.d(u.e(nVar.c())) : null;
        Map mapF = gVarD != null ? r0.f(z.a(d.f24955a.d(), gVarD)) : null;
        return mapF == null ? r0.i() : mapF;
    }

    @Override // e50.c, q40.c
    public Map<t50.f, y50.g<Object>> a() {
        return (Map) j60.m.a(this.f24974g, this, f24973h[0]);
    }
}
