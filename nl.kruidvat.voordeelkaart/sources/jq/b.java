package jq;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f42510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.d f42511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f42512d;

    private b(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        this.f42510b = aVar;
        this.f42511c = dVar;
        this.f42512d = str;
        this.f42509a = kq.p.b(aVar, dVar, str);
    }

    @NonNull
    public static <O extends a.d> b<O> a(@NonNull com.google.android.gms.common.api.a<O> aVar, O o11, String str) {
        return new b<>(aVar, o11, str);
    }

    @NonNull
    public final String b() {
        return this.f42510b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kq.p.a(this.f42510b, bVar.f42510b) && kq.p.a(this.f42511c, bVar.f42511c) && kq.p.a(this.f42512d, bVar.f42512d);
    }

    public final int hashCode() {
        return this.f42509a;
    }
}
