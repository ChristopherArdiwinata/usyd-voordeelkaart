package com.ovolab.asw.consumer2.network.model.page;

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
/* JADX INFO: compiled from: PageAdapted.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/PageType;", "Landroid/os/Parcelable;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "CATALOG_PAGE", "CATEGORY_PAGE", "CONTENT_PAGE", "PRODUCT_PAGE", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PageType implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PageType[] $VALUES;
    public static final Parcelable.Creator<PageType> CREATOR;
    private final String value;
    public static final PageType CATALOG_PAGE = new PageType("CATALOG_PAGE", 0, "CatalogPage");
    public static final PageType CATEGORY_PAGE = new PageType("CATEGORY_PAGE", 1, "CategoryPage");
    public static final PageType CONTENT_PAGE = new PageType("CONTENT_PAGE", 2, "ContentPage");
    public static final PageType PRODUCT_PAGE = new PageType("PRODUCT_PAGE", 3, "ProductPage");

    private static final /* synthetic */ PageType[] $values() {
        return new PageType[]{CATALOG_PAGE, CATEGORY_PAGE, CONTENT_PAGE, PRODUCT_PAGE};
    }

    static {
        PageType[] pageTypeArr$values = $values();
        $VALUES = pageTypeArr$values;
        $ENTRIES = b.a(pageTypeArr$values);
        CREATOR = new Parcelable.Creator<PageType>() { // from class: com.ovolab.asw.consumer2.network.model.page.PageType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PageType createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return PageType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PageType[] newArray(int i11) {
                return new PageType[i11];
            }
        };
    }

    private PageType(String str, int i11, String str2) {
        this.value = str2;
    }

    public static a<PageType> getEntries() {
        return $ENTRIES;
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
