package rw;

import java.util.Iterator;
import java.util.Set;
import mu.q;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f66348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f66349b;

    c(Set<f> set, d dVar) {
        this.f66348a = d(set);
        this.f66349b = dVar;
    }

    public static /* synthetic */ i b(mu.d dVar) {
        return new c(dVar.c(f.class), d.a());
    }

    public static mu.c<i> c() {
        return mu.c.c(i.class).b(q.o(f.class)).f(new mu.g() { // from class: rw.b
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return c.b(dVar);
            }
        }).d();
    }

    private static String d(Set<f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb2.append(next.b());
            sb2.append('/');
            sb2.append(next.c());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // rw.i
    public String a() {
        if (this.f66349b.b().isEmpty()) {
            return this.f66348a;
        }
        return this.f66348a + ' ' + d(this.f66349b.b());
    }
}
