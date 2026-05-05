package m10;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: QueueItEngineOptions.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f48995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f48996b;

    /* JADX INFO: compiled from: QueueItEngineOptions.java */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i11) {
            return new d[i11];
        }
    }

    public d() {
    }

    public static d a() {
        return new d(true, "");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return this.f48995a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f48995a ? 1 : 0);
        parcel.writeString(this.f48996b);
    }

    public d(boolean z11, String str) {
        this.f48995a = z11;
        this.f48996b = str;
    }

    protected d(Parcel parcel) {
        this.f48995a = parcel.readInt() != 0;
        this.f48996b = parcel.readString();
    }
}
