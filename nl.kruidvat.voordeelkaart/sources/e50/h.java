package e50;

import java.util.Map;
import kotlin.collections.r0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.z;
import m40.p;
import y50.y;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f24965h = {o0.h(new f0(h.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.i f24966g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k50.a aVar, g50.k c11) {
        super(c11, aVar, p.a.f49307y);
        s.i(c11, "c");
        this.f24966g = c11.e().f(g.f24964a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j() {
        return r0.f(z.a(d.f24955a.b(), new y("Deprecated in Java")));
    }

    @Override // e50.c, q40.c
    public Map<t50.f, y50.g<?>> a() {
        return (Map) j60.m.a(this.f24966g, this, f24965h[0]);
    }
}
