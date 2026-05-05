package com.ovolab.asw.consumer2.network.model.genai;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GenAIProductComparisonCheck.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonCheck;", "", "exists", "", "productKey", "", "language", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getExists", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProductKey", "()Ljava/lang/String;", "getLanguage", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/genai/GenAIProductComparisonCheck;", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GenAIProductComparisonCheck {

    @SerializedName("exists")
    private final Boolean exists;

    @SerializedName("language")
    private final String language;

    @SerializedName("product_key")
    private final String productKey;

    public GenAIProductComparisonCheck() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ GenAIProductComparisonCheck copy$default(GenAIProductComparisonCheck genAIProductComparisonCheck, Boolean bool, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = genAIProductComparisonCheck.exists;
        }
        if ((i11 & 2) != 0) {
            str = genAIProductComparisonCheck.productKey;
        }
        if ((i11 & 4) != 0) {
            str2 = genAIProductComparisonCheck.language;
        }
        return genAIProductComparisonCheck.copy(bool, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getExists() {
        return this.exists;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductKey() {
        return this.productKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final GenAIProductComparisonCheck copy(Boolean exists, String productKey, String language) {
        return new GenAIProductComparisonCheck(exists, productKey, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenAIProductComparisonCheck)) {
            return false;
        }
        GenAIProductComparisonCheck genAIProductComparisonCheck = (GenAIProductComparisonCheck) other;
        return s.e(this.exists, genAIProductComparisonCheck.exists) && s.e(this.productKey, genAIProductComparisonCheck.productKey) && s.e(this.language, genAIProductComparisonCheck.language);
    }

    public final Boolean getExists() {
        return this.exists;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getProductKey() {
        return this.productKey;
    }

    public int hashCode() {
        Boolean bool = this.exists;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.productKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.language;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GenAIProductComparisonCheck(exists=" + this.exists + ", productKey=" + this.productKey + ", language=" + this.language + ')';
    }

    public GenAIProductComparisonCheck(Boolean bool, String str, String str2) {
        this.exists = bool;
        this.productKey = str;
        this.language = str2;
    }

    public /* synthetic */ GenAIProductComparisonCheck(Boolean bool, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
    }
}
