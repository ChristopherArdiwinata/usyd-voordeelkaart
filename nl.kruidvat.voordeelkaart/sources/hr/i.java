package hr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends lq.a implements iq.f {

    @NonNull
    public static final Parcelable.Creator<i> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f35668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f35669b;

    public i(@NonNull Status status, j jVar) {
        this.f35668a = status;
        this.f35669b = jVar;
    }

    @Override // iq.f
    @NonNull
    public Status a() {
        return this.f35668a;
    }

    public j f() {
        return this.f35669b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, a(), i11, false);
        lq.b.t(parcel, 2, f(), i11, false);
        lq.b.b(parcel, iA);
    }
}
