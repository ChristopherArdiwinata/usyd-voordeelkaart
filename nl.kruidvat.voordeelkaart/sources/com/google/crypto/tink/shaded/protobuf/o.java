package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.x;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18847b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile o f18848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final o f18849d = new o(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, x.e<?, ?>> f18850a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f18851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18852b;

        a(Object obj, int i11) {
            this.f18851a = obj;
            this.f18852b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18851a == aVar.f18851a && this.f18852b == aVar.f18852b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f18851a) * 65535) + this.f18852b;
        }
    }

    o() {
        this.f18850a = new HashMap();
    }

    public static o b() {
        o oVarA;
        o oVar = f18848c;
        if (oVar != null) {
            return oVar;
        }
        synchronized (o.class) {
            try {
                oVarA = f18848c;
                if (oVarA == null) {
                    oVarA = f18847b ? n.a() : f18849d;
                    f18848c = oVarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVarA;
    }

    public <ContainingType extends p0> x.e<ContainingType, ?> a(ContainingType containingtype, int i11) {
        return (x.e) this.f18850a.get(new a(containingtype, i11));
    }

    o(boolean z11) {
        this.f18850a = Collections.EMPTY_MAP;
    }
}
