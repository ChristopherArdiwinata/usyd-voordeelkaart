package nq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class h extends lq.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f55013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f55014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f55015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f55016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f55018f;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f55019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f55020b;

        a(long j11, long j12) {
            q.o(j12);
            this.f55019a = j11;
            this.f55020b = j12;
        }
    }

    public h(int i11, int i12, Long l11, Long l12, int i13) {
        this.f55013a = i11;
        this.f55014b = i12;
        this.f55015c = l11;
        this.f55016d = l12;
        this.f55017e = i13;
        this.f55018f = (l11 == null || l12 == null || l12.longValue() == 0) ? null : new a(l11.longValue(), l12.longValue());
    }

    public int f() {
        return this.f55017e;
    }

    public int g() {
        return this.f55014b;
    }

    public int i() {
        return this.f55013a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.n(parcel, 1, i());
        lq.b.n(parcel, 2, g());
        lq.b.s(parcel, 3, this.f55015c, false);
        lq.b.s(parcel, 4, this.f55016d, false);
        lq.b.n(parcel, 5, f());
        lq.b.b(parcel, iA);
    }
}
