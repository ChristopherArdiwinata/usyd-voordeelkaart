package xy;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: xy.b, reason: from toString */
/* JADX INFO: compiled from: GandalfMultipleHPResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lxy/b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "Lxy/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "gandalfPages", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfMultipleHPResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR)
    private final String backgroundColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("gandalfPages")
    private final List<GandalfHomepage> gandalfPages;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<GandalfHomepage> b() {
        return this.gandalfPages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfMultipleHPResponse)) {
            return false;
        }
        GandalfMultipleHPResponse gandalfMultipleHPResponse = (GandalfMultipleHPResponse) other;
        return s.e(this.backgroundColor, gandalfMultipleHPResponse.backgroundColor) && s.e(this.gandalfPages, gandalfMultipleHPResponse.gandalfPages);
    }

    public int hashCode() {
        return (this.backgroundColor.hashCode() * 31) + this.gandalfPages.hashCode();
    }

    public String toString() {
        return "GandalfMultipleHPResponse(backgroundColor=" + this.backgroundColor + ", gandalfPages=" + this.gandalfPages + ')';
    }
}
