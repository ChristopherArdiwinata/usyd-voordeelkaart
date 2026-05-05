package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX INFO: compiled from: AgeVerificationResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;", "result", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;)Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;", "getResult", "Status", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AgeVerificationResponse implements Parcelable {
    public static final Parcelable.Creator<AgeVerificationResponse> CREATOR = new Creator();

    @SerializedName("result")
    private final Status result;

    /* JADX INFO: compiled from: AgeVerificationResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<AgeVerificationResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AgeVerificationResponse createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AgeVerificationResponse(parcel.readInt() == 0 ? null : Status.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AgeVerificationResponse[] newArray(int i11) {
            return new AgeVerificationResponse[i11];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AgeVerificationResponse.kt */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "MISMATCH", "ERROR", "INVALID", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Status {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status SUCCESS = new Status("SUCCESS", 0);
        public static final Status MISMATCH = new Status("MISMATCH", 1);
        public static final Status ERROR = new Status("ERROR", 2);
        public static final Status INVALID = new Status("INVALID", 3);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{SUCCESS, MISMATCH, ERROR, INVALID};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = b.a(statusArr$values);
        }

        private Status(String str, int i11) {
        }

        public static a<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public AgeVerificationResponse(Status status) {
        this.result = status;
    }

    public static /* synthetic */ AgeVerificationResponse copy$default(AgeVerificationResponse ageVerificationResponse, Status status, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            status = ageVerificationResponse.result;
        }
        return ageVerificationResponse.copy(status);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getResult() {
        return this.result;
    }

    public final AgeVerificationResponse copy(Status result) {
        return new AgeVerificationResponse(result);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AgeVerificationResponse) && this.result == ((AgeVerificationResponse) other).result;
    }

    public final Status getResult() {
        return this.result;
    }

    public int hashCode() {
        Status status = this.result;
        if (status == null) {
            return 0;
        }
        return status.hashCode();
    }

    public String toString() {
        return "AgeVerificationResponse(result=" + this.result + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Status status = this.result;
        if (status == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(status.name());
        }
    }
}
