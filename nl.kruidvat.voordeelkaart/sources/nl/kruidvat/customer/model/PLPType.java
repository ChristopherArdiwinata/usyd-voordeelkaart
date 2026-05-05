package nl.kruidvat.customer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PLPType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lnl/kruidvat/customer/model/PLPType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "", "isPurchasedProduct", "()Z", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "BRAND", "CATEGORY", "PROMOTION", "SEARCH", "PURCHASED_PRODUCTS", "PURCHASED_PRODUCTS_IN_OFFER", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PLPType implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PLPType[] $VALUES;
    public static final Parcelable.Creator<PLPType> CREATOR;
    public static final PLPType BRAND = new PLPType("BRAND", 0);
    public static final PLPType CATEGORY = new PLPType("CATEGORY", 1);
    public static final PLPType PROMOTION = new PLPType("PROMOTION", 2);
    public static final PLPType SEARCH = new PLPType("SEARCH", 3);
    public static final PLPType PURCHASED_PRODUCTS = new PLPType("PURCHASED_PRODUCTS", 4);
    public static final PLPType PURCHASED_PRODUCTS_IN_OFFER = new PLPType("PURCHASED_PRODUCTS_IN_OFFER", 5);

    private static final /* synthetic */ PLPType[] $values() {
        return new PLPType[]{BRAND, CATEGORY, PROMOTION, SEARCH, PURCHASED_PRODUCTS, PURCHASED_PRODUCTS_IN_OFFER};
    }

    static {
        PLPType[] pLPTypeArr$values = $values();
        $VALUES = pLPTypeArr$values;
        $ENTRIES = b.a(pLPTypeArr$values);
        CREATOR = new Parcelable.Creator<PLPType>() { // from class: nl.kruidvat.customer.model.PLPType.Creator
            @Override // android.os.Parcelable.Creator
            public final PLPType createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return PLPType.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final PLPType[] newArray(int i11) {
                return new PLPType[i11];
            }
        };
    }

    private PLPType(String str, int i11) {
    }

    public static a<PLPType> getEntries() {
        return $ENTRIES;
    }

    public static PLPType valueOf(String str) {
        return (PLPType) Enum.valueOf(PLPType.class, str);
    }

    public static PLPType[] values() {
        return (PLPType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean isPurchasedProduct() {
        return this == PURCHASED_PRODUCTS || this == PURCHASED_PRODUCTS_IN_OFFER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
