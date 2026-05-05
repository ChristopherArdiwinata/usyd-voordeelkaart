package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2512e;

    static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i11) {
            return new ParcelableVolumeInfo[i11];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f2508a = parcel.readInt();
        this.f2510c = parcel.readInt();
        this.f2511d = parcel.readInt();
        this.f2512e = parcel.readInt();
        this.f2509b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2508a);
        parcel.writeInt(this.f2510c);
        parcel.writeInt(this.f2511d);
        parcel.writeInt(this.f2512e);
        parcel.writeInt(this.f2509b);
    }
}
