package org.jsoup.select;

import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.nodes.m;
import org.jsoup.nodes.t;

/* JADX INFO: compiled from: Collector.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static cj0.d a(d dVar, m mVar) {
        return (cj0.d) (dVar.j() ? c(dVar, mVar, m.class) : b(dVar, mVar)).collect(Collectors.toCollection(new Supplier() { // from class: cj0.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return new d();
            }
        }));
    }

    public static Stream<m> b(d dVar, m mVar) {
        dVar.i();
        return mVar.stream().filter(dVar.d(mVar));
    }

    public static <T extends t> Stream<T> c(d dVar, m mVar, Class<T> cls) {
        dVar.i();
        return mVar.L(cls).filter(dVar.c(mVar));
    }
}
