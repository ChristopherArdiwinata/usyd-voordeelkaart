package wg0;

import java.security.Permission;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import rg0.c;

/* JADX INFO: loaded from: classes6.dex */
class b implements rg0.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Permission f84215e = new c("BC", "threadLocalEcImplicitlyCa");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Permission f84216f = new c("BC", "ecImplicitlyCa");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Permission f84217g = new c("BC", "threadLocalDhDefaultParams");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Permission f84218h = new c("BC", "DhDefaultParams");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Permission f84219i = new c("BC", "acceptableEcCurves");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Permission f84220j = new c("BC", "additionalEcParameters");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadLocal f84221a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadLocal f84222b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Set f84223c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f84224d = new HashMap();

    b() {
    }
}
