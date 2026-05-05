package gh;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: gh.d, reason: from toString */
/* JADX INFO: compiled from: GooglePayButtonStyling.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lgh/d;", "Landroid/os/Parcelable;", "Lgh/e;", "buttonTheme", "Lgh/f;", "buttonType", "", "cornerRadius", "<init>", "(Lgh/e;Lgh/f;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lgh/e;", "()Lgh/e;", "b", "Lgh/f;", "e", "()Lgh/f;", "c", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GooglePayButtonStyling implements Parcelable {
    public static final Parcelable.Creator<GooglePayButtonStyling> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final e buttonTheme;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final f buttonType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer cornerRadius;

    /* JADX INFO: renamed from: gh.d$a */
    /* JADX INFO: compiled from: GooglePayButtonStyling.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<GooglePayButtonStyling> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GooglePayButtonStyling createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GooglePayButtonStyling(parcel.readInt() == 0 ? null : e.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : f.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GooglePayButtonStyling[] newArray(int i11) {
            return new GooglePayButtonStyling[i11];
        }
    }

    public GooglePayButtonStyling() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getButtonTheme() {
        return this.buttonTheme;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final f getButtonType() {
        return this.buttonType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePayButtonStyling)) {
            return false;
        }
        GooglePayButtonStyling googlePayButtonStyling = (GooglePayButtonStyling) other;
        return this.buttonTheme == googlePayButtonStyling.buttonTheme && this.buttonType == googlePayButtonStyling.buttonType && s.e(this.cornerRadius, googlePayButtonStyling.cornerRadius);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public int hashCode() {
        e eVar = this.buttonTheme;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        f fVar = this.buttonType;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Integer num = this.cornerRadius;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GooglePayButtonStyling(buttonTheme=" + this.buttonTheme + ", buttonType=" + this.buttonType + ", cornerRadius=" + this.cornerRadius + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        e eVar = this.buttonTheme;
        if (eVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(eVar.name());
        }
        f fVar = this.buttonType;
        if (fVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(fVar.name());
        }
        Integer num = this.cornerRadius;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }

    public GooglePayButtonStyling(e eVar, f fVar, Integer num) {
        this.buttonTheme = eVar;
        this.buttonType = fVar;
        this.cornerRadius = num;
    }

    public /* synthetic */ GooglePayButtonStyling(e eVar, f fVar, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : eVar, (i11 & 2) != 0 ? null : fVar, (i11 & 4) != 0 ? null : num);
    }
}
