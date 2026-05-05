package jq;

import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k1 implements sr.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f42593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f42594b;

    k1(u uVar, sr.k kVar) {
        this.f42593a = kVar;
        Objects.requireNonNull(uVar);
        this.f42594b = uVar;
    }

    @Override // sr.e
    public final void a(@NonNull sr.j jVar) {
        this.f42594b.e().remove(this.f42593a);
    }
}
