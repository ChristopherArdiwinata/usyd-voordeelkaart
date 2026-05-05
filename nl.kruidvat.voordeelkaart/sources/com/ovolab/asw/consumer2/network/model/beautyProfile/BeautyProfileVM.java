package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileVM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J/\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfileVM;", "", "id", "", "categoryName", "productSKUs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getCategoryName", "getProductSKUs", "()Ljava/util/List;", "multi", "", "getMulti", "()Z", "toBeautyProfile", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfileVM {
    public static final String VM_CATEGORY_10_API_KEY = "vm_cat10";
    public static final String VM_CATEGORY_1_API_KEY = "vm_cat1";
    public static final String VM_CATEGORY_2_API_KEY = "vm_cat2";
    public static final String VM_CATEGORY_3_API_KEY = "vm_cat3";
    public static final String VM_CATEGORY_4_API_KEY = "vm_cat4";
    public static final String VM_CATEGORY_5_API_KEY = "vm_cat5";
    public static final String VM_CATEGORY_6_API_KEY = "vm_cat6";
    public static final String VM_CATEGORY_7_API_KEY = "vm_cat7";
    public static final String VM_CATEGORY_8_API_KEY = "vm_cat8";
    public static final String VM_CATEGORY_9_API_KEY = "vm_cat9";
    private final String categoryName;
    private final String id;
    private final boolean multi;
    private final List<String> productSKUs;

    public BeautyProfileVM(String id2, String str, List<String> productSKUs) {
        s.i(id2, "id");
        s.i(productSKUs, "productSKUs");
        this.id = id2;
        this.categoryName = str;
        this.productSKUs = productSKUs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BeautyProfileVM copy$default(BeautyProfileVM beautyProfileVM, String str, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = beautyProfileVM.id;
        }
        if ((i11 & 2) != 0) {
            str2 = beautyProfileVM.categoryName;
        }
        if ((i11 & 4) != 0) {
            list = beautyProfileVM.productSKUs;
        }
        return beautyProfileVM.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final List<String> component3() {
        return this.productSKUs;
    }

    public final BeautyProfileVM copy(String id2, String categoryName, List<String> productSKUs) {
        s.i(id2, "id");
        s.i(productSKUs, "productSKUs");
        return new BeautyProfileVM(id2, categoryName, productSKUs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfileVM)) {
            return false;
        }
        BeautyProfileVM beautyProfileVM = (BeautyProfileVM) other;
        return s.e(this.id, beautyProfileVM.id) && s.e(this.categoryName, beautyProfileVM.categoryName) && s.e(this.productSKUs, beautyProfileVM.productSKUs);
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public final List<String> getProductSKUs() {
        return this.productSKUs;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.categoryName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.productSKUs.hashCode();
    }

    public final BeautyProfile toBeautyProfile() {
        return new BeautyProfile(this.id, u.C0(u.P0(u.e(this.categoryName), this.productSKUs), ",", null, null, 0, null, null, 62, null), Boolean.valueOf(this.multi), null, 8, null);
    }

    public String toString() {
        return "BeautyProfileVM(id=" + this.id + ", categoryName=" + this.categoryName + ", productSKUs=" + this.productSKUs + ')';
    }
}
