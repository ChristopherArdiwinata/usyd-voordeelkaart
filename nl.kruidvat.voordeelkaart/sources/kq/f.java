package kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends lq.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR = new g1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f45344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f45345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f45346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f45347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f45349f;

    public f(@NonNull s sVar, boolean z11, boolean z12, int[] iArr, int i11, int[] iArr2) {
        this.f45344a = sVar;
        this.f45345b = z11;
        this.f45346c = z12;
        this.f45347d = iArr;
        this.f45348e = i11;
        this.f45349f = iArr2;
    }

    @NonNull
    public final s A() {
        return this.f45344a;
    }

    public int f() {
        return this.f45348e;
    }

    public int[] g() {
        return this.f45347d;
    }

    public int[] i() {
        return this.f45349f;
    }

    public boolean w() {
        return this.f45345b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.t(parcel, 1, this.f45344a, i11, false);
        lq.b.c(parcel, 2, w());
        lq.b.c(parcel, 3, y());
        lq.b.o(parcel, 4, g(), false);
        lq.b.n(parcel, 5, f());
        lq.b.o(parcel, 6, i(), false);
        lq.b.b(parcel, iA);
    }

    public boolean y() {
        return this.f45346c;
    }
}
