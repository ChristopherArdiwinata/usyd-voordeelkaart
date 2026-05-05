package xy;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: xy.a, reason: from toString */
/* JADX INFO: compiled from: GandalfHomepage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0013\u0010\u0004R\u001a\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\f\u0010\u0004R\u001a\u0010\u001e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001a\u0010 \u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001f\u0010\u0004¨\u0006!"}, d2 = {"Lxy/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "pageId", "b", "c", "name", "h", OTUXParamsKeys.OT_UX_TITLE, "Z", "e", "()Z", "schedule", "g", "scheduleStart", "f", "scheduleEnd", "activeColor", "inactiveColor", "i", "urlLink", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfHomepage {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("pageId")
    private final String pageId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("schedule")
    private final boolean schedule;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("scheduleStart")
    private final String scheduleStart;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("scheduleEnd")
    private final String scheduleEnd;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("activeColor")
    private final String activeColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("inactiveColor")
    private final String inactiveColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("urlLink")
    private final String urlLink;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActiveColor() {
        return this.activeColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getInactiveColor() {
        return this.inactiveColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getSchedule() {
        return this.schedule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfHomepage)) {
            return false;
        }
        GandalfHomepage gandalfHomepage = (GandalfHomepage) other;
        return s.e(this.pageId, gandalfHomepage.pageId) && s.e(this.name, gandalfHomepage.name) && s.e(this.title, gandalfHomepage.title) && this.schedule == gandalfHomepage.schedule && s.e(this.scheduleStart, gandalfHomepage.scheduleStart) && s.e(this.scheduleEnd, gandalfHomepage.scheduleEnd) && s.e(this.activeColor, gandalfHomepage.activeColor) && s.e(this.inactiveColor, gandalfHomepage.inactiveColor) && s.e(this.urlLink, gandalfHomepage.urlLink);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getScheduleEnd() {
        return this.scheduleEnd;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getScheduleStart() {
        return this.scheduleStart;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.pageId.hashCode() * 31) + this.name.hashCode()) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.schedule)) * 31;
        String str = this.scheduleStart;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.scheduleEnd;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.activeColor.hashCode()) * 31) + this.inactiveColor.hashCode()) * 31) + this.urlLink.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getUrlLink() {
        return this.urlLink;
    }

    public String toString() {
        return "GandalfHomepage(pageId=" + this.pageId + ", name=" + this.name + ", title=" + this.title + ", schedule=" + this.schedule + ", scheduleStart=" + this.scheduleStart + ", scheduleEnd=" + this.scheduleEnd + ", activeColor=" + this.activeColor + ", inactiveColor=" + this.inactiveColor + ", urlLink=" + this.urlLink + ')';
    }
}
