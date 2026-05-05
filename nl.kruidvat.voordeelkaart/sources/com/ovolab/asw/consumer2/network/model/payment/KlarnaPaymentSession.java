package com.ovolab.asw.consumer2.network.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KlarnaPaymentSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJF\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0010\u0010\u001f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u001a\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b(\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u001b¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/payment/KlarnaPaymentSession;", "Landroid/os/Parcelable;", "", "clientToken", "", "Lcom/ovolab/asw/consumer2/network/model/payment/PaymentCategories;", "paymentCategories", "sessionId", "", "success", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/payment/KlarnaPaymentSession;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getClientToken", "Ljava/util/List;", "getPaymentCategories", "getSessionId", "Ljava/lang/Boolean;", "getSuccess", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KlarnaPaymentSession implements Parcelable {
    public static final Parcelable.Creator<KlarnaPaymentSession> CREATOR = new Creator();

    @SerializedName("clientToken")
    private final String clientToken;

    @SerializedName("paymentCategories")
    private final List<PaymentCategories> paymentCategories;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("success")
    private final Boolean success;

    /* JADX INFO: compiled from: KlarnaPaymentSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<KlarnaPaymentSession> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KlarnaPaymentSession createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(PaymentCategories.CREATOR.createFromParcel(parcel));
                }
            }
            return new KlarnaPaymentSession(string, arrayList, parcel.readString(), parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KlarnaPaymentSession[] newArray(int i11) {
            return new KlarnaPaymentSession[i11];
        }
    }

    public KlarnaPaymentSession(String str, List<PaymentCategories> list, String str2, Boolean bool) {
        this.clientToken = str;
        this.paymentCategories = list;
        this.sessionId = str2;
        this.success = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KlarnaPaymentSession copy$default(KlarnaPaymentSession klarnaPaymentSession, String str, List list, String str2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = klarnaPaymentSession.clientToken;
        }
        if ((i11 & 2) != 0) {
            list = klarnaPaymentSession.paymentCategories;
        }
        if ((i11 & 4) != 0) {
            str2 = klarnaPaymentSession.sessionId;
        }
        if ((i11 & 8) != 0) {
            bool = klarnaPaymentSession.success;
        }
        return klarnaPaymentSession.copy(str, list, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientToken() {
        return this.clientToken;
    }

    public final List<PaymentCategories> component2() {
        return this.paymentCategories;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    public final KlarnaPaymentSession copy(String clientToken, List<PaymentCategories> paymentCategories, String sessionId, Boolean success) {
        return new KlarnaPaymentSession(clientToken, paymentCategories, sessionId, success);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KlarnaPaymentSession)) {
            return false;
        }
        KlarnaPaymentSession klarnaPaymentSession = (KlarnaPaymentSession) other;
        return s.e(this.clientToken, klarnaPaymentSession.clientToken) && s.e(this.paymentCategories, klarnaPaymentSession.paymentCategories) && s.e(this.sessionId, klarnaPaymentSession.sessionId) && s.e(this.success, klarnaPaymentSession.success);
    }

    public final String getClientToken() {
        return this.clientToken;
    }

    public final List<PaymentCategories> getPaymentCategories() {
        return this.paymentCategories;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        String str = this.clientToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PaymentCategories> list = this.paymentCategories;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.success;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "KlarnaPaymentSession(clientToken=" + this.clientToken + ", paymentCategories=" + this.paymentCategories + ", sessionId=" + this.sessionId + ", success=" + this.success + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.clientToken);
        List<PaymentCategories> list = this.paymentCategories;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PaymentCategories> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.sessionId);
        Boolean bool = this.success;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
