package wk;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.sessions.core.SessionSetupConfiguration;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: wk.a, reason: from toString */
/* JADX INFO: compiled from: SessionDetails.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010Jr\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J \u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b3\u0010\u0014R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b,\u00106R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b4\u0010\u0014¨\u00067"}, d2 = {"Lwk/a;", "Landroid/os/Parcelable;", "", "id", "sessionData", "Lcom/adyen/checkout/components/core/Amount;", "amount", "expiresAt", "returnUrl", "Lcom/adyen/checkout/sessions/core/SessionSetupConfiguration;", "sessionSetupConfiguration", "shopperLocale", "Lcom/adyen/checkout/core/Environment;", "environment", "clientKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/components/core/Amount;Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/sessions/core/SessionSetupConfiguration;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/components/core/Amount;Ljava/lang/String;Ljava/lang/String;Lcom/adyen/checkout/sessions/core/SessionSetupConfiguration;Ljava/lang/String;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)Lwk/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "g", "b", "k", "c", "Lcom/adyen/checkout/components/core/Amount;", "f", "()Lcom/adyen/checkout/components/core/Amount;", "d", "getExpiresAt", "e", "i", "Lcom/adyen/checkout/sessions/core/SessionSetupConfiguration;", "s", "()Lcom/adyen/checkout/sessions/core/SessionSetupConfiguration;", "u", "h", "Lcom/adyen/checkout/core/Environment;", "()Lcom/adyen/checkout/core/Environment;", "sessions-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SessionDetails implements Parcelable {
    public static final Parcelable.Creator<SessionDetails> CREATOR = new C1254a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String sessionData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Amount amount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String expiresAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String returnUrl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final SessionSetupConfiguration sessionSetupConfiguration;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String shopperLocale;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final Environment environment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientKey;

    /* JADX INFO: renamed from: wk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionDetails.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1254a implements Parcelable.Creator<SessionDetails> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SessionDetails createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new SessionDetails(parcel.readString(), parcel.readString(), (Amount) parcel.readParcelable(SessionDetails.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : SessionSetupConfiguration.CREATOR.createFromParcel(parcel), parcel.readString(), (Environment) parcel.readParcelable(SessionDetails.class.getClassLoader()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SessionDetails[] newArray(int i11) {
            return new SessionDetails[i11];
        }
    }

    public SessionDetails(String id2, String sessionData, Amount amount, String expiresAt, String str, SessionSetupConfiguration sessionSetupConfiguration, String str2, Environment environment, String clientKey) {
        s.i(id2, "id");
        s.i(sessionData, "sessionData");
        s.i(expiresAt, "expiresAt");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        this.id = id2;
        this.sessionData = sessionData;
        this.amount = amount;
        this.expiresAt = expiresAt;
        this.returnUrl = str;
        this.sessionSetupConfiguration = sessionSetupConfiguration;
        this.shopperLocale = str2;
        this.environment = environment;
        this.clientKey = clientKey;
    }

    public static /* synthetic */ SessionDetails e(SessionDetails sessionDetails, String str, String str2, Amount amount, String str3, String str4, SessionSetupConfiguration sessionSetupConfiguration, String str5, Environment environment, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sessionDetails.id;
        }
        if ((i11 & 2) != 0) {
            str2 = sessionDetails.sessionData;
        }
        if ((i11 & 4) != 0) {
            amount = sessionDetails.amount;
        }
        if ((i11 & 8) != 0) {
            str3 = sessionDetails.expiresAt;
        }
        if ((i11 & 16) != 0) {
            str4 = sessionDetails.returnUrl;
        }
        if ((i11 & 32) != 0) {
            sessionSetupConfiguration = sessionDetails.sessionSetupConfiguration;
        }
        if ((i11 & 64) != 0) {
            str5 = sessionDetails.shopperLocale;
        }
        if ((i11 & 128) != 0) {
            environment = sessionDetails.environment;
        }
        if ((i11 & 256) != 0) {
            str6 = sessionDetails.clientKey;
        }
        Environment environment2 = environment;
        String str7 = str6;
        SessionSetupConfiguration sessionSetupConfiguration2 = sessionSetupConfiguration;
        String str8 = str5;
        String str9 = str4;
        Amount amount2 = amount;
        return sessionDetails.a(str, str2, amount2, str3, str9, sessionSetupConfiguration2, str8, environment2, str7);
    }

    public final SessionDetails a(String id2, String sessionData, Amount amount, String expiresAt, String returnUrl, SessionSetupConfiguration sessionSetupConfiguration, String shopperLocale, Environment environment, String clientKey) {
        s.i(id2, "id");
        s.i(sessionData, "sessionData");
        s.i(expiresAt, "expiresAt");
        s.i(environment, "environment");
        s.i(clientKey, "clientKey");
        return new SessionDetails(id2, sessionData, amount, expiresAt, returnUrl, sessionSetupConfiguration, shopperLocale, environment, clientKey);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionDetails)) {
            return false;
        }
        SessionDetails sessionDetails = (SessionDetails) other;
        return s.e(this.id, sessionDetails.id) && s.e(this.sessionData, sessionDetails.sessionData) && s.e(this.amount, sessionDetails.amount) && s.e(this.expiresAt, sessionDetails.expiresAt) && s.e(this.returnUrl, sessionDetails.returnUrl) && s.e(this.sessionSetupConfiguration, sessionDetails.sessionSetupConfiguration) && s.e(this.shopperLocale, sessionDetails.shopperLocale) && s.e(this.environment, sessionDetails.environment) && s.e(this.clientKey, sessionDetails.clientKey);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Amount getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.sessionData.hashCode()) * 31;
        Amount amount = this.amount;
        int iHashCode2 = (((iHashCode + (amount == null ? 0 : amount.hashCode())) * 31) + this.expiresAt.hashCode()) * 31;
        String str = this.returnUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        SessionSetupConfiguration sessionSetupConfiguration = this.sessionSetupConfiguration;
        int iHashCode4 = (iHashCode3 + (sessionSetupConfiguration == null ? 0 : sessionSetupConfiguration.hashCode())) * 31;
        String str2 = this.shopperLocale;
        return ((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.environment.hashCode()) * 31) + this.clientKey.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSessionData() {
        return this.sessionData;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final SessionSetupConfiguration getSessionSetupConfiguration() {
        return this.sessionSetupConfiguration;
    }

    public String toString() {
        return "SessionDetails(id=" + this.id + ", sessionData=" + this.sessionData + ", amount=" + this.amount + ", expiresAt=" + this.expiresAt + ", returnUrl=" + this.returnUrl + ", sessionSetupConfiguration=" + this.sessionSetupConfiguration + ", shopperLocale=" + this.shopperLocale + ", environment=" + this.environment + ", clientKey=" + this.clientKey + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getShopperLocale() {
        return this.shopperLocale;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.sessionData);
        parcel.writeParcelable(this.amount, flags);
        parcel.writeString(this.expiresAt);
        parcel.writeString(this.returnUrl);
        SessionSetupConfiguration sessionSetupConfiguration = this.sessionSetupConfiguration;
        if (sessionSetupConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sessionSetupConfiguration.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.shopperLocale);
        parcel.writeParcelable(this.environment, flags);
        parcel.writeString(this.clientKey);
    }
}
