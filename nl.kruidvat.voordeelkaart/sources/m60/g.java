package m60;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: ErrorScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public class g implements d60.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f49471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f49472c;

    public g(h kind, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        this.f49471b = kind;
        String strB = kind.b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strB, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        s.h(str, "format(...)");
        this.f49472c = str;
    }

    @Override // d60.k
    public Set<t50.f> a() {
        return a1.d();
    }

    @Override // d60.k
    public Set<t50.f> d() {
        return a1.d();
    }

    @Override // d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        s.i(kindFilter, "kindFilter");
        s.i(nameFilter, "nameFilter");
        return u.n();
    }

    @Override // d60.k
    public Set<t50.f> f() {
        return a1.d();
    }

    @Override // d60.n
    public p40.h g(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        String str = String.format(b.ERROR_CLASS.b(), Arrays.copyOf(new Object[]{name}, 1));
        s.h(str, "format(...)");
        t50.f fVarL = t50.f.l(str);
        s.h(fVarL, "special(...)");
        return new a(fVarL);
    }

    @Override // d60.k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set<f1> b(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        return a1.c(new c(l.f49483a.h()));
    }

    @Override // d60.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<y0> c(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        return l.f49483a.j();
    }

    protected final String j() {
        return this.f49472c;
    }

    public String toString() {
        return "ErrorScope{" + this.f49472c + '}';
    }
}
