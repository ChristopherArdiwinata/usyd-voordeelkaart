package l60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.t0;
import p40.g0;

/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0<t<c0>> f46347a = new g0<>("KotlinTypeRefiner");

    public static final g0<t<c0>> a() {
        return f46347a;
    }

    public static final List<t0> b(g gVar, Iterable<? extends t0> types) {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        kotlin.jvm.internal.s.i(types, "types");
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(types, 10));
        Iterator<? extends t0> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.a(it.next()));
        }
        return arrayList;
    }
}
