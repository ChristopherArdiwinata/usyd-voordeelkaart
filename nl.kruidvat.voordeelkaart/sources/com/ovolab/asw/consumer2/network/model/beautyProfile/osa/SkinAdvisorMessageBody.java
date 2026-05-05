package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import androidx.annotation.Keep;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SkinAdvisorMessageBody.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorMessageBody;", "", StatusResponse.PAYLOAD, "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorMessageBodyPayload;", "type", "", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorMessageBodyPayload;Ljava/lang/String;)V", "getPayload", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorMessageBodyPayload;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SkinAdvisorMessageBody {
    private final SkinAdvisorMessageBodyPayload payload;
    private final String type;

    public SkinAdvisorMessageBody(SkinAdvisorMessageBodyPayload skinAdvisorMessageBodyPayload, String str) {
        this.payload = skinAdvisorMessageBodyPayload;
        this.type = str;
    }

    public static /* synthetic */ SkinAdvisorMessageBody copy$default(SkinAdvisorMessageBody skinAdvisorMessageBody, SkinAdvisorMessageBodyPayload skinAdvisorMessageBodyPayload, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            skinAdvisorMessageBodyPayload = skinAdvisorMessageBody.payload;
        }
        if ((i11 & 2) != 0) {
            str = skinAdvisorMessageBody.type;
        }
        return skinAdvisorMessageBody.copy(skinAdvisorMessageBodyPayload, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SkinAdvisorMessageBodyPayload getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final SkinAdvisorMessageBody copy(SkinAdvisorMessageBodyPayload payload, String type) {
        return new SkinAdvisorMessageBody(payload, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinAdvisorMessageBody)) {
            return false;
        }
        SkinAdvisorMessageBody skinAdvisorMessageBody = (SkinAdvisorMessageBody) other;
        return s.e(this.payload, skinAdvisorMessageBody.payload) && s.e(this.type, skinAdvisorMessageBody.type);
    }

    public final SkinAdvisorMessageBodyPayload getPayload() {
        return this.payload;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        SkinAdvisorMessageBodyPayload skinAdvisorMessageBodyPayload = this.payload;
        int iHashCode = (skinAdvisorMessageBodyPayload == null ? 0 : skinAdvisorMessageBodyPayload.hashCode()) * 31;
        String str = this.type;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SkinAdvisorMessageBody(payload=" + this.payload + ", type=" + this.type + ')';
    }
}
