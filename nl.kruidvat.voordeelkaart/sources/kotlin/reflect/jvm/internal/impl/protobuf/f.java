package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f45176b = new f(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<a, h.f<?, ?>> f45177a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f45178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45179b;

        a(Object obj, int i11) {
            this.f45178a = obj;
            this.f45179b = i11;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f45178a == aVar.f45178a && this.f45179b == aVar.f45179b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f45178a) * 65535) + this.f45179b;
        }
    }

    f() {
        this.f45177a = new HashMap();
    }

    public static f c() {
        return f45176b;
    }

    public static f d() {
        return new f();
    }

    public final void a(h.f<?, ?> fVar) {
        this.f45177a.put(new a(fVar.b(), fVar.d()), fVar);
    }

    public <ContainingType extends o> h.f<ContainingType, ?> b(ContainingType containingtype, int i11) {
        return (h.f) this.f45177a.get(new a(containingtype, i11));
    }

    private f(boolean z11) {
        this.f45177a = Collections.EMPTY_MAP;
    }
}
