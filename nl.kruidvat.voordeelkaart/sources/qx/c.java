package qx;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f63841a = new HashMap();

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f63842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final yv.b f63843b;

        public <RemoteT extends b> a(@NonNull Class<RemoteT> cls, @NonNull yv.b<Object> bVar) {
            this.f63842a = cls;
            this.f63843b = bVar;
        }

        final yv.b a() {
            return this.f63843b;
        }

        final Class b() {
            return this.f63842a;
        }
    }

    public c(@NonNull Set<a> set) {
        for (a aVar : set) {
            this.f63841a.put(aVar.b(), aVar.a());
        }
    }
}
