package n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f50162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f50163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f50164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f50165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f50166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<d> f50167f = new ArrayList<>();

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i11) {
            return new b[i11];
        }
    }

    public b() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "OTConsentPreferencesCustomPreferencesModel{Id='" + this.f50162a + "', Name='" + this.f50163b + "', Description='" + this.f50164c + "', SelectionType='" + this.f50165d + "', Required='" + this.f50166e + "', otConsentPreferencesOptionsModels=" + this.f50167f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f50162a);
        parcel.writeString(this.f50163b);
        parcel.writeString(this.f50164c);
        parcel.writeString(this.f50165d);
        parcel.writeString(this.f50166e);
    }

    public b(Parcel parcel) {
        this.f50162a = parcel.readString();
        this.f50163b = parcel.readString();
        this.f50164c = parcel.readString();
        this.f50165d = parcel.readString();
        this.f50166e = parcel.readString();
    }
}
