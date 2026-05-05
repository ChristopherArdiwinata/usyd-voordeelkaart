package com.ovolab.asw.consumer2.network.services;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GiftCardStatusFilter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/GiftCardStatusFilter;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "ACTIVE", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GiftCardStatusFilter implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ GiftCardStatusFilter[] $VALUES;
    public static final GiftCardStatusFilter ACTIVE = new GiftCardStatusFilter("ACTIVE", 0);
    public static final Parcelable.Creator<GiftCardStatusFilter> CREATOR;

    private static final /* synthetic */ GiftCardStatusFilter[] $values() {
        return new GiftCardStatusFilter[]{ACTIVE};
    }

    static {
        GiftCardStatusFilter[] giftCardStatusFilterArr$values = $values();
        $VALUES = giftCardStatusFilterArr$values;
        $ENTRIES = b.a(giftCardStatusFilterArr$values);
        CREATOR = new Parcelable.Creator<GiftCardStatusFilter>() { // from class: com.ovolab.asw.consumer2.network.services.GiftCardStatusFilter.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GiftCardStatusFilter createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return GiftCardStatusFilter.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GiftCardStatusFilter[] newArray(int i11) {
                return new GiftCardStatusFilter[i11];
            }
        };
    }

    private GiftCardStatusFilter(String str, int i11) {
    }

    public static a<GiftCardStatusFilter> getEntries() {
        return $ENTRIES;
    }

    public static GiftCardStatusFilter valueOf(String str) {
        return (GiftCardStatusFilter) Enum.valueOf(GiftCardStatusFilter.class, str);
    }

    public static GiftCardStatusFilter[] values() {
        return (GiftCardStatusFilter[]) $VALUES.clone();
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
