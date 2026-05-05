package com.ovolab.asw.consumer2.network.model.product;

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
/* JADX INFO: compiled from: ProductInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductInformationKeys;", "Landroid/os/Parcelable;", "", "", "key", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "BASE_NOTES", "HEART_NOTES", "IGC_USES", "INGREDIENTS", "TOP_NOTES", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ProductInformationKeys implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ProductInformationKeys[] $VALUES;
    public static final Parcelable.Creator<ProductInformationKeys> CREATOR;
    private final String key;
    public static final ProductInformationKeys BASE_NOTES = new ProductInformationKeys("BASE_NOTES", 0, "informativeText3");
    public static final ProductInformationKeys HEART_NOTES = new ProductInformationKeys("HEART_NOTES", 1, "informativeText2");
    public static final ProductInformationKeys IGC_USES = new ProductInformationKeys("IGC_USES", 2, "uses");
    public static final ProductInformationKeys INGREDIENTS = new ProductInformationKeys("INGREDIENTS", 3, "ingredients");
    public static final ProductInformationKeys TOP_NOTES = new ProductInformationKeys("TOP_NOTES", 4, "informativeText1");

    private static final /* synthetic */ ProductInformationKeys[] $values() {
        return new ProductInformationKeys[]{BASE_NOTES, HEART_NOTES, IGC_USES, INGREDIENTS, TOP_NOTES};
    }

    static {
        ProductInformationKeys[] productInformationKeysArr$values = $values();
        $VALUES = productInformationKeysArr$values;
        $ENTRIES = b.a(productInformationKeysArr$values);
        CREATOR = new Parcelable.Creator<ProductInformationKeys>() { // from class: com.ovolab.asw.consumer2.network.model.product.ProductInformationKeys.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductInformationKeys createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return ProductInformationKeys.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ProductInformationKeys[] newArray(int i11) {
                return new ProductInformationKeys[i11];
            }
        };
    }

    private ProductInformationKeys(String str, int i11, String str2) {
        this.key = str2;
    }

    public static a<ProductInformationKeys> getEntries() {
        return $ENTRIES;
    }

    public static ProductInformationKeys valueOf(String str) {
        return (ProductInformationKeys) Enum.valueOf(ProductInformationKeys.class, str);
    }

    public static ProductInformationKeys[] values() {
        return (ProductInformationKeys[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getKey() {
        return this.key;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
