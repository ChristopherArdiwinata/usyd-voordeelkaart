package g50;

import d50.f0;
import kotlin.jvm.internal.s;
import p40.h0;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f31296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f31297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l30.m<f0> f31298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i50.e f31299d;

    public k(d components, p typeParameterResolver, l30.m<f0> delegateForDefaultTypeQualifiers) {
        s.i(components, "components");
        s.i(typeParameterResolver, "typeParameterResolver");
        s.i(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f31296a = components;
        this.f31297b = typeParameterResolver;
        this.f31298c = delegateForDefaultTypeQualifiers;
        this.f31299d = new i50.e(this, typeParameterResolver);
    }

    public final d a() {
        return this.f31296a;
    }

    public final f0 b() {
        return this.f31298c.getValue();
    }

    public final l30.m<f0> c() {
        return this.f31298c;
    }

    public final h0 d() {
        return this.f31296a.m();
    }

    public final j60.n e() {
        return this.f31296a.u();
    }

    public final p f() {
        return this.f31297b;
    }

    public final i50.e g() {
        return this.f31299d;
    }
}
