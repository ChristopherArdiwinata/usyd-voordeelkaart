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
/* JADX INFO: compiled from: Order.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b=\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bE¨\u0006F"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Status;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "CANCELLED", "CANCELLING", "COMPLETED", "CREATED", "FRAUD_CHECKED", "IN_PROGRESS", "ON_VALIDATION", "ORDER_PLACED_NOTIFICATION_SENT", "ORDER_SPLIT", "PAYMENT_AMOUNT_NOT_RESERVED", "PAYMENT_AMOUNT_RESERVED", "PAYMENT_AUTHORIZED", "PAYMENT_BLACKLISTED", "PAYMENT_CAPTURED", "PAYMENT_NOT_AUTHORIZED", "PAYMENT_NOT_CAPTURED", "PAYMENT_NOT_VOIDED", "PARTIALLY_CANCELLED", "PROCESSING_ERROR", "SHIPPED", "SUSPENDED", "TAX_NOT_COMMITTED", "TAX_NOT_REQUOTED", "TAX_NOT_VOIDED", "WAIT_FRAUD_MANUAL_CHECK", "CREATED_AND_APPROVED", "AMENDED", "CHECKED_INVALID", "ON_HOLD_CLINICAL_APPROVAL", "AWAITS_CAPTURE_DECISION", "WAITING", "CANCELLED_STORE", "CHECKED_VALID", "CLINICAL_APPROVAL", "CONFIRMATION_FAILED_COURIER", "DELIVERED", "DELIVERED_FAILED_COURIER", "DELIVERED_TO_STORE", "EGIFT_CARD_ERROR", "NOT_PICKED_UP_IN_STORE", "NOT_SHIPPED", "PAID_AND_SHIPPED", "PAID_READY_TO_COLLECT", "PARTIALLY_SHIPPED", "PICKED", "PICKED_COURIER", "PICKED_UP_IN_STORE", "PLACED_NOTIFICATION_SENT", "RECEIVED_AT_STORE", "READY", "REFUNDED", "REPLACED", "SHIPPED_TO_STORE", "PRE_ORDER", "READY_FOR_PICKUP", "DELIVERY_COMPLETED", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Status implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Status[] $VALUES;
    public static final Parcelable.Creator<Status> CREATOR;
    public static final Status CANCELLED = new Status("CANCELLED", 0);
    public static final Status CANCELLING = new Status("CANCELLING", 1);
    public static final Status COMPLETED = new Status("COMPLETED", 2);
    public static final Status CREATED = new Status("CREATED", 3);
    public static final Status FRAUD_CHECKED = new Status("FRAUD_CHECKED", 4);
    public static final Status IN_PROGRESS = new Status("IN_PROGRESS", 5);
    public static final Status ON_VALIDATION = new Status("ON_VALIDATION", 6);
    public static final Status ORDER_PLACED_NOTIFICATION_SENT = new Status("ORDER_PLACED_NOTIFICATION_SENT", 7);
    public static final Status ORDER_SPLIT = new Status("ORDER_SPLIT", 8);
    public static final Status PAYMENT_AMOUNT_NOT_RESERVED = new Status("PAYMENT_AMOUNT_NOT_RESERVED", 9);
    public static final Status PAYMENT_AMOUNT_RESERVED = new Status("PAYMENT_AMOUNT_RESERVED", 10);
    public static final Status PAYMENT_AUTHORIZED = new Status("PAYMENT_AUTHORIZED", 11);
    public static final Status PAYMENT_BLACKLISTED = new Status("PAYMENT_BLACKLISTED", 12);
    public static final Status PAYMENT_CAPTURED = new Status("PAYMENT_CAPTURED", 13);
    public static final Status PAYMENT_NOT_AUTHORIZED = new Status("PAYMENT_NOT_AUTHORIZED", 14);
    public static final Status PAYMENT_NOT_CAPTURED = new Status("PAYMENT_NOT_CAPTURED", 15);
    public static final Status PAYMENT_NOT_VOIDED = new Status("PAYMENT_NOT_VOIDED", 16);
    public static final Status PARTIALLY_CANCELLED = new Status("PARTIALLY_CANCELLED", 17);
    public static final Status PROCESSING_ERROR = new Status("PROCESSING_ERROR", 18);
    public static final Status SHIPPED = new Status("SHIPPED", 19);
    public static final Status SUSPENDED = new Status("SUSPENDED", 20);
    public static final Status TAX_NOT_COMMITTED = new Status("TAX_NOT_COMMITTED", 21);
    public static final Status TAX_NOT_REQUOTED = new Status("TAX_NOT_REQUOTED", 22);
    public static final Status TAX_NOT_VOIDED = new Status("TAX_NOT_VOIDED", 23);
    public static final Status WAIT_FRAUD_MANUAL_CHECK = new Status("WAIT_FRAUD_MANUAL_CHECK", 24);
    public static final Status CREATED_AND_APPROVED = new Status("CREATED_AND_APPROVED", 25);
    public static final Status AMENDED = new Status("AMENDED", 26);
    public static final Status CHECKED_INVALID = new Status("CHECKED_INVALID", 27);
    public static final Status ON_HOLD_CLINICAL_APPROVAL = new Status("ON_HOLD_CLINICAL_APPROVAL", 28);
    public static final Status AWAITS_CAPTURE_DECISION = new Status("AWAITS_CAPTURE_DECISION", 29);
    public static final Status WAITING = new Status("WAITING", 30);
    public static final Status CANCELLED_STORE = new Status("CANCELLED_STORE", 31);
    public static final Status CHECKED_VALID = new Status("CHECKED_VALID", 32);
    public static final Status CLINICAL_APPROVAL = new Status("CLINICAL_APPROVAL", 33);
    public static final Status CONFIRMATION_FAILED_COURIER = new Status("CONFIRMATION_FAILED_COURIER", 34);
    public static final Status DELIVERED = new Status("DELIVERED", 35);
    public static final Status DELIVERED_FAILED_COURIER = new Status("DELIVERED_FAILED_COURIER", 36);
    public static final Status DELIVERED_TO_STORE = new Status("DELIVERED_TO_STORE", 37);
    public static final Status EGIFT_CARD_ERROR = new Status("EGIFT_CARD_ERROR", 38);
    public static final Status NOT_PICKED_UP_IN_STORE = new Status("NOT_PICKED_UP_IN_STORE", 39);
    public static final Status NOT_SHIPPED = new Status("NOT_SHIPPED", 40);
    public static final Status PAID_AND_SHIPPED = new Status("PAID_AND_SHIPPED", 41);
    public static final Status PAID_READY_TO_COLLECT = new Status("PAID_READY_TO_COLLECT", 42);
    public static final Status PARTIALLY_SHIPPED = new Status("PARTIALLY_SHIPPED", 43);
    public static final Status PICKED = new Status("PICKED", 44);
    public static final Status PICKED_COURIER = new Status("PICKED_COURIER", 45);
    public static final Status PICKED_UP_IN_STORE = new Status("PICKED_UP_IN_STORE", 46);
    public static final Status PLACED_NOTIFICATION_SENT = new Status("PLACED_NOTIFICATION_SENT", 47);
    public static final Status RECEIVED_AT_STORE = new Status("RECEIVED_AT_STORE", 48);
    public static final Status READY = new Status("READY", 49);
    public static final Status REFUNDED = new Status("REFUNDED", 50);
    public static final Status REPLACED = new Status("REPLACED", 51);
    public static final Status SHIPPED_TO_STORE = new Status("SHIPPED_TO_STORE", 52);
    public static final Status PRE_ORDER = new Status("PRE_ORDER", 53);
    public static final Status READY_FOR_PICKUP = new Status("READY_FOR_PICKUP", 54);
    public static final Status DELIVERY_COMPLETED = new Status("DELIVERY_COMPLETED", 55);

    private static final /* synthetic */ Status[] $values() {
        return new Status[]{CANCELLED, CANCELLING, COMPLETED, CREATED, FRAUD_CHECKED, IN_PROGRESS, ON_VALIDATION, ORDER_PLACED_NOTIFICATION_SENT, ORDER_SPLIT, PAYMENT_AMOUNT_NOT_RESERVED, PAYMENT_AMOUNT_RESERVED, PAYMENT_AUTHORIZED, PAYMENT_BLACKLISTED, PAYMENT_CAPTURED, PAYMENT_NOT_AUTHORIZED, PAYMENT_NOT_CAPTURED, PAYMENT_NOT_VOIDED, PARTIALLY_CANCELLED, PROCESSING_ERROR, SHIPPED, SUSPENDED, TAX_NOT_COMMITTED, TAX_NOT_REQUOTED, TAX_NOT_VOIDED, WAIT_FRAUD_MANUAL_CHECK, CREATED_AND_APPROVED, AMENDED, CHECKED_INVALID, ON_HOLD_CLINICAL_APPROVAL, AWAITS_CAPTURE_DECISION, WAITING, CANCELLED_STORE, CHECKED_VALID, CLINICAL_APPROVAL, CONFIRMATION_FAILED_COURIER, DELIVERED, DELIVERED_FAILED_COURIER, DELIVERED_TO_STORE, EGIFT_CARD_ERROR, NOT_PICKED_UP_IN_STORE, NOT_SHIPPED, PAID_AND_SHIPPED, PAID_READY_TO_COLLECT, PARTIALLY_SHIPPED, PICKED, PICKED_COURIER, PICKED_UP_IN_STORE, PLACED_NOTIFICATION_SENT, RECEIVED_AT_STORE, READY, REFUNDED, REPLACED, SHIPPED_TO_STORE, PRE_ORDER, READY_FOR_PICKUP, DELIVERY_COMPLETED};
    }

    static {
        Status[] statusArr$values = $values();
        $VALUES = statusArr$values;
        $ENTRIES = b.a(statusArr$values);
        CREATOR = new Parcelable.Creator<Status>() { // from class: com.ovolab.asw.consumer2.network.model.order.Status.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Status createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return Status.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Status[] newArray(int i11) {
                return new Status[i11];
            }
        };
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
