package com.ovolab.asw.consumer2.network.model.page;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PageAdapted.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00064"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "", "catalogVersionUuid", "", "contentSlots", "Lcom/ovolab/asw/consumer2/network/model/page/SlotList;", "defaultPage", "", "entries", "Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;", "name", "template", OTUXParamsKeys.OT_UX_TITLE, "typeCode", "Lcom/ovolab/asw/consumer2/network/model/page/PageType;", "uid", "uuid", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/SlotList;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/PageType;Ljava/lang/String;Ljava/lang/String;)V", "getCatalogVersionUuid", "()Ljava/lang/String;", "getContentSlots", "()Lcom/ovolab/asw/consumer2/network/model/page/SlotList;", "getDefaultPage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEntries", "()Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;", "getName", "getTemplate", "getTitle", "getTypeCode", "()Lcom/ovolab/asw/consumer2/network/model/page/PageType;", "getUid", "getUuid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/SlotList;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/page/PageType;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/PageAdapted;", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PageAdapted {

    @SerializedName("catalogVersionUuid")
    private final String catalogVersionUuid;

    @SerializedName("contentSlots")
    private final SlotList contentSlots;

    @SerializedName("defaultPage")
    private final Boolean defaultPage;

    @SerializedName("entries")
    private final KeyMapAdaptedEntry entries;

    @SerializedName("name")
    private final String name;

    @SerializedName("template")
    private final String template;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("typeCode")
    private final PageType typeCode;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("uuid")
    private final String uuid;

    public PageAdapted(String str, SlotList slotList, Boolean bool, KeyMapAdaptedEntry keyMapAdaptedEntry, String str2, String str3, String str4, PageType pageType, String str5, String str6) {
        this.catalogVersionUuid = str;
        this.contentSlots = slotList;
        this.defaultPage = bool;
        this.entries = keyMapAdaptedEntry;
        this.name = str2;
        this.template = str3;
        this.title = str4;
        this.typeCode = pageType;
        this.uid = str5;
        this.uuid = str6;
    }

    public static /* synthetic */ PageAdapted copy$default(PageAdapted pageAdapted, String str, SlotList slotList, Boolean bool, KeyMapAdaptedEntry keyMapAdaptedEntry, String str2, String str3, String str4, PageType pageType, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pageAdapted.catalogVersionUuid;
        }
        if ((i11 & 2) != 0) {
            slotList = pageAdapted.contentSlots;
        }
        if ((i11 & 4) != 0) {
            bool = pageAdapted.defaultPage;
        }
        if ((i11 & 8) != 0) {
            keyMapAdaptedEntry = pageAdapted.entries;
        }
        if ((i11 & 16) != 0) {
            str2 = pageAdapted.name;
        }
        if ((i11 & 32) != 0) {
            str3 = pageAdapted.template;
        }
        if ((i11 & 64) != 0) {
            str4 = pageAdapted.title;
        }
        if ((i11 & 128) != 0) {
            pageType = pageAdapted.typeCode;
        }
        if ((i11 & 256) != 0) {
            str5 = pageAdapted.uid;
        }
        if ((i11 & 512) != 0) {
            str6 = pageAdapted.uuid;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        PageType pageType2 = pageType;
        String str10 = str2;
        String str11 = str3;
        return pageAdapted.copy(str, slotList, bool, keyMapAdaptedEntry, str10, str11, str9, pageType2, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCatalogVersionUuid() {
        return this.catalogVersionUuid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SlotList getContentSlots() {
        return this.contentSlots;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDefaultPage() {
        return this.defaultPage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final KeyMapAdaptedEntry getEntries() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PageType getTypeCode() {
        return this.typeCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public final PageAdapted copy(String catalogVersionUuid, SlotList contentSlots, Boolean defaultPage, KeyMapAdaptedEntry entries, String name, String template, String title, PageType typeCode, String uid, String uuid) {
        return new PageAdapted(catalogVersionUuid, contentSlots, defaultPage, entries, name, template, title, typeCode, uid, uuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageAdapted)) {
            return false;
        }
        PageAdapted pageAdapted = (PageAdapted) other;
        return s.e(this.catalogVersionUuid, pageAdapted.catalogVersionUuid) && s.e(this.contentSlots, pageAdapted.contentSlots) && s.e(this.defaultPage, pageAdapted.defaultPage) && s.e(this.entries, pageAdapted.entries) && s.e(this.name, pageAdapted.name) && s.e(this.template, pageAdapted.template) && s.e(this.title, pageAdapted.title) && this.typeCode == pageAdapted.typeCode && s.e(this.uid, pageAdapted.uid) && s.e(this.uuid, pageAdapted.uuid);
    }

    public final String getCatalogVersionUuid() {
        return this.catalogVersionUuid;
    }

    public final SlotList getContentSlots() {
        return this.contentSlots;
    }

    public final Boolean getDefaultPage() {
        return this.defaultPage;
    }

    public final KeyMapAdaptedEntry getEntries() {
        return this.entries;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PageType getTypeCode() {
        return this.typeCode;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        String str = this.catalogVersionUuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SlotList slotList = this.contentSlots;
        int iHashCode2 = (iHashCode + (slotList == null ? 0 : slotList.hashCode())) * 31;
        Boolean bool = this.defaultPage;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        KeyMapAdaptedEntry keyMapAdaptedEntry = this.entries;
        int iHashCode4 = (iHashCode3 + (keyMapAdaptedEntry == null ? 0 : keyMapAdaptedEntry.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.template;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PageType pageType = this.typeCode;
        int iHashCode8 = (iHashCode7 + (pageType == null ? 0 : pageType.hashCode())) * 31;
        String str5 = this.uid;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uuid;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "PageAdapted(catalogVersionUuid=" + this.catalogVersionUuid + ", contentSlots=" + this.contentSlots + ", defaultPage=" + this.defaultPage + ", entries=" + this.entries + ", name=" + this.name + ", template=" + this.template + ", title=" + this.title + ", typeCode=" + this.typeCode + ", uid=" + this.uid + ", uuid=" + this.uuid + ')';
    }
}
