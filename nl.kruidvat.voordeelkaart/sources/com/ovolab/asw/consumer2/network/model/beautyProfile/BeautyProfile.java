package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ExcludeSerialize;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfile.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "", "name", "", "value", "multi", "", "active", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "getMulti", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getActive", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BeautyProfile {
    private final Boolean active;

    @ExcludeSerialize
    private final Boolean multi;
    private final String name;
    private final Object value;

    public BeautyProfile(String name, Object obj, Boolean bool, Boolean bool2) {
        s.i(name, "name");
        this.name = name;
        this.value = obj;
        this.multi = bool;
        this.active = bool2;
    }

    public static /* synthetic */ BeautyProfile copy$default(BeautyProfile beautyProfile, String str, Object obj, Boolean bool, Boolean bool2, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            str = beautyProfile.name;
        }
        if ((i11 & 2) != 0) {
            obj = beautyProfile.value;
        }
        if ((i11 & 4) != 0) {
            bool = beautyProfile.multi;
        }
        if ((i11 & 8) != 0) {
            bool2 = beautyProfile.active;
        }
        return beautyProfile.copy(str, obj, bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getMulti() {
        return this.multi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getActive() {
        return this.active;
    }

    public final BeautyProfile copy(String name, Object value, Boolean multi, Boolean active) {
        s.i(name, "name");
        return new BeautyProfile(name, value, multi, active);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeautyProfile)) {
            return false;
        }
        BeautyProfile beautyProfile = (BeautyProfile) other;
        return s.e(this.name, beautyProfile.name) && s.e(this.value, beautyProfile.value) && s.e(this.multi, beautyProfile.multi) && s.e(this.active, beautyProfile.active);
    }

    public final Boolean getActive() {
        return this.active;
    }

    public final Boolean getMulti() {
        return this.multi;
    }

    public final String getName() {
        return this.name;
    }

    public final Object getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        Object obj = this.value;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Boolean bool = this.multi;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.active;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "BeautyProfile(name=" + this.name + ", value=" + this.value + ", multi=" + this.multi + ", active=" + this.active + ')';
    }

    public /* synthetic */ BeautyProfile(String str, Object obj, Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj, bool, (i11 & 8) != 0 ? null : bool2);
    }
}
