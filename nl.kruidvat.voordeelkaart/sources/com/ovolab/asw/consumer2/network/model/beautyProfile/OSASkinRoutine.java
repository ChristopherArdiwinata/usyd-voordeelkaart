package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileOSA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinRoutine;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "id", "getId", "multi", "", "getMulti", "()Z", "toBeautyProfile", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "component1", "copy", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OSASkinRoutine {
    private final String id;
    private final boolean multi;
    private final String value;

    public OSASkinRoutine(String value) {
        s.i(value, "value");
        this.value = value;
        this.id = BeautyProfileOSA.OSA_SKINCARE_ROUTINE_API_KEY;
    }

    public static /* synthetic */ OSASkinRoutine copy$default(OSASkinRoutine oSASkinRoutine, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = oSASkinRoutine.value;
        }
        return oSASkinRoutine.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final OSASkinRoutine copy(String value) {
        s.i(value, "value");
        return new OSASkinRoutine(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OSASkinRoutine) && s.e(this.value, ((OSASkinRoutine) other).value);
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public final BeautyProfile toBeautyProfile() {
        return new BeautyProfile(this.id, this.value, Boolean.valueOf(this.multi), null, 8, null);
    }

    public String toString() {
        return "OSASkinRoutine(value=" + this.value + ')';
    }
}
