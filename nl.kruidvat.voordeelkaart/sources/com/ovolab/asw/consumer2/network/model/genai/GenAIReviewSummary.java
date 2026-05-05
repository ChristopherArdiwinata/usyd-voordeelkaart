package com.ovolab.asw.consumer2.network.model.genai;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenAIReviewSummary.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/genai/GenAIReviewSummary;", "", "productId", "", OTUXParamsKeys.OT_UX_SUMMARY, "pros", "", "cons", "customerExperience", "createdAt", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getSummary", "getPros", "()Ljava/util/List;", "getCons", "getCustomerExperience", "getCreatedAt", "getLanguage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GenAIReviewSummary {

    @SerializedName("cons")
    private final List<String> cons;

    @SerializedName("created_at")
    private final String createdAt;

    @SerializedName("customer_experience")
    private final List<String> customerExperience;

    @SerializedName("language")
    private final String language;

    @SerializedName("product_id")
    private final String productId;

    @SerializedName("pros")
    private final List<String> pros;

    @SerializedName(OTUXParamsKeys.OT_UX_SUMMARY)
    private final String summary;

    public GenAIReviewSummary() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenAIReviewSummary copy$default(GenAIReviewSummary genAIReviewSummary, String str, String str2, List list, List list2, List list3, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = genAIReviewSummary.productId;
        }
        if ((i11 & 2) != 0) {
            str2 = genAIReviewSummary.summary;
        }
        if ((i11 & 4) != 0) {
            list = genAIReviewSummary.pros;
        }
        if ((i11 & 8) != 0) {
            list2 = genAIReviewSummary.cons;
        }
        if ((i11 & 16) != 0) {
            list3 = genAIReviewSummary.customerExperience;
        }
        if ((i11 & 32) != 0) {
            str3 = genAIReviewSummary.createdAt;
        }
        if ((i11 & 64) != 0) {
            str4 = genAIReviewSummary.language;
        }
        String str5 = str3;
        String str6 = str4;
        List list4 = list3;
        List list5 = list;
        return genAIReviewSummary.copy(str, str2, list5, list2, list4, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    public final List<String> component3() {
        return this.pros;
    }

    public final List<String> component4() {
        return this.cons;
    }

    public final List<String> component5() {
        return this.customerExperience;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final GenAIReviewSummary copy(String productId, String summary, List<String> pros, List<String> cons, List<String> customerExperience, String createdAt, String language) {
        return new GenAIReviewSummary(productId, summary, pros, cons, customerExperience, createdAt, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenAIReviewSummary)) {
            return false;
        }
        GenAIReviewSummary genAIReviewSummary = (GenAIReviewSummary) other;
        return s.e(this.productId, genAIReviewSummary.productId) && s.e(this.summary, genAIReviewSummary.summary) && s.e(this.pros, genAIReviewSummary.pros) && s.e(this.cons, genAIReviewSummary.cons) && s.e(this.customerExperience, genAIReviewSummary.customerExperience) && s.e(this.createdAt, genAIReviewSummary.createdAt) && s.e(this.language, genAIReviewSummary.language);
    }

    public final List<String> getCons() {
        return this.cons;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final List<String> getCustomerExperience() {
        return this.customerExperience;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<String> getPros() {
        return this.pros;
    }

    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.summary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.pros;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.cons;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.customerExperience;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.createdAt;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.language;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "GenAIReviewSummary(productId=" + this.productId + ", summary=" + this.summary + ", pros=" + this.pros + ", cons=" + this.cons + ", customerExperience=" + this.customerExperience + ", createdAt=" + this.createdAt + ", language=" + this.language + ')';
    }

    public GenAIReviewSummary(String str, String str2, List<String> list, List<String> list2, List<String> list3, String str3, String str4) {
        this.productId = str;
        this.summary = str2;
        this.pros = list;
        this.cons = list2;
        this.customerExperience = list3;
        this.createdAt = str3;
        this.language = str4;
    }

    public /* synthetic */ GenAIReviewSummary(String str, String str2, List list, List list2, List list3, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : list2, (i11 & 16) != 0 ? null : list3, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : str4);
    }
}
