package e50;

import java.util.Map;
import kotlin.collections.r0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f24970h = {o0.h(new f0(l.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.i f24971g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k50.a annotation, g50.k c11) {
        super(c11, annotation, p.a.L);
        s.i(annotation, "annotation");
        s.i(c11, "c");
        this.f24971g = c11.e().f(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j(l lVar) {
        y50.g<?> gVarB = f.f24961a.b(lVar.c());
        Map mapF = gVarB != null ? r0.f(z.a(d.f24955a.c(), gVarB)) : null;
        return mapF == null ? r0.i() : mapF;
    }

    @Override // e50.c, q40.c
    public Map<t50.f, y50.g<?>> a() {
        return (Map) j60.m.a(this.f24971g, this, f24970h[0]);
    }
}
