package m40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.u;
import m40.p;
import t50.b;

/* JADX INFO: compiled from: CompanionObjectMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f49197a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<t50.b> f49198b;

    static {
        Set<m> set = m.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(u.y(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(p.c((m) it.next()));
        }
        List listQ0 = u.Q0(u.Q0(u.Q0(arrayList, p.a.f49273h.m()), p.a.f49277j.m()), p.a.f49295s.m());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = t50.b.f71088d;
        Iterator it2 = listQ0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(aVar.c((t50.c) it2.next()));
        }
        f49198b = linkedHashSet;
    }

    private d() {
    }

    public final Set<t50.b> a() {
        return f49198b;
    }

    public final Set<t50.b> b() {
        return f49198b;
    }
}
