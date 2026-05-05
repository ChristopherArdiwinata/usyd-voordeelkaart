package ec0;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: renamed from: ec0.l, reason: from toString */
/* JADX INFO: compiled from: EngagementAuthToken.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lec0/l;", "Landroid/os/Parcelable;", "", "customerLanguage", "customerIdentifier", "", "customerLoyaltyStatus", "customerConsent", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getCustomerLanguage", "b", "getCustomerIdentifier", "c", "Z", "getCustomerLoyaltyStatus", "()Z", "d", "getCustomerConsent", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EngagementAuthToken implements Parcelable {
    public static final Parcelable.Creator<EngagementAuthToken> CREATOR = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f25431e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("customer_language")
    private final String customerLanguage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("customer_identifier")
    private final String customerIdentifier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("customer_loyalty_status")
    private final boolean customerLoyaltyStatus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("customer_consent")
    private final boolean customerConsent;

    /* JADX INFO: renamed from: ec0.l$a */
    /* JADX INFO: compiled from: EngagementAuthToken.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<EngagementAuthToken> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EngagementAuthToken createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.s.i(parcel, "parcel");
            return new EngagementAuthToken(parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EngagementAuthToken[] newArray(int i11) {
            return new EngagementAuthToken[i11];
        }
    }

    public EngagementAuthToken(String customerLanguage, String customerIdentifier, boolean z11, boolean z12) {
        kotlin.jvm.internal.s.i(customerLanguage, "customerLanguage");
        kotlin.jvm.internal.s.i(customerIdentifier, "customerIdentifier");
        this.customerLanguage = customerLanguage;
        this.customerIdentifier = customerIdentifier;
        this.customerLoyaltyStatus = z11;
        this.customerConsent = z12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngagementAuthToken)) {
            return false;
        }
        EngagementAuthToken engagementAuthToken = (EngagementAuthToken) other;
        return kotlin.jvm.internal.s.e(this.customerLanguage, engagementAuthToken.customerLanguage) && kotlin.jvm.internal.s.e(this.customerIdentifier, engagementAuthToken.customerIdentifier) && this.customerLoyaltyStatus == engagementAuthToken.customerLoyaltyStatus && this.customerConsent == engagementAuthToken.customerConsent;
    }

    public int hashCode() {
        return (((((this.customerLanguage.hashCode() * 31) + this.customerIdentifier.hashCode()) * 31) + Boolean.hashCode(this.customerLoyaltyStatus)) * 31) + Boolean.hashCode(this.customerConsent);
    }

    public String toString() {
        return "EngagementAuthToken(customerLanguage=" + this.customerLanguage + ", customerIdentifier=" + this.customerIdentifier + ", customerLoyaltyStatus=" + this.customerLoyaltyStatus + ", customerConsent=" + this.customerConsent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        kotlin.jvm.internal.s.i(dest, "dest");
        dest.writeString(this.customerLanguage);
        dest.writeString(this.customerIdentifier);
        dest.writeInt(this.customerLoyaltyStatus ? 1 : 0);
        dest.writeInt(this.customerConsent ? 1 : 0);
    }
}
