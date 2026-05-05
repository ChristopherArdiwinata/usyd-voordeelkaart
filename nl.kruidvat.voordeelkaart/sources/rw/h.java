package rw;

import android.content.Context;
import mu.q;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t11);
    }

    public static mu.c<?> b(String str, String str2) {
        return mu.c.l(f.a(str, str2), f.class);
    }

    public static mu.c<?> c(final String str, final a<Context> aVar) {
        return mu.c.m(f.class).b(q.k(Context.class)).f(new mu.g() { // from class: rw.g
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return f.a(str, aVar.a((Context) dVar.a(Context.class)));
            }
        }).d();
    }
}
