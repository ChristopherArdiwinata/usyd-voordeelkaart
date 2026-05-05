package br;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class t2 implements hv.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gv.c f11192d = new gv.c() { // from class: br.s2
        @Override // gv.c
        public final void a(Object obj, Object obj2) {
            int i11 = t2.f11193e;
            throw new EncodingException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f11193e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11194a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11195b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gv.c f11196c = f11192d;

    @Override // hv.b
    @NonNull
    public final /* bridge */ /* synthetic */ hv.b a(@NonNull Class cls, @NonNull gv.c cVar) {
        this.f11194a.put(cls, cVar);
        this.f11195b.remove(cls);
        return this;
    }

    public final u2 b() {
        return new u2(new HashMap(this.f11194a), new HashMap(this.f11195b), this.f11196c);
    }
}
