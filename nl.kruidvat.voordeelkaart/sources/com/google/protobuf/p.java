package com.google.protobuf;

import com.google.protobuf.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f20446b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile p f20447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final p f20448d = new p(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, y.e<?, ?>> f20449a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f20450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20451b;

        a(Object obj, int i11) {
            this.f20450a = obj;
            this.f20451b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20450a == aVar.f20450a && this.f20451b == aVar.f20451b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f20450a) * 65535) + this.f20451b;
        }
    }

    p() {
        this.f20449a = new HashMap();
    }

    public static p b() {
        p pVarA;
        if (!f20446b) {
            return f20448d;
        }
        p pVar = f20447c;
        if (pVar != null) {
            return pVar;
        }
        synchronized (p.class) {
            try {
                pVarA = f20447c;
                if (pVarA == null) {
                    pVarA = o.a();
                    f20447c = pVarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pVarA;
    }

    public <ContainingType extends u0> y.e<ContainingType, ?> a(ContainingType containingtype, int i11) {
        return (y.e) this.f20449a.get(new a(containingtype, i11));
    }

    p(boolean z11) {
        this.f20449a = Collections.EMPTY_MAP;
    }
}
