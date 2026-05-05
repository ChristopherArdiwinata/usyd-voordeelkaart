package m60;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import k60.t0;
import k60.x1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.l1;

/* JADX INFO: compiled from: ErrorTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f49480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f49481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f49482c;

    public j(k kind, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        this.f49480a = kind;
        this.f49481b = formatParams;
        String strB = b.ERROR_TYPE.b();
        String strB2 = kind.b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strB2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        s.h(str, "format(...)");
        String str2 = String.format(strB, Arrays.copyOf(new Object[]{str}, 1));
        s.h(str2, "format(...)");
        this.f49482c = str2;
    }

    public final k b() {
        return this.f49480a;
    }

    public final String c(int i11) {
        return this.f49481b[i11];
    }

    @Override // k60.x1
    public m40.j f() {
        return m40.g.f49200h.a();
    }

    @Override // k60.x1
    public x1 g(l60.g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // k60.x1
    public List<l1> getParameters() {
        return u.n();
    }

    @Override // k60.x1
    public p40.h h() {
        return l.f49483a.h();
    }

    @Override // k60.x1
    public boolean i() {
        return false;
    }

    @Override // k60.x1
    public Collection<t0> m() {
        return u.n();
    }

    public String toString() {
        return this.f49482c;
    }
}
