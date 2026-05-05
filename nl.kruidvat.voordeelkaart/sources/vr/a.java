package vr;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import kq.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f81532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Status f81533b;

    public a(T t11, @NonNull Status status) {
        this.f81532a = t11;
        this.f81533b = status;
    }

    public T a() {
        return (T) this.f81532a;
    }

    @NonNull
    public Status b() {
        return this.f81533b;
    }

    @NonNull
    public String toString() {
        return p.c(this).a("status", this.f81533b).a("result", this.f81532a).toString();
    }

    public a(@NonNull Status status) {
        this(null, status);
    }
}
