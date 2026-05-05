package com.adyen.checkout.components.core.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsTrackRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0081\b\u0018\u0000 -2\u00020\u0001:\u0001.BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J^\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0012R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b+\u0010\u0012R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b,\u0010\u0012¨\u0006/"}, d2 = {"Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "Lcom/adyen/checkout/core/internal/data/model/b;", "", AnalyticsTrackRequest.CHANNEL, AnalyticsTrackRequest.PLATFORM, "", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackInfo;", AnalyticsTrackRequest.INFO, "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackLog;", AnalyticsTrackRequest.LOGS, "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackError;", AnalyticsTrackRequest.ERRORS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getChannel", "getPlatform", "Ljava/util/List;", "getInfo", "getLogs", "getErrors", "Companion", "b", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AnalyticsTrackRequest extends b {
    private static final String CHANNEL = "channel";
    private static final String ERRORS = "errors";
    private static final String INFO = "info";
    private static final String LOGS = "logs";
    private static final String PLATFORM = "platform";
    private final String channel;
    private final List<AnalyticsTrackError> errors;
    private final List<AnalyticsTrackInfo> info;
    private final List<AnalyticsTrackLog> logs;
    private final String platform;
    public static final Parcelable.Creator<AnalyticsTrackRequest> CREATOR = new c();
    public static final b.a<AnalyticsTrackRequest> SERIALIZER = new a();

    /* JADX INFO: compiled from: AnalyticsTrackRequest.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest$a", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "modelObject", "Lorg/json/JSONObject;", "d", "(Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;)Lorg/json/JSONObject;", "jsonObject", "c", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/internal/data/model/AnalyticsTrackRequest;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements b.a<AnalyticsTrackRequest> {
        a() {
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnalyticsTrackRequest b(JSONObject jsonObject) {
            s.i(jsonObject, "jsonObject");
            try {
                return new AnalyticsTrackRequest(com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackRequest.CHANNEL), com.adyen.checkout.core.internal.data.model.a.e(jsonObject, AnalyticsTrackRequest.PLATFORM), com.adyen.checkout.core.internal.data.model.c.b(jsonObject.getJSONArray(AnalyticsTrackRequest.INFO), AnalyticsTrackInfo.SERIALIZER), com.adyen.checkout.core.internal.data.model.c.b(jsonObject.getJSONArray(AnalyticsTrackRequest.LOGS), AnalyticsTrackLog.SERIALIZER), com.adyen.checkout.core.internal.data.model.c.b(jsonObject.getJSONArray(AnalyticsTrackRequest.ERRORS), AnalyticsTrackError.SERIALIZER));
            } catch (JSONException e11) {
                throw new ModelSerializationException(AnalyticsTrackRequest.class, e11);
            }
        }

        @Override // com.adyen.checkout.core.internal.data.model.b.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public JSONObject a(AnalyticsTrackRequest modelObject) {
            s.i(modelObject, "modelObject");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(AnalyticsTrackRequest.CHANNEL, modelObject.getChannel());
                jSONObject.putOpt(AnalyticsTrackRequest.PLATFORM, modelObject.getPlatform());
                jSONObject.putOpt(AnalyticsTrackRequest.INFO, com.adyen.checkout.core.internal.data.model.c.d(modelObject.getInfo(), AnalyticsTrackInfo.SERIALIZER));
                jSONObject.putOpt(AnalyticsTrackRequest.LOGS, com.adyen.checkout.core.internal.data.model.c.d(modelObject.getLogs(), AnalyticsTrackLog.SERIALIZER));
                jSONObject.putOpt(AnalyticsTrackRequest.ERRORS, com.adyen.checkout.core.internal.data.model.c.d(modelObject.getErrors(), AnalyticsTrackError.SERIALIZER));
                return jSONObject;
            } catch (JSONException e11) {
                throw new ModelSerializationException(AnalyticsTrackRequest.class, e11);
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsTrackRequest.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements Parcelable.Creator<AnalyticsTrackRequest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnalyticsTrackRequest createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(AnalyticsTrackInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(AnalyticsTrackLog.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i15 = parcel.readInt();
                arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(AnalyticsTrackError.CREATOR.createFromParcel(parcel));
                }
            }
            return new AnalyticsTrackRequest(string, string2, arrayList, arrayList2, arrayList3);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AnalyticsTrackRequest[] newArray(int i11) {
            return new AnalyticsTrackRequest[i11];
        }
    }

    public AnalyticsTrackRequest(String str, String str2, List<AnalyticsTrackInfo> list, List<AnalyticsTrackLog> list2, List<AnalyticsTrackError> list3) {
        this.channel = str;
        this.platform = str2;
        this.info = list;
        this.logs = list2;
        this.errors = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsTrackRequest copy$default(AnalyticsTrackRequest analyticsTrackRequest, String str, String str2, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = analyticsTrackRequest.channel;
        }
        if ((i11 & 2) != 0) {
            str2 = analyticsTrackRequest.platform;
        }
        if ((i11 & 4) != 0) {
            list = analyticsTrackRequest.info;
        }
        if ((i11 & 8) != 0) {
            list2 = analyticsTrackRequest.logs;
        }
        if ((i11 & 16) != 0) {
            list3 = analyticsTrackRequest.errors;
        }
        List list4 = list3;
        List list5 = list;
        return analyticsTrackRequest.copy(str, str2, list5, list2, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final List<AnalyticsTrackInfo> component3() {
        return this.info;
    }

    public final List<AnalyticsTrackLog> component4() {
        return this.logs;
    }

    public final List<AnalyticsTrackError> component5() {
        return this.errors;
    }

    public final AnalyticsTrackRequest copy(String channel, String platform, List<AnalyticsTrackInfo> info, List<AnalyticsTrackLog> logs, List<AnalyticsTrackError> errors) {
        return new AnalyticsTrackRequest(channel, platform, info, logs, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsTrackRequest)) {
            return false;
        }
        AnalyticsTrackRequest analyticsTrackRequest = (AnalyticsTrackRequest) other;
        return s.e(this.channel, analyticsTrackRequest.channel) && s.e(this.platform, analyticsTrackRequest.platform) && s.e(this.info, analyticsTrackRequest.info) && s.e(this.logs, analyticsTrackRequest.logs) && s.e(this.errors, analyticsTrackRequest.errors);
    }

    public final String getChannel() {
        return this.channel;
    }

    public final List<AnalyticsTrackError> getErrors() {
        return this.errors;
    }

    public final List<AnalyticsTrackInfo> getInfo() {
        return this.info;
    }

    public final List<AnalyticsTrackLog> getLogs() {
        return this.logs;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        String str = this.channel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.platform;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AnalyticsTrackInfo> list = this.info;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<AnalyticsTrackLog> list2 = this.logs;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AnalyticsTrackError> list3 = this.errors;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsTrackRequest(channel=" + this.channel + ", platform=" + this.platform + ", info=" + this.info + ", logs=" + this.logs + ", errors=" + this.errors + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        parcel.writeString(this.channel);
        parcel.writeString(this.platform);
        List<AnalyticsTrackInfo> list = this.info;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<AnalyticsTrackInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        List<AnalyticsTrackLog> list2 = this.logs;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<AnalyticsTrackLog> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(parcel, flags);
            }
        }
        List<AnalyticsTrackError> list3 = this.errors;
        if (list3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list3.size());
        Iterator<AnalyticsTrackError> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(parcel, flags);
        }
    }
}
