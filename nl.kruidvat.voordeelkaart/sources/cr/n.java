package cr;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements hv.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.c f22250d = new gv.c() { // from class: cr.m
        @Override // gv.c
        public final void a(Object obj, Object obj2) {
            int i11 = n.f22251e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f22251e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f22252a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f22253b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gv.c f22254c = f22250d;

    @Override // hv.b
    @NonNull
    public final /* bridge */ /* synthetic */ hv.b a(@NonNull Class cls, @NonNull gv.c cVar) {
        this.f22252a.put(cls, cVar);
        this.f22253b.remove(cls);
        return this;
    }

    public final o b() {
        return new o(new HashMap(this.f22252a), new HashMap(this.f22253b), this.f22254c);
    }
}
