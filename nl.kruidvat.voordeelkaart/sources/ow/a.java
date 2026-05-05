package ow;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.firebase.perf.util.l;
import java.util.List;
import java.util.concurrent.TimeUnit;
import qw.k;

/* JADX INFO: compiled from: PerfSession.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0913a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f59046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59047c;

    /* JADX INFO: renamed from: ow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PerfSession.java */
    class C0913a implements Parcelable.Creator<a> {
        C0913a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(@NonNull Parcel parcel) {
            return new a(parcel, (C0913a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i11) {
            return new a[i11];
        }
    }

    /* synthetic */ a(Parcel parcel, C0913a c0913a) {
        this(parcel);
    }

    public static k[] e(@NonNull List<a> list) {
        if (list.isEmpty()) {
            return null;
        }
        k[] kVarArr = new k[list.size()];
        k kVarA = list.get(0).a();
        boolean z11 = false;
        for (int i11 = 1; i11 < list.size(); i11++) {
            k kVarA2 = list.get(i11).a();
            if (z11 || !list.get(i11).s()) {
                kVarArr[i11] = kVarA2;
            } else {
                kVarArr[0] = kVarA2;
                kVarArr[i11] = kVarA;
                z11 = true;
            }
        }
        if (!z11) {
            kVarArr[0] = kVarA;
        }
        return kVarArr;
    }

    public static a f(@NonNull String str) {
        a aVar = new a(str.replace("-", ""), new com.google.firebase.perf.util.a());
        aVar.w(y());
        return aVar;
    }

    public static boolean y() {
        com.google.firebase.perf.config.a aVarG = com.google.firebase.perf.config.a.g();
        return aVarG.K() && Math.random() < aVarG.D();
    }

    public k a() {
        k.c cVarC = k.g0().C(this.f59045a);
        if (this.f59047c) {
            cVarC.B(qw.l.GAUGES_AND_SYSTEM_EVENTS);
        }
        return cVarC.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public l g() {
        return this.f59046b;
    }

    public boolean i() {
        return this.f59047c;
    }

    public boolean k() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f59046b.f()) > com.google.firebase.perf.config.a.g().A();
    }

    public boolean s() {
        return this.f59047c;
    }

    public String u() {
        return this.f59045a;
    }

    public void w(boolean z11) {
        this.f59047c = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.f59045a);
        parcel.writeByte(this.f59047c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f59046b, 0);
    }

    public a(String str, com.google.firebase.perf.util.a aVar) {
        this.f59047c = false;
        this.f59045a = str;
        this.f59046b = aVar.a();
    }

    private a(@NonNull Parcel parcel) {
        this.f59047c = false;
        this.f59045a = parcel.readString();
        this.f59047c = parcel.readByte() != 0;
        this.f59046b = (l) parcel.readParcelable(l.class.getClassLoader());
    }
}
