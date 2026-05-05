package hr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends lq.a {

    @NonNull
    public static final Parcelable.Creator<j> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f35674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f35675f;

    public j(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f35670a = z11;
        this.f35671b = z12;
        this.f35672c = z13;
        this.f35673d = z14;
        this.f35674e = z15;
        this.f35675f = z16;
    }

    public boolean A() {
        return this.f35671b;
    }

    public boolean f() {
        return this.f35675f;
    }

    public boolean g() {
        return this.f35672c;
    }

    public boolean i() {
        return this.f35673d;
    }

    public boolean w() {
        return this.f35670a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, w());
        lq.b.c(parcel, 2, A());
        lq.b.c(parcel, 3, g());
        lq.b.c(parcel, 4, i());
        lq.b.c(parcel, 5, y());
        lq.b.c(parcel, 6, f());
        lq.b.b(parcel, iA);
    }

    public boolean y() {
        return this.f35674e;
    }
}
