package ur;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends lq.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f76469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f76470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f76471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f76472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f76473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f76474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f76475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f76476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f76477i;

    private b() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, this.f76469a, false);
        lq.b.n(parcel, 2, this.f76470b);
        lq.b.c(parcel, 3, this.f76471c);
        lq.b.u(parcel, 4, this.f76472d, false);
        lq.b.u(parcel, 5, this.f76473e, false);
        lq.b.u(parcel, 6, this.f76474f, false);
        lq.b.u(parcel, 7, this.f76475g, false);
        lq.b.u(parcel, 8, this.f76476h, false);
        lq.b.u(parcel, 9, this.f76477i, false);
        lq.b.b(parcel, iA);
    }

    b(String str, int i11, boolean z11, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f76469a = str;
        this.f76470b = i11;
        this.f76471c = z11;
        this.f76472d = str2;
        this.f76473e = str3;
        this.f76474f = str4;
        this.f76475g = str5;
        this.f76476h = str6;
        this.f76477i = str7;
    }
}
