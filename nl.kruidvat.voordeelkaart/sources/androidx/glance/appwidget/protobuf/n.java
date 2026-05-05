package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.w;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile n f7455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final n f7456c = new n(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, w.e<?, ?>> f7457a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7459b;

        a(Object obj, int i11) {
            this.f7458a = obj;
            this.f7459b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7458a == aVar.f7458a && this.f7459b == aVar.f7459b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f7458a) * 65535) + this.f7459b;
        }
    }

    n() {
        this.f7457a = new HashMap();
    }

    public static n b() {
        n nVarA;
        if (a1.f7347d) {
            return f7456c;
        }
        n nVar = f7455b;
        if (nVar != null) {
            return nVar;
        }
        synchronized (n.class) {
            try {
                nVarA = f7455b;
                if (nVarA == null) {
                    nVarA = m.a();
                    f7455b = nVarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nVarA;
    }

    public <ContainingType extends p0> w.e<ContainingType, ?> a(ContainingType containingtype, int i11) {
        return (w.e) this.f7457a.get(new a(containingtype, i11));
    }

    n(boolean z11) {
        this.f7457a = Collections.EMPTY_MAP;
    }
}
