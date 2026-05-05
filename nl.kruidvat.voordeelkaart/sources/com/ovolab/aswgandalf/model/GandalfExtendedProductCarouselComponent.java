package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJL\u0010\u001d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\rHÖ\u0001¢\u0006\u0004\b \u0010\u000fJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u001c¨\u0006-"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfExtendedProductCarouselComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "gandalfProducts", "Lcom/ovolab/aswgandalf/model/GandalfProductsAdditionalInformation;", "gandalfProductsAdditionalInformation", "", "content", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "gandalfDigitalSavings", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)Lcom/ovolab/aswgandalf/model/GandalfExtendedProductCarouselComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getGandalfProducts", "getGandalfProductsAdditionalInformation", "Ljava/lang/String;", "getContent", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "getGandalfDigitalSavings", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfExtendedProductCarouselComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfExtendedProductCarouselComponent> CREATOR = new Creator();

    @SerializedName("content")
    private final String content;

    @SerializedName("gandalfDigitalSavings")
    private final GandalfDigitalSavings gandalfDigitalSavings;

    @SerializedName("gandalfProducts")
    private final List<Product> gandalfProducts;

    @SerializedName("gandalfProductsAdditionalInformation")
    private final List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation;

    /* JADX INFO: compiled from: GandalfExtendedProductCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfExtendedProductCarouselComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfExtendedProductCarouselComponent createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(parcel.readParcelable(GandalfExtendedProductCarouselComponent.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(GandalfProductsAdditionalInformation.CREATOR.createFromParcel(parcel));
                }
            }
            return new GandalfExtendedProductCarouselComponent(arrayList, arrayList2, parcel.readString(), parcel.readInt() != 0 ? GandalfDigitalSavings.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfExtendedProductCarouselComponent[] newArray(int i11) {
            return new GandalfExtendedProductCarouselComponent[i11];
        }
    }

    public GandalfExtendedProductCarouselComponent() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GandalfExtendedProductCarouselComponent copy$default(GandalfExtendedProductCarouselComponent gandalfExtendedProductCarouselComponent, List list, List list2, String str, GandalfDigitalSavings gandalfDigitalSavings, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = gandalfExtendedProductCarouselComponent.gandalfProducts;
        }
        if ((i11 & 2) != 0) {
            list2 = gandalfExtendedProductCarouselComponent.gandalfProductsAdditionalInformation;
        }
        if ((i11 & 4) != 0) {
            str = gandalfExtendedProductCarouselComponent.content;
        }
        if ((i11 & 8) != 0) {
            gandalfDigitalSavings = gandalfExtendedProductCarouselComponent.gandalfDigitalSavings;
        }
        return gandalfExtendedProductCarouselComponent.copy(list, list2, str, gandalfDigitalSavings);
    }

    public final List<Product> component1() {
        return this.gandalfProducts;
    }

    public final List<GandalfProductsAdditionalInformation> component2() {
        return this.gandalfProductsAdditionalInformation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public final GandalfExtendedProductCarouselComponent copy(List<Product> gandalfProducts, List<GandalfProductsAdditionalInformation> gandalfProductsAdditionalInformation, String content, GandalfDigitalSavings gandalfDigitalSavings) {
        return new GandalfExtendedProductCarouselComponent(gandalfProducts, gandalfProductsAdditionalInformation, content, gandalfDigitalSavings);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfExtendedProductCarouselComponent)) {
            return false;
        }
        GandalfExtendedProductCarouselComponent gandalfExtendedProductCarouselComponent = (GandalfExtendedProductCarouselComponent) other;
        return s.e(this.gandalfProducts, gandalfExtendedProductCarouselComponent.gandalfProducts) && s.e(this.gandalfProductsAdditionalInformation, gandalfExtendedProductCarouselComponent.gandalfProductsAdditionalInformation) && s.e(this.content, gandalfExtendedProductCarouselComponent.content) && s.e(this.gandalfDigitalSavings, gandalfExtendedProductCarouselComponent.gandalfDigitalSavings);
    }

    public final String getContent() {
        return this.content;
    }

    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public final List<Product> getGandalfProducts() {
        return this.gandalfProducts;
    }

    public final List<GandalfProductsAdditionalInformation> getGandalfProductsAdditionalInformation() {
        return this.gandalfProductsAdditionalInformation;
    }

    public int hashCode() {
        List<Product> list = this.gandalfProducts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GandalfProductsAdditionalInformation> list2 = this.gandalfProductsAdditionalInformation;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.content;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfDigitalSavings;
        return iHashCode3 + (gandalfDigitalSavings != null ? gandalfDigitalSavings.hashCode() : 0);
    }

    public String toString() {
        return "GandalfExtendedProductCarouselComponent(gandalfProducts=" + this.gandalfProducts + ", gandalfProductsAdditionalInformation=" + this.gandalfProductsAdditionalInformation + ", content=" + this.content + ", gandalfDigitalSavings=" + this.gandalfDigitalSavings + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Product> list = this.gandalfProducts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Product> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
        }
        List<GandalfProductsAdditionalInformation> list2 = this.gandalfProductsAdditionalInformation;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<GandalfProductsAdditionalInformation> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.content);
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfDigitalSavings;
        if (gandalfDigitalSavings == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfDigitalSavings.writeToParcel(dest, flags);
        }
    }

    public GandalfExtendedProductCarouselComponent(List<Product> list, List<GandalfProductsAdditionalInformation> list2, String str, GandalfDigitalSavings gandalfDigitalSavings) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfProducts = list;
        this.gandalfProductsAdditionalInformation = list2;
        this.content = str;
        this.gandalfDigitalSavings = gandalfDigitalSavings;
    }

    public /* synthetic */ GandalfExtendedProductCarouselComponent(List list, List list2, String str, GandalfDigitalSavings gandalfDigitalSavings, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : gandalfDigitalSavings);
    }
}
