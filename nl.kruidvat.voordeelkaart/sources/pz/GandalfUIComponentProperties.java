package pz;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import v4.r1;

/* JADX INFO: renamed from: pz.b, reason: from toString */
/* JADX INFO: compiled from: GandalfUIComponentProperties.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b-\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0001\u001bBÝ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJæ\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b*\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b:\u00101\u001a\u0004\b;\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b3\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b=\u00101\u001a\u0004\b5\u0010\u001eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\b?\u0010\u001eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010\u001eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bB\u00101\u001a\u0004\b,\u0010\u001eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010\u001eR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b.\u0010GR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b0\u0010J¨\u0006L"}, d2 = {"Lpz/b;", "", "", "hybrisSync", "hybrisSyncable", "hybrisHidden", "mobileComponent", "schedule", "", "state", OTUXParamsKeys.OT_UX_TITLE, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lv4/r1;", "bgColor", "name", "typeCode", "uid", "uuid", "layout", "buttonText", "header", "", "gandalfRatio", "Lfz/a;", "layoutType", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lfz/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Lfz/a;)Lpz/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getHybrisSync", "()Ljava/lang/Boolean;", "b", "getHybrisSyncable", "c", "getHybrisHidden", "d", "getMobileComponent", "e", "getSchedule", "f", "Ljava/lang/String;", "getState", "g", "getTitle", "h", "i", "Lv4/r1;", "getBgColor-QN2ZGVo", "()Lv4/r1;", "j", "getName", "k", "l", "m", "getUuid", "n", "getLayout", "o", "p", "getHeader", "q", "Ljava/lang/Float;", "()Ljava/lang/Float;", "r", "Lfz/a;", "()Lfz/a;", "s", "core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfUIComponentProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean hybrisSync;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean hybrisSyncable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean hybrisHidden;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean mobileComponent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean schedule;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String title;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String backgroundColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final r1 bgColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String typeCode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final String uid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final String uuid;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final String layout;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final String buttonText;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final String header;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final Float gandalfRatio;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final fz.a layoutType;

    public /* synthetic */ GandalfUIComponentProperties(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, r1 r1Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Float f11, fz.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, bool2, bool3, bool4, bool5, str, str2, str3, r1Var, str4, str5, str6, str7, str8, str9, str10, f11, aVar);
    }

    public static /* synthetic */ GandalfUIComponentProperties b(GandalfUIComponentProperties gandalfUIComponentProperties, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, r1 r1Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Float f11, fz.a aVar, int i11, Object obj) {
        fz.a aVar2;
        Float f12;
        Boolean bool6 = (i11 & 1) != 0 ? gandalfUIComponentProperties.hybrisSync : bool;
        Boolean bool7 = (i11 & 2) != 0 ? gandalfUIComponentProperties.hybrisSyncable : bool2;
        Boolean bool8 = (i11 & 4) != 0 ? gandalfUIComponentProperties.hybrisHidden : bool3;
        Boolean bool9 = (i11 & 8) != 0 ? gandalfUIComponentProperties.mobileComponent : bool4;
        Boolean bool10 = (i11 & 16) != 0 ? gandalfUIComponentProperties.schedule : bool5;
        String str11 = (i11 & 32) != 0 ? gandalfUIComponentProperties.state : str;
        String str12 = (i11 & 64) != 0 ? gandalfUIComponentProperties.title : str2;
        String str13 = (i11 & 128) != 0 ? gandalfUIComponentProperties.backgroundColor : str3;
        r1 r1Var2 = (i11 & 256) != 0 ? gandalfUIComponentProperties.bgColor : r1Var;
        String str14 = (i11 & 512) != 0 ? gandalfUIComponentProperties.name : str4;
        String str15 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? gandalfUIComponentProperties.typeCode : str5;
        String str16 = (i11 & 2048) != 0 ? gandalfUIComponentProperties.uid : str6;
        String str17 = (i11 & 4096) != 0 ? gandalfUIComponentProperties.uuid : str7;
        String str18 = (i11 & 8192) != 0 ? gandalfUIComponentProperties.layout : str8;
        Boolean bool11 = bool6;
        String str19 = (i11 & 16384) != 0 ? gandalfUIComponentProperties.buttonText : str9;
        String str20 = (i11 & 32768) != 0 ? gandalfUIComponentProperties.header : str10;
        Float f13 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? gandalfUIComponentProperties.gandalfRatio : f11;
        if ((i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0) {
            f12 = f13;
            aVar2 = gandalfUIComponentProperties.layoutType;
        } else {
            aVar2 = aVar;
            f12 = f13;
        }
        return gandalfUIComponentProperties.a(bool11, bool7, bool8, bool9, bool10, str11, str12, str13, r1Var2, str14, str15, str16, str17, str18, str19, str20, f12, aVar2);
    }

    public final GandalfUIComponentProperties a(Boolean hybrisSync, Boolean hybrisSyncable, Boolean hybrisHidden, Boolean mobileComponent, Boolean schedule, String state, String title, String backgroundColor, r1 bgColor, String name, String typeCode, String uid, String uuid, String layout, String buttonText, String header, Float gandalfRatio, fz.a layoutType) {
        s.i(layoutType, "layoutType");
        return new GandalfUIComponentProperties(hybrisSync, hybrisSyncable, hybrisHidden, mobileComponent, schedule, state, title, backgroundColor, bgColor, name, typeCode, uid, uuid, layout, buttonText, header, gandalfRatio, layoutType, null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Float getGandalfRatio() {
        return this.gandalfRatio;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfUIComponentProperties)) {
            return false;
        }
        GandalfUIComponentProperties gandalfUIComponentProperties = (GandalfUIComponentProperties) other;
        return s.e(this.hybrisSync, gandalfUIComponentProperties.hybrisSync) && s.e(this.hybrisSyncable, gandalfUIComponentProperties.hybrisSyncable) && s.e(this.hybrisHidden, gandalfUIComponentProperties.hybrisHidden) && s.e(this.mobileComponent, gandalfUIComponentProperties.mobileComponent) && s.e(this.schedule, gandalfUIComponentProperties.schedule) && s.e(this.state, gandalfUIComponentProperties.state) && s.e(this.title, gandalfUIComponentProperties.title) && s.e(this.backgroundColor, gandalfUIComponentProperties.backgroundColor) && s.e(this.bgColor, gandalfUIComponentProperties.bgColor) && s.e(this.name, gandalfUIComponentProperties.name) && s.e(this.typeCode, gandalfUIComponentProperties.typeCode) && s.e(this.uid, gandalfUIComponentProperties.uid) && s.e(this.uuid, gandalfUIComponentProperties.uuid) && s.e(this.layout, gandalfUIComponentProperties.layout) && s.e(this.buttonText, gandalfUIComponentProperties.buttonText) && s.e(this.header, gandalfUIComponentProperties.header) && s.e(this.gandalfRatio, gandalfUIComponentProperties.gandalfRatio) && this.layoutType == gandalfUIComponentProperties.layoutType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final fz.a getLayoutType() {
        return this.layoutType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTypeCode() {
        return this.typeCode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        Boolean bool = this.hybrisSync;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.hybrisSyncable;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hybrisHidden;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.mobileComponent;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.schedule;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str = this.state;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        r1 r1Var = this.bgColor;
        int iV = (iHashCode8 + (r1Var == null ? 0 : r1.v(r1Var.getValue()))) * 31;
        String str4 = this.name;
        int iHashCode9 = (iV + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.typeCode;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uid;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.uuid;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.layout;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.buttonText;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.header;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Float f11 = this.gandalfRatio;
        return ((iHashCode15 + (f11 != null ? f11.hashCode() : 0)) * 31) + this.layoutType.hashCode();
    }

    public String toString() {
        return "GandalfUIComponentProperties(hybrisSync=" + this.hybrisSync + ", hybrisSyncable=" + this.hybrisSyncable + ", hybrisHidden=" + this.hybrisHidden + ", mobileComponent=" + this.mobileComponent + ", schedule=" + this.schedule + ", state=" + this.state + ", title=" + this.title + ", backgroundColor=" + this.backgroundColor + ", bgColor=" + this.bgColor + ", name=" + this.name + ", typeCode=" + this.typeCode + ", uid=" + this.uid + ", uuid=" + this.uuid + ", layout=" + this.layout + ", buttonText=" + this.buttonText + ", header=" + this.header + ", gandalfRatio=" + this.gandalfRatio + ", layoutType=" + this.layoutType + ')';
    }

    private GandalfUIComponentProperties(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, r1 r1Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Float f11, fz.a layoutType) {
        s.i(layoutType, "layoutType");
        this.hybrisSync = bool;
        this.hybrisSyncable = bool2;
        this.hybrisHidden = bool3;
        this.mobileComponent = bool4;
        this.schedule = bool5;
        this.state = str;
        this.title = str2;
        this.backgroundColor = str3;
        this.bgColor = r1Var;
        this.name = str4;
        this.typeCode = str5;
        this.uid = str6;
        this.uuid = str7;
        this.layout = str8;
        this.buttonText = str9;
        this.header = str10;
        this.gandalfRatio = f11;
        this.layoutType = layoutType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GandalfUIComponentProperties(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, String str2, String str3, r1 r1Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Float f11, fz.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool6 = (i11 & 1) != 0 ? null : bool;
        Boolean bool7 = (i11 & 2) != 0 ? null : bool2;
        Boolean bool8 = (i11 & 4) != 0 ? null : bool3;
        Boolean bool9 = (i11 & 8) != 0 ? null : bool4;
        Boolean bool10 = (i11 & 16) != 0 ? null : bool5;
        String str11 = (i11 & 32) != 0 ? null : str;
        String str12 = (i11 & 64) != 0 ? null : str2;
        String str13 = (i11 & 128) != 0 ? null : str3;
        r1 r1Var2 = (i11 & 256) != 0 ? null : r1Var;
        String str14 = (i11 & 512) != 0 ? null : str4;
        String str15 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5;
        String str16 = (i11 & 2048) != 0 ? null : str6;
        String str17 = (i11 & 4096) != 0 ? null : str7;
        String str18 = (i11 & 8192) != 0 ? null : str8;
        String str19 = (i11 & 16384) != 0 ? null : str9;
        String str20 = (i11 & 32768) != 0 ? null : str10;
        Float f12 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : f11;
        Boolean bool11 = bool7;
        Boolean bool12 = bool8;
        Boolean bool13 = bool9;
        Boolean bool14 = bool10;
        String str21 = str11;
        String str22 = str12;
        String str23 = str13;
        r1 r1Var3 = r1Var2;
        String str24 = str14;
        String str25 = str15;
        String str26 = str16;
        String str27 = str17;
        String str28 = str18;
        this(bool6, bool11, bool12, bool13, bool14, str21, str22, str23, r1Var3, str24, str25, str26, str27, str28, str19, str20, f12, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? fz.a.DEFAULT : aVar, null);
    }
}
