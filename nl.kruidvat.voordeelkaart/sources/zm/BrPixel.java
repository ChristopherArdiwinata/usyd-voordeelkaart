package zm;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: zm.a, reason: from toString */
/* JADX INFO: compiled from: BrPixel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b#\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010 \u001a\u0004\b'\u0010\u0018\"\u0004\b6\u0010+R\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010 \u001a\u0004\b8\u0010\u0018\"\u0004\b9\u0010+R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b5\u0010\u0018\"\u0004\b:\u0010+R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010 \u001a\u0004\b(\u0010\u0018\"\u0004\b;\u0010+R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010 \u001a\u0004\b,\u0010\u0018\"\u0004\b<\u0010+R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b/\u0010\u0018\"\u0004\b=\u0010+R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010 \u001a\u0004\b>\u0010\u0018\"\u0004\b?\u0010+R\"\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00100\u001a\u0004\b7\u00102\"\u0004\b@\u00104R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b\u001f\u0010\u0018\"\u0004\bA\u0010+¨\u0006B"}, d2 = {"Lzm/a;", "", "", "accountId", "uuid", "Lzm/i;", "visitorType", "baseUrl", "domainKey", "userId", "", "testData", "currency", "pixelUrlByRegion", "customerTier", "customerCountry", "customerGeo", "customerProfile", "viewId", "debugMode", "abTest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzm/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "n", "c", "Lzm/i;", "p", "()Lzm/i;", "d", "e", "j", "setDomainKey", "(Ljava/lang/String;)V", "f", "m", "setUserId", "g", "Z", "l", "()Z", "setTestData", "(Z)V", "h", "setCurrency", "i", "k", "setPixelUrlByRegion", "setCustomerTier", "setCustomerCountry", "setCustomerGeo", "setCustomerProfile", "o", "setViewId", "setDebugMode", "setAbTest", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BrPixel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String accountId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String uuid;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final i visitorType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String baseUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String domainKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String userId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean testData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private String currency;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private String pixelUrlByRegion;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private String customerTier;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private String customerCountry;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private String customerGeo;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private String customerProfile;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private String viewId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean debugMode;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private String abTest;

    public BrPixel(String accountId, String uuid, i visitorType, String baseUrl, String str, String str2, boolean z11, String str3, String pixelUrlByRegion, String str4, String str5, String str6, String str7, String str8, boolean z12, String str9) {
        s.i(accountId, "accountId");
        s.i(uuid, "uuid");
        s.i(visitorType, "visitorType");
        s.i(baseUrl, "baseUrl");
        s.i(pixelUrlByRegion, "pixelUrlByRegion");
        this.accountId = accountId;
        this.uuid = uuid;
        this.visitorType = visitorType;
        this.baseUrl = baseUrl;
        this.domainKey = str;
        this.userId = str2;
        this.testData = z11;
        this.currency = str3;
        this.pixelUrlByRegion = pixelUrlByRegion;
        this.customerTier = str4;
        this.customerCountry = str5;
        this.customerGeo = str6;
        this.customerProfile = str7;
        this.viewId = str8;
        this.debugMode = z12;
        this.abTest = str9;
        if (accountId.length() <= 0) {
            throw new IllegalArgumentException("Bloomreach Account Id is required");
        }
        if (uuid.length() <= 0) {
            throw new IllegalArgumentException("UUID is required");
        }
        if (baseUrl.length() <= 0) {
            throw new IllegalArgumentException("baseUrl is required");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAbTest() {
        return this.abTest;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCustomerCountry() {
        return this.customerCountry;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrPixel)) {
            return false;
        }
        BrPixel brPixel = (BrPixel) other;
        return s.e(this.accountId, brPixel.accountId) && s.e(this.uuid, brPixel.uuid) && this.visitorType == brPixel.visitorType && s.e(this.baseUrl, brPixel.baseUrl) && s.e(this.domainKey, brPixel.domainKey) && s.e(this.userId, brPixel.userId) && this.testData == brPixel.testData && s.e(this.currency, brPixel.currency) && s.e(this.pixelUrlByRegion, brPixel.pixelUrlByRegion) && s.e(this.customerTier, brPixel.customerTier) && s.e(this.customerCountry, brPixel.customerCountry) && s.e(this.customerGeo, brPixel.customerGeo) && s.e(this.customerProfile, brPixel.customerProfile) && s.e(this.viewId, brPixel.viewId) && this.debugMode == brPixel.debugMode && s.e(this.abTest, brPixel.abTest);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCustomerGeo() {
        return this.customerGeo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCustomerProfile() {
        return this.customerProfile;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getCustomerTier() {
        return this.customerTier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = ((((((this.accountId.hashCode() * 31) + this.uuid.hashCode()) * 31) + this.visitorType.hashCode()) * 31) + this.baseUrl.hashCode()) * 31;
        String str = this.domainKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z11 = this.testData;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode3 + r12) * 31;
        String str3 = this.currency;
        int iHashCode4 = (((i11 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.pixelUrlByRegion.hashCode()) * 31;
        String str4 = this.customerTier;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.customerCountry;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.customerGeo;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.customerProfile;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.viewId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        boolean z12 = this.debugMode;
        int i12 = (iHashCode9 + (z12 ? 1 : z12)) * 31;
        String str9 = this.abTest;
        return i12 + (str9 != null ? str9.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getDebugMode() {
        return this.debugMode;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getDomainKey() {
        return this.domainKey;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPixelUrlByRegion() {
        return this.pixelUrlByRegion;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getTestData() {
        return this.testData;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final i getVisitorType() {
        return this.visitorType;
    }

    public String toString() {
        return "BrPixel(accountId=" + this.accountId + ", uuid=" + this.uuid + ", visitorType=" + this.visitorType + ", baseUrl=" + this.baseUrl + ", domainKey=" + this.domainKey + ", userId=" + this.userId + ", testData=" + this.testData + ", currency=" + this.currency + ", pixelUrlByRegion=" + this.pixelUrlByRegion + ", customerTier=" + this.customerTier + ", customerCountry=" + this.customerCountry + ", customerGeo=" + this.customerGeo + ", customerProfile=" + this.customerProfile + ", viewId=" + this.viewId + ", debugMode=" + this.debugMode + ", abTest=" + this.abTest + ")";
    }

    public /* synthetic */ BrPixel(String str, String str2, i iVar, String str3, String str4, String str5, boolean z11, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z12, String str13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, iVar, str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? g.NA.getUrl() : str7, (i11 & 512) != 0 ? null : str8, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10, (i11 & 4096) != 0 ? null : str11, (i11 & 8192) != 0 ? null : str12, (i11 & 16384) != 0 ? false : z12, (i11 & 32768) != 0 ? null : str13);
    }
}
