package hg0;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class g implements cg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f35219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cg0.c f35220b;

    public g(cg0.c cVar, SecureRandom secureRandom) {
        this.f35219a = cg0.h.e(secureRandom);
        this.f35220b = cVar;
    }

    public cg0.c a() {
        return this.f35220b;
    }

    public SecureRandom b() {
        return this.f35219a;
    }
}
