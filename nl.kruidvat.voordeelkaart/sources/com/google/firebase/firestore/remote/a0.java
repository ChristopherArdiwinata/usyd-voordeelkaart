package com.google.firebase.firestore.remote;

import java.util.HashMap;
import java.util.Map;
import nv.g;

/* JADX INFO: compiled from: TargetState.java */
/* JADX INFO: loaded from: classes4.dex */
final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19429a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<pv.k, g.a> f19430b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f19431c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.protobuf.i f19432d = com.google.protobuf.i.f20331b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19433e = false;

    /* JADX INFO: compiled from: TargetState.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19434a;

        static {
            int[] iArr = new int[g.a.values().length];
            f19434a = iArr;
            try {
                iArr[g.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19434a[g.a.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19434a[g.a.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    a0() {
    }

    void a(pv.k kVar, g.a aVar) {
        this.f19431c = true;
        this.f19430b.put(kVar, aVar);
    }

    void b() {
        this.f19431c = false;
        this.f19430b.clear();
    }

    boolean c() {
        return this.f19431c;
    }

    boolean d() {
        return this.f19433e;
    }

    boolean e() {
        return this.f19429a != 0;
    }

    void f() {
        this.f19431c = true;
        this.f19433e = true;
    }

    void g() {
        this.f19429a++;
    }

    void h() {
        this.f19429a--;
    }

    void i(pv.k kVar) {
        this.f19431c = true;
        this.f19430b.remove(kVar);
    }

    uv.q j() {
        cv.e<pv.k> eVarD = pv.k.d();
        cv.e<pv.k> eVarD2 = pv.k.d();
        cv.e<pv.k> eVarD3 = pv.k.d();
        cv.e<pv.k> eVarA = eVarD;
        cv.e<pv.k> eVarA2 = eVarD2;
        cv.e<pv.k> eVarA3 = eVarD3;
        for (Map.Entry<pv.k, g.a> entry : this.f19430b.entrySet()) {
            pv.k key = entry.getKey();
            g.a value = entry.getValue();
            int i11 = a.f19434a[value.ordinal()];
            if (i11 == 1) {
                eVarA = eVarA.a(key);
            } else if (i11 == 2) {
                eVarA2 = eVarA2.a(key);
            } else {
                if (i11 != 3) {
                    throw vv.b.a("Encountered invalid change type: %s", value);
                }
                eVarA3 = eVarA3.a(key);
            }
        }
        return new uv.q(this.f19432d, this.f19433e, eVarA, eVarA2, eVarA3);
    }

    void k(com.google.protobuf.i iVar) {
        if (iVar.isEmpty()) {
            return;
        }
        this.f19431c = true;
        this.f19432d = iVar;
    }
}
