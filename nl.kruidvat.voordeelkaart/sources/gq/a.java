package gq;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends lq.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    final Intent f32922a;

    public a(@NonNull Intent intent) {
        this.f32922a = intent;
    }

    @NonNull
    public Intent f() {
        return this.f32922a;
    }

    public String g() {
        String stringExtra = this.f32922a.getStringExtra("google.message_id");
        return stringExtra == null ? this.f32922a.getStringExtra("message_id") : stringExtra;
    }

    final Integer i() {
        if (this.f32922a.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f32922a.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f32922a, i11, false);
        lq.b.b(parcel, iA);
    }
}
