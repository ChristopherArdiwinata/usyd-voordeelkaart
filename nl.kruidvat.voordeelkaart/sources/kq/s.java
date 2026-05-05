package kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class s extends lq.a {

    @NonNull
    public static final Parcelable.Creator<s> CREATOR = new w0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45443e;

    public s(int i11, boolean z11, boolean z12, int i12, int i13) {
        this.f45439a = i11;
        this.f45440b = z11;
        this.f45441c = z12;
        this.f45442d = i12;
        this.f45443e = i13;
    }

    public int f() {
        return this.f45442d;
    }

    public int g() {
        return this.f45443e;
    }

    public boolean i() {
        return this.f45440b;
    }

    public boolean w() {
        return this.f45441c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, y());
        lq.b.c(parcel, 2, i());
        lq.b.c(parcel, 3, w());
        lq.b.n(parcel, 4, f());
        lq.b.n(parcel, 5, g());
        lq.b.b(parcel, iA);
    }

    public int y() {
        return this.f45439a;
    }
}
