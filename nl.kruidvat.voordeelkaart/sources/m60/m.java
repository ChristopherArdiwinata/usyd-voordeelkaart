package m60;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.s;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: ThrowingScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(h kind, String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
    }

    @Override // m60.g, d60.k
    public Set<t50.f> a() {
        throw new IllegalStateException();
    }

    @Override // m60.g, d60.k
    public Set<t50.f> d() {
        throw new IllegalStateException();
    }

    @Override // m60.g, d60.n
    public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        s.i(kindFilter, "kindFilter");
        s.i(nameFilter, "nameFilter");
        throw new IllegalStateException(j());
    }

    @Override // m60.g, d60.k
    public Set<t50.f> f() {
        throw new IllegalStateException();
    }

    @Override // m60.g, d60.n
    public p40.h g(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // m60.g, d60.k
    /* JADX INFO: renamed from: h */
    public Set<f1> b(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // m60.g, d60.k
    /* JADX INFO: renamed from: i */
    public Set<y0> c(t50.f name, x40.b location) {
        s.i(name, "name");
        s.i(location, "location");
        throw new IllegalStateException(j() + ", required name: " + name);
    }

    @Override // m60.g
    public String toString() {
        return "ThrowingScope{" + j() + '}';
    }
}
