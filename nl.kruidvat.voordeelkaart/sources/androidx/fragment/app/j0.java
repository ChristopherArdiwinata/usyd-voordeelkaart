package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentManagerState.java */
/* JADX INFO: loaded from: classes3.dex */
final class j0 implements Parcelable {
    public static final Parcelable.Creator<j0> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<String> f7102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f7103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b[] f7104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f7106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f7107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<c> f7108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<FragmentManager.l> f7109h;

    /* JADX INFO: compiled from: FragmentManagerState.java */
    class a implements Parcelable.Creator<j0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j0 createFromParcel(Parcel parcel) {
            return new j0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j0[] newArray(int i11) {
            return new j0[i11];
        }
    }

    public j0() {
        this.f7106e = null;
        this.f7107f = new ArrayList<>();
        this.f7108g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f7102a);
        parcel.writeStringList(this.f7103b);
        parcel.writeTypedArray(this.f7104c, i11);
        parcel.writeInt(this.f7105d);
        parcel.writeString(this.f7106e);
        parcel.writeStringList(this.f7107f);
        parcel.writeTypedList(this.f7108g);
        parcel.writeTypedList(this.f7109h);
    }

    public j0(Parcel parcel) {
        this.f7106e = null;
        this.f7107f = new ArrayList<>();
        this.f7108g = new ArrayList<>();
        this.f7102a = parcel.createStringArrayList();
        this.f7103b = parcel.createStringArrayList();
        this.f7104c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f7105d = parcel.readInt();
        this.f7106e = parcel.readString();
        this.f7107f = parcel.createStringArrayList();
        this.f7108g = parcel.createTypedArrayList(c.CREATOR);
        this.f7109h = parcel.createTypedArrayList(FragmentManager.l.CREATOR);
    }
}
