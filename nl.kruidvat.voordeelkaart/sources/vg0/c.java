package vg0;

import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes6.dex */
public class c extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Provider f81034b;

    public c() {
        super(f());
    }

    private static synchronized Provider f() {
        Provider provider = Security.getProvider("BC");
        if (provider instanceof wg0.a) {
            return provider;
        }
        if (f81034b != null) {
            return f81034b;
        }
        f81034b = new wg0.a();
        return f81034b;
    }
}
