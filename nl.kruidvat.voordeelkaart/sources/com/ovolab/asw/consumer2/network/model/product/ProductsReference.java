package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ProductsReference.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011¨\u0006 "}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/ProductReference;", "references", "<init>", "(Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getReferences", i.I, "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductsReference implements Parcelable {
    public static final Parcelable.Creator<ProductsReference> CREATOR = new Creator();

    @SerializedName("references")
    private final List<ProductReference> references;

    /* JADX INFO: compiled from: ProductsReference.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductsReference> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductsReference createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(ProductReference.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ProductsReference(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductsReference[] newArray(int i11) {
            return new ProductsReference[i11];
        }
    }

    /* JADX INFO: compiled from: ProductsReference.kt */
    @Keep
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0017¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference$Reference;", "Landroid/os/Parcelable;", "", "quantity", "", "referenceType", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "target", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Product;)Lcom/ovolab/asw/consumer2/network/model/product/ProductsReference$Reference;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getQuantity", "Ljava/lang/String;", "getReferenceType", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getTarget", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Reference implements Parcelable {
        public static final Parcelable.Creator<Reference> CREATOR = new Creator();

        @SerializedName("quantity")
        private final Integer quantity;

        @SerializedName("referenceType")
        private final String referenceType;

        @SerializedName("target")
        private final Product target;

        /* JADX INFO: compiled from: ProductsReference.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Creator implements Parcelable.Creator<Reference> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Reference createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return new Reference(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Product.CREATOR.createFromParcel(parcel) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Reference[] newArray(int i11) {
                return new Reference[i11];
            }
        }

        public Reference() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Reference copy$default(Reference reference, Integer num, String str, Product product, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                num = reference.quantity;
            }
            if ((i11 & 2) != 0) {
                str = reference.referenceType;
            }
            if ((i11 & 4) != 0) {
                product = reference.target;
            }
            return reference.copy(num, str, product);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getQuantity() {
            return this.quantity;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReferenceType() {
            return this.referenceType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Product getTarget() {
            return this.target;
        }

        public final Reference copy(Integer quantity, String referenceType, Product target) {
            return new Reference(quantity, referenceType, target);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reference)) {
                return false;
            }
            Reference reference = (Reference) other;
            return s.e(this.quantity, reference.quantity) && s.e(this.referenceType, reference.referenceType) && s.e(this.target, reference.target);
        }

        public final Integer getQuantity() {
            return this.quantity;
        }

        public final String getReferenceType() {
            return this.referenceType;
        }

        public final Product getTarget() {
            return this.target;
        }

        public int hashCode() {
            Integer num = this.quantity;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.referenceType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Product product = this.target;
            return iHashCode2 + (product != null ? product.hashCode() : 0);
        }

        public String toString() {
            return "Reference(quantity=" + this.quantity + ", referenceType=" + this.referenceType + ", target=" + this.target + ')';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            s.i(dest, "dest");
            Integer num = this.quantity;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            dest.writeString(this.referenceType);
            Product product = this.target;
            if (product == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                product.writeToParcel(dest, flags);
            }
        }

        public Reference(Integer num, String str, Product product) {
            this.quantity = num;
            this.referenceType = str;
            this.target = product;
        }

        public /* synthetic */ Reference(Integer num, String str, Product product, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : product);
        }
    }

    public ProductsReference(List<ProductReference> list) {
        this.references = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsReference copy$default(ProductsReference productsReference, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = productsReference.references;
        }
        return productsReference.copy(list);
    }

    public final List<ProductReference> component1() {
        return this.references;
    }

    public final ProductsReference copy(List<ProductReference> references) {
        return new ProductsReference(references);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProductsReference) && s.e(this.references, ((ProductsReference) other).references);
    }

    public final List<ProductReference> getReferences() {
        return this.references;
    }

    public int hashCode() {
        List<ProductReference> list = this.references;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "ProductsReference(references=" + this.references + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<ProductReference> list = this.references;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<ProductReference> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
