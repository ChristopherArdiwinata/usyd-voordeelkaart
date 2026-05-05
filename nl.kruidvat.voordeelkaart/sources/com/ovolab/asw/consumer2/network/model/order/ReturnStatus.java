package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReturnRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/ReturnStatus;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "RETURN_CREATED", "RETURN_WAIT", "RETURN_VALIDATED", "REFUND_AUTO", "REFUND_MANU", "RETURN_REFUNDED", "PARCEL_LOST", "PARCEL_LOST_REFUNDED", "ACCEPTED", "CANCELED", "REJECTED", "WAIT", "RECEIVED", "PAYMENT_REVERSED", "WAIT_RETURN", "RETURN_ACCEPTED", "RETURN_REJECTED", "WAIT_REFUND", "PAYMENT_REVERSAL_FAILED", "RETRACTED", "PICK_UP_REFUSED", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ReturnStatus implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ReturnStatus[] $VALUES;
    public static final Parcelable.Creator<ReturnStatus> CREATOR;
    public static final ReturnStatus RETURN_CREATED = new ReturnStatus("RETURN_CREATED", 0);
    public static final ReturnStatus RETURN_WAIT = new ReturnStatus("RETURN_WAIT", 1);
    public static final ReturnStatus RETURN_VALIDATED = new ReturnStatus("RETURN_VALIDATED", 2);
    public static final ReturnStatus REFUND_AUTO = new ReturnStatus("REFUND_AUTO", 3);
    public static final ReturnStatus REFUND_MANU = new ReturnStatus("REFUND_MANU", 4);
    public static final ReturnStatus RETURN_REFUNDED = new ReturnStatus("RETURN_REFUNDED", 5);
    public static final ReturnStatus PARCEL_LOST = new ReturnStatus("PARCEL_LOST", 6);
    public static final ReturnStatus PARCEL_LOST_REFUNDED = new ReturnStatus("PARCEL_LOST_REFUNDED", 7);
    public static final ReturnStatus ACCEPTED = new ReturnStatus("ACCEPTED", 8);
    public static final ReturnStatus CANCELED = new ReturnStatus("CANCELED", 9);
    public static final ReturnStatus REJECTED = new ReturnStatus("REJECTED", 10);
    public static final ReturnStatus WAIT = new ReturnStatus("WAIT", 11);
    public static final ReturnStatus RECEIVED = new ReturnStatus("RECEIVED", 12);
    public static final ReturnStatus PAYMENT_REVERSED = new ReturnStatus("PAYMENT_REVERSED", 13);
    public static final ReturnStatus WAIT_RETURN = new ReturnStatus("WAIT_RETURN", 14);
    public static final ReturnStatus RETURN_ACCEPTED = new ReturnStatus("RETURN_ACCEPTED", 15);
    public static final ReturnStatus RETURN_REJECTED = new ReturnStatus("RETURN_REJECTED", 16);
    public static final ReturnStatus WAIT_REFUND = new ReturnStatus("WAIT_REFUND", 17);
    public static final ReturnStatus PAYMENT_REVERSAL_FAILED = new ReturnStatus("PAYMENT_REVERSAL_FAILED", 18);
    public static final ReturnStatus RETRACTED = new ReturnStatus("RETRACTED", 19);
    public static final ReturnStatus PICK_UP_REFUSED = new ReturnStatus("PICK_UP_REFUSED", 20);

    private static final /* synthetic */ ReturnStatus[] $values() {
        return new ReturnStatus[]{RETURN_CREATED, RETURN_WAIT, RETURN_VALIDATED, REFUND_AUTO, REFUND_MANU, RETURN_REFUNDED, PARCEL_LOST, PARCEL_LOST_REFUNDED, ACCEPTED, CANCELED, REJECTED, WAIT, RECEIVED, PAYMENT_REVERSED, WAIT_RETURN, RETURN_ACCEPTED, RETURN_REJECTED, WAIT_REFUND, PAYMENT_REVERSAL_FAILED, RETRACTED, PICK_UP_REFUSED};
    }

    static {
        ReturnStatus[] returnStatusArr$values = $values();
        $VALUES = returnStatusArr$values;
        $ENTRIES = b.a(returnStatusArr$values);
        CREATOR = new Parcelable.Creator<ReturnStatus>() { // from class: com.ovolab.asw.consumer2.network.model.order.ReturnStatus.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReturnStatus createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return ReturnStatus.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReturnStatus[] newArray(int i11) {
                return new ReturnStatus[i11];
            }
        };
    }

    private ReturnStatus(String str, int i11) {
    }

    public static a<ReturnStatus> getEntries() {
        return $ENTRIES;
    }

    public static ReturnStatus valueOf(String str) {
        return (ReturnStatus) Enum.valueOf(ReturnStatus.class, str);
    }

    public static ReturnStatus[] values() {
        return (ReturnStatus[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
