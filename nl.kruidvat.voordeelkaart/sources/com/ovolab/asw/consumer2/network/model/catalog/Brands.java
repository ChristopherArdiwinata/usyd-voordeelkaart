package com.ovolab.asw.consumer2.network.model.catalog;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Brands.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/catalog/Brands;", "", "brands", "", "Lcom/ovolab/asw/consumer2/network/model/product/MasterBrand;", "<init>", "(Ljava/util/List;)V", "getBrands", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Brands {
    private final List<MasterBrand> brands;

    public Brands(List<MasterBrand> brands) {
        s.i(brands, "brands");
        this.brands = brands;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Brands copy$default(Brands brands, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = brands.brands;
        }
        return brands.copy(list);
    }

    public final List<MasterBrand> component1() {
        return this.brands;
    }

    public final Brands copy(List<MasterBrand> brands) {
        s.i(brands, "brands");
        return new Brands(brands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Brands) && s.e(this.brands, ((Brands) other).brands);
    }

    public final List<MasterBrand> getBrands() {
        return this.brands;
    }

    public int hashCode() {
        return this.brands.hashCode();
    }

    public String toString() {
        return "Brands(brands=" + this.brands + ')';
    }
}
