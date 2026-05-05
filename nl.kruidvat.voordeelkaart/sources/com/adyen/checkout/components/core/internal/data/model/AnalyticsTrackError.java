package com.adyen.checkout.components.core.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsTrackError.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0081\b\u0018\u0000 02\u00020\u0001:\u00011BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJb\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J \u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b-\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b.\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b/\u0010\u000e¨\u00062"}, d2 = {"Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", AnalyticsTrackError.ID, "", AnalyticsTrackError.TIMESTAMP, AnalyticsTrackError.COMPONENT, AnalyticsTrackError.ERROR_TYPE, AnalyticsTrackError.CODE, AnalyticsTrackError.TARGET, AnalyticsTrackError.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "Ljava/lang/Long;", "getTimestamp", "getComponent", "getErrorType", "getCode", "getTarget", "getMessage", "Companion", "b", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AnalyticsTrackError extends b {
    private static final String CODE = "code";
    private static final String COMPONENT = "component";
    private static final String ERROR_TYPE = "errorType";
    private static final String ID = "id";
    private static final String MESSAGE = "message";
    private static final String TARGET = "target";
    private static final String TIMESTAMP = "timestamp";
    private final String code;
    private final String component;
    private final String errorType;
    private final String id;
    private final String message;
    private final String target;
    private final Long timestamp;
    public static final Parcelable.Creator<AnalyticsTrackError> CREATOR = new c();
    public static final b.a<AnalyticsTrackError> SERIALIZER = new a();

    /* JADX INFO: compiled from: AnalyticsTrackError.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<AnalyticsTrackError> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnalyticsTrackError b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            try {
                String string = jsonObject.getString(AnalyticsTrackError.ID);
                s.h(string, "getString(...)");
                return new AnalyticsTrackError(string, com.adyen.checkout.core.internal.data.model.a.c(jsonObject, AnalyticsTrackError.TIMESTAMP), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackError.COMPONENT), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackError.ERROR_TYPE), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackError.CODE), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackError.TARGET), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackError.MESSAGE));
            } catch (JSONException e11) {
                throw new ModelSerializationException(AnalyticsTrackError.class, e11);
            }
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(AnalyticsTrackError modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AnalyticsTrackError.ID, modelObject.getId());
                jSONObject.putOpt(AnalyticsTrackError.TIMESTAMP, modelObject.getTimestamp());
                jSONObject.putOpt(AnalyticsTrackError.COMPONENT, modelObject.getComponent());
                jSONObject.putOpt(AnalyticsTrackError.ERROR_TYPE, modelObject.getErrorType());
                jSONObject.putOpt(AnalyticsTrackError.CODE, modelObject.getCode());
                jSONObject.putOpt(AnalyticsTrackError.TARGET, modelObject.getTarget());
                jSONObject.putOpt(AnalyticsTrackError.MESSAGE, modelObject.getMessage());
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(AnalyticsTrackError.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsTrackError.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<AnalyticsTrackError> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnalyticsTrackError createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new AnalyticsTrackError(parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AnalyticsTrackError[] newArray(int i11) {
            return new AnalyticsTrackError[i11];
        }
    }

    public AnalyticsTrackError(String id2, Long l11, String str, String str2, String str3, String str4, String str5) {
        s.i(id2, "id");
        this.id = id2;
        this.timestamp = l11;
        this.component = str;
        this.errorType = str2;
        this.code = str3;
        this.target = str4;
        this.message = str5;
    }

    public static /* synthetic */ AnalyticsTrackError copy$default(AnalyticsTrackError analyticsTrackError, String str, Long l11, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = analyticsTrackError.id;
        }
        if ((i11 & 2) != 0) {
            l11 = analyticsTrackError.timestamp;
        }
        if ((i11 & 4) != 0) {
            str2 = analyticsTrackError.component;
        }
        if ((i11 & 8) != 0) {
            str3 = analyticsTrackError.errorType;
        }
        if ((i11 & 16) != 0) {
            str4 = analyticsTrackError.code;
        }
        if ((i11 & 32) != 0) {
            str5 = analyticsTrackError.target;
        }
        if ((i11 & 64) != 0) {
            str6 = analyticsTrackError.message;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return analyticsTrackError.copy(str, l11, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final AnalyticsTrackError copy(String id2, Long timestamp, String component, String errorType, String code, String target, String message) {
        s.i(id2, "id");
        return new AnalyticsTrackError(id2, timestamp, component, errorType, code, target, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsTrackError)) {
            return false;
        }
        AnalyticsTrackError analyticsTrackError = (AnalyticsTrackError) other;
        return s.e(this.id, analyticsTrackError.id) && s.e(this.timestamp, analyticsTrackError.timestamp) && s.e(this.component, analyticsTrackError.component) && s.e(this.errorType, analyticsTrackError.errorType) && s.e(this.code, analyticsTrackError.code) && s.e(this.target, analyticsTrackError.target) && s.e(this.message, analyticsTrackError.message);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getComponent() {
        return this.component;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTarget() {
        return this.target;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Long l11 = this.timestamp;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.component;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.target;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.message;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsTrackError(id=" + this.id + ", timestamp=" + this.timestamp + ", component=" + this.component + ", errorType=" + this.errorType + ", code=" + this.code + ", target=" + this.target + ", message=" + this.message + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.id);
        Long l11 = this.timestamp;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeString(this.component);
        parcel.writeString(this.errorType);
        parcel.writeString(this.code);
        parcel.writeString(this.target);
        parcel.writeString(this.message);
    }
}
