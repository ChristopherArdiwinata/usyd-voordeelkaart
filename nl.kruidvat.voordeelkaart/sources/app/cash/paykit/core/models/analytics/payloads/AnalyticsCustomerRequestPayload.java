package app.cash.paykit.core.models.analytics.payloads;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m20.a;
import p10.e;
import p10.g;

/* JADX INFO: compiled from: AnalyticsCustomerRequestPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@g(generateAdapter = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0001>B¡\u0003\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b(\u0010)Jª\u0003\u0010*\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b4\u00105R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010-R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b:\u0010-R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u0010-R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u0010-R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b@\u0010-R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\b6\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\b?\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bA\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bC\u0010FR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010E\u001a\u0004\bD\u0010FR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u00107\u001a\u0004\bB\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u00107\u001a\u0004\bJ\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bK\u0010-R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u00107\u001a\u0004\bM\u0010-R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u00107\u001a\u0004\b9\u0010-R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u00107\u001a\u0004\b=\u0010-R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010FR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bG\u0010TR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bU\u0010S\u001a\u0004\bV\u0010TR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u00107\u001a\u0004\bU\u0010-R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u00107\u001a\u0004\bW\u0010-R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bX\u00107\u001a\u0004\bY\u0010-R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bK\u0010E\u001a\u0004\bX\u0010FR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u00107\u001a\u0004\bZ\u0010-R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u00107\u001a\u0004\bI\u0010-R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bZ\u0010E\u001a\u0004\bH\u0010FR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u00107\u001a\u0004\bR\u0010-R\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u00107\u001a\u0004\b[\u0010-R\u0019\u0010!\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\\\u0010E\u001a\u0004\b]\u0010FR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b]\u00107\u001a\u0004\b\\\u0010-R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bV\u00107\u001a\u0004\b;\u0010-R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u00107\u001a\u0004\bL\u0010-R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u00107\u001a\u0004\bN\u0010-R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b`\u00107\u001a\u0004\bO\u0010-R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\ba\u00107\u001a\u0004\bP\u0010-¨\u0006c"}, d2 = {"Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "Lmb/a;", "", "sdkVersion", "clientUserAgent", "requestPlatform", "clientId", "environment", "action", "createActions", "createChannel", "Lob/a;", "createRedirectUrl", "createReferenceId", "createMetadata", "status", "requestChannel", "requestId", "actions", "authMobileUrl", "redirectUrl", "", "createdAt", "updatedAt", "originId", "originType", "requestGrants", "referenceId", "requesterName", "customerId", "customerCashTag", "metadata", "updateActions", "updateReferenceId", "updateMetadata", "approvedGrants", "errorCategory", "errorCode", "errorDetail", "errorField", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Lob/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Lob/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Lob/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/paykit/core/models/analytics/payloads/AnalyticsCustomerRequestPayload;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "f", "Ljava/lang/String;", "d", "g", "b", "h", "c", "i", "a", "j", "r", "k", "l", "m", "n", "Lob/a;", "()Lob/a;", "o", "p", "q", "F", "B", "s", a.f49006c, "t", "u", "v", "z", "w", "Ljava/lang/Long;", "()Ljava/lang/Long;", "x", "J", "y", "A", "C", "E", "G", i.f21753n, "I", "K", i.f21760u, "M", "N", "O", "core_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class AnalyticsCustomerRequestPayload extends mb.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final String requestGrants;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final ob.a referenceId;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final String requesterName;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private final String customerId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private final ob.a customerCashTag;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private final String metadata;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    private final String updateActions;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    private final ob.a updateReferenceId;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    private final String updateMetadata;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    private final String approvedGrants;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    private final String errorCategory;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    private final String errorCode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    private final String errorDetail;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    private final String errorField;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String sdkVersion;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientUserAgent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String requestPlatform;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String clientId;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String environment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String action;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final String createActions;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final String createChannel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final ob.a createRedirectUrl;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final ob.a createReferenceId;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final String createMetadata;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final String status;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final String requestChannel;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final String requestId;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final String actions;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final String authMobileUrl;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final ob.a redirectUrl;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long createdAt;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long updatedAt;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final String originId;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final String originType;

    public /* synthetic */ AnalyticsCustomerRequestPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ob.a aVar, ob.a aVar2, String str9, String str10, String str11, String str12, String str13, String str14, ob.a aVar3, Long l11, Long l12, String str15, String str16, String str17, ob.a aVar4, String str18, String str19, ob.a aVar5, String str20, String str21, ob.a aVar6, String str22, String str23, String str24, String str25, String str26, String str27, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? null : str8, (i11 & 256) != 0 ? null : aVar, (i11 & 512) != 0 ? null : aVar2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str9, (i11 & 2048) != 0 ? null : str10, (i11 & 4096) != 0 ? null : str11, (i11 & 8192) != 0 ? null : str12, (i11 & 16384) != 0 ? null : str13, (32768 & i11) != 0 ? null : str14, (65536 & i11) != 0 ? null : aVar3, (131072 & i11) != 0 ? null : l11, (262144 & i11) != 0 ? null : l12, (524288 & i11) != 0 ? null : str15, (1048576 & i11) != 0 ? null : str16, (2097152 & i11) != 0 ? null : str17, (4194304 & i11) != 0 ? null : aVar4, (8388608 & i11) != 0 ? null : str18, (16777216 & i11) != 0 ? null : str19, (33554432 & i11) != 0 ? null : aVar5, (67108864 & i11) != 0 ? null : str20, (134217728 & i11) != 0 ? null : str21, (268435456 & i11) != 0 ? null : aVar6, (536870912 & i11) != 0 ? null : str22, (1073741824 & i11) != 0 ? null : str23, (i11 & Integer.MIN_VALUE) != 0 ? null : str24, (i12 & 1) != 0 ? null : str25, (i12 & 2) != 0 ? null : str26, (i12 & 4) != 0 ? null : str27);
    }

    public static /* synthetic */ AnalyticsCustomerRequestPayload e(AnalyticsCustomerRequestPayload analyticsCustomerRequestPayload, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ob.a aVar, ob.a aVar2, String str9, String str10, String str11, String str12, String str13, String str14, ob.a aVar3, Long l11, Long l12, String str15, String str16, String str17, ob.a aVar4, String str18, String str19, ob.a aVar5, String str20, String str21, ob.a aVar6, String str22, String str23, String str24, String str25, String str26, String str27, int i11, int i12, Object obj) {
        String str28;
        String str29;
        Long l13;
        String str30;
        String str31;
        String str32;
        ob.a aVar7;
        String str33;
        String str34;
        ob.a aVar8;
        String str35;
        String str36;
        ob.a aVar9;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        ob.a aVar10;
        ob.a aVar11;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        ob.a aVar12;
        Long l14;
        String str52;
        String str53;
        String str54 = (i11 & 1) != 0 ? analyticsCustomerRequestPayload.sdkVersion : str;
        String str55 = (i11 & 2) != 0 ? analyticsCustomerRequestPayload.clientUserAgent : str2;
        String str56 = (i11 & 4) != 0 ? analyticsCustomerRequestPayload.requestPlatform : str3;
        String str57 = (i11 & 8) != 0 ? analyticsCustomerRequestPayload.clientId : str4;
        String str58 = (i11 & 16) != 0 ? analyticsCustomerRequestPayload.environment : str5;
        String str59 = (i11 & 32) != 0 ? analyticsCustomerRequestPayload.action : str6;
        String str60 = (i11 & 64) != 0 ? analyticsCustomerRequestPayload.createActions : str7;
        String str61 = (i11 & 128) != 0 ? analyticsCustomerRequestPayload.createChannel : str8;
        ob.a aVar13 = (i11 & 256) != 0 ? analyticsCustomerRequestPayload.createRedirectUrl : aVar;
        ob.a aVar14 = (i11 & 512) != 0 ? analyticsCustomerRequestPayload.createReferenceId : aVar2;
        String str62 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? analyticsCustomerRequestPayload.createMetadata : str9;
        String str63 = (i11 & 2048) != 0 ? analyticsCustomerRequestPayload.status : str10;
        String str64 = (i11 & 4096) != 0 ? analyticsCustomerRequestPayload.requestChannel : str11;
        String str65 = (i11 & 8192) != 0 ? analyticsCustomerRequestPayload.requestId : str12;
        String str66 = str54;
        String str67 = (i11 & 16384) != 0 ? analyticsCustomerRequestPayload.actions : str13;
        String str68 = (i11 & 32768) != 0 ? analyticsCustomerRequestPayload.authMobileUrl : str14;
        ob.a aVar15 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? analyticsCustomerRequestPayload.redirectUrl : aVar3;
        Long l15 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? analyticsCustomerRequestPayload.createdAt : l11;
        Long l16 = (i11 & 262144) != 0 ? analyticsCustomerRequestPayload.updatedAt : l12;
        String str69 = (i11 & 524288) != 0 ? analyticsCustomerRequestPayload.originId : str15;
        String str70 = (i11 & 1048576) != 0 ? analyticsCustomerRequestPayload.originType : str16;
        String str71 = (i11 & 2097152) != 0 ? analyticsCustomerRequestPayload.requestGrants : str17;
        ob.a aVar16 = (i11 & 4194304) != 0 ? analyticsCustomerRequestPayload.referenceId : aVar4;
        String str72 = (i11 & 8388608) != 0 ? analyticsCustomerRequestPayload.requesterName : str18;
        String str73 = (i11 & 16777216) != 0 ? analyticsCustomerRequestPayload.customerId : str19;
        ob.a aVar17 = (i11 & 33554432) != 0 ? analyticsCustomerRequestPayload.customerCashTag : aVar5;
        String str74 = (i11 & 67108864) != 0 ? analyticsCustomerRequestPayload.metadata : str20;
        String str75 = (i11 & 134217728) != 0 ? analyticsCustomerRequestPayload.updateActions : str21;
        ob.a aVar18 = (i11 & 268435456) != 0 ? analyticsCustomerRequestPayload.updateReferenceId : aVar6;
        String str76 = (i11 & 536870912) != 0 ? analyticsCustomerRequestPayload.updateMetadata : str22;
        String str77 = (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? analyticsCustomerRequestPayload.approvedGrants : str23;
        String str78 = (i11 & Integer.MIN_VALUE) != 0 ? analyticsCustomerRequestPayload.errorCategory : str24;
        String str79 = (i12 & 1) != 0 ? analyticsCustomerRequestPayload.errorCode : str25;
        String str80 = (i12 & 2) != 0 ? analyticsCustomerRequestPayload.errorDetail : str26;
        if ((i12 & 4) != 0) {
            str29 = str80;
            str28 = analyticsCustomerRequestPayload.errorField;
            str30 = str69;
            str31 = str70;
            str32 = str71;
            aVar7 = aVar16;
            str33 = str72;
            str34 = str73;
            aVar8 = aVar17;
            str35 = str74;
            str36 = str75;
            aVar9 = aVar18;
            str37 = str76;
            str38 = str77;
            str39 = str78;
            str40 = str79;
            str41 = str67;
            str43 = str58;
            str44 = str59;
            str45 = str60;
            str46 = str61;
            aVar10 = aVar13;
            aVar11 = aVar14;
            str47 = str62;
            str48 = str63;
            str49 = str64;
            str50 = str65;
            str51 = str68;
            aVar12 = aVar15;
            l14 = l15;
            l13 = l16;
            str52 = str55;
            str53 = str56;
            str42 = str57;
        } else {
            str28 = str27;
            str29 = str80;
            l13 = l16;
            str30 = str69;
            str31 = str70;
            str32 = str71;
            aVar7 = aVar16;
            str33 = str72;
            str34 = str73;
            aVar8 = aVar17;
            str35 = str74;
            str36 = str75;
            aVar9 = aVar18;
            str37 = str76;
            str38 = str77;
            str39 = str78;
            str40 = str79;
            str41 = str67;
            str42 = str57;
            str43 = str58;
            str44 = str59;
            str45 = str60;
            str46 = str61;
            aVar10 = aVar13;
            aVar11 = aVar14;
            str47 = str62;
            str48 = str63;
            str49 = str64;
            str50 = str65;
            str51 = str68;
            aVar12 = aVar15;
            l14 = l15;
            str52 = str55;
            str53 = str56;
        }
        return analyticsCustomerRequestPayload.copy(str66, str52, str53, str42, str43, str44, str45, str46, aVar10, aVar11, str47, str48, str49, str50, str41, str51, aVar12, l14, l13, str30, str31, str32, aVar7, str33, str34, aVar8, str35, str36, aVar9, str37, str38, str39, str40, str29, str28);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ob.a getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getRequestChannel() {
        return this.requestChannel;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getRequestGrants() {
        return this.requestGrants;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getRequesterName() {
        return this.requesterName;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getUpdateActions() {
        return this.updateActions;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getUpdateMetadata() {
        return this.updateMetadata;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ob.a getUpdateReferenceId() {
        return this.updateReferenceId;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // mb.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getClientId() {
        return this.clientId;
    }

    @Override // mb.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getClientUserAgent() {
        return this.clientUserAgent;
    }

    @Override // mb.a
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getRequestPlatform() {
        return this.requestPlatform;
    }

    public final AnalyticsCustomerRequestPayload copy(@e(name = "mobile_cap_pk_customer_request_sdk_version") String sdkVersion, @e(name = "mobile_cap_pk_customer_request_client_ua") String clientUserAgent, @e(name = "mobile_cap_pk_customer_request_platform") String requestPlatform, @e(name = "mobile_cap_pk_customer_request_client_id") String clientId, @e(name = "mobile_cap_pk_customer_request_environment") String environment, @e(name = "mobile_cap_pk_customer_request_action") String action, @e(name = "mobile_cap_pk_customer_request_create_actions") String createActions, @e(name = "mobile_cap_pk_customer_request_create_channel") String createChannel, @e(name = "mobile_cap_pk_customer_request_create_redirect_url") ob.a createRedirectUrl, @e(name = "mobile_cap_pk_customer_request_create_reference_id") ob.a createReferenceId, @e(name = "mobile_cap_pk_customer_request_create_metadata") String createMetadata, @e(name = "mobile_cap_pk_customer_request_status") String status, @e(name = "mobile_cap_pk_customer_request_channel") String requestChannel, @e(name = "mobile_cap_pk_customer_request_customer_request_id") String requestId, @e(name = "mobile_cap_pk_customer_request_actions") String actions, @e(name = "mobile_cap_pk_customer_request_auth_mobile_url") String authMobileUrl, @e(name = "mobile_cap_pk_customer_request_redirect_url") ob.a redirectUrl, @e(name = "mobile_cap_pk_customer_request_created_at") Long createdAt, @e(name = "mobile_cap_pk_customer_request_updated_at") Long updatedAt, @e(name = "mobile_cap_pk_customer_request_origin_id") String originId, @e(name = "mobile_cap_pk_customer_request_origin_type") String originType, @e(name = "mobile_cap_pk_customer_request_grants") String requestGrants, @e(name = "mobile_cap_pk_customer_request_reference_id") ob.a referenceId, @e(name = "mobile_cap_pk_customer_request_requester_name") String requesterName, @e(name = "mobile_cap_pk_customer_request_customer_id") String customerId, @e(name = "mobile_cap_pk_customer_request_customer_cashtag") ob.a customerCashTag, @e(name = "mobile_cap_pk_customer_request_metadata") String metadata, @e(name = "mobile_cap_pk_customer_request_update_actions") String updateActions, @e(name = "mobile_cap_pk_customer_request_update_reference_id") ob.a updateReferenceId, @e(name = "mobile_cap_pk_customer_request_update_metadata") String updateMetadata, @e(name = "mobile_cap_pk_customer_request_approved_grants") String approvedGrants, @e(name = "mobile_cap_pk_customer_request_error_category") String errorCategory, @e(name = "mobile_cap_pk_customer_request_error_code") String errorCode, @e(name = "mobile_cap_pk_customer_request_error_detail") String errorDetail, @e(name = "mobile_cap_pk_customer_request_error_field") String errorField) {
        s.i(sdkVersion, "sdkVersion");
        s.i(clientUserAgent, "clientUserAgent");
        s.i(requestPlatform, "requestPlatform");
        s.i(clientId, "clientId");
        s.i(environment, "environment");
        return new AnalyticsCustomerRequestPayload(sdkVersion, clientUserAgent, requestPlatform, clientId, environment, action, createActions, createChannel, createRedirectUrl, createReferenceId, createMetadata, status, requestChannel, requestId, actions, authMobileUrl, redirectUrl, createdAt, updatedAt, originId, originType, requestGrants, referenceId, requesterName, customerId, customerCashTag, metadata, updateActions, updateReferenceId, updateMetadata, approvedGrants, errorCategory, errorCode, errorDetail, errorField);
    }

    @Override // mb.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsCustomerRequestPayload)) {
            return false;
        }
        AnalyticsCustomerRequestPayload analyticsCustomerRequestPayload = (AnalyticsCustomerRequestPayload) other;
        return s.e(this.sdkVersion, analyticsCustomerRequestPayload.sdkVersion) && s.e(this.clientUserAgent, analyticsCustomerRequestPayload.clientUserAgent) && s.e(this.requestPlatform, analyticsCustomerRequestPayload.requestPlatform) && s.e(this.clientId, analyticsCustomerRequestPayload.clientId) && s.e(this.environment, analyticsCustomerRequestPayload.environment) && s.e(this.action, analyticsCustomerRequestPayload.action) && s.e(this.createActions, analyticsCustomerRequestPayload.createActions) && s.e(this.createChannel, analyticsCustomerRequestPayload.createChannel) && s.e(this.createRedirectUrl, analyticsCustomerRequestPayload.createRedirectUrl) && s.e(this.createReferenceId, analyticsCustomerRequestPayload.createReferenceId) && s.e(this.createMetadata, analyticsCustomerRequestPayload.createMetadata) && s.e(this.status, analyticsCustomerRequestPayload.status) && s.e(this.requestChannel, analyticsCustomerRequestPayload.requestChannel) && s.e(this.requestId, analyticsCustomerRequestPayload.requestId) && s.e(this.actions, analyticsCustomerRequestPayload.actions) && s.e(this.authMobileUrl, analyticsCustomerRequestPayload.authMobileUrl) && s.e(this.redirectUrl, analyticsCustomerRequestPayload.redirectUrl) && s.e(this.createdAt, analyticsCustomerRequestPayload.createdAt) && s.e(this.updatedAt, analyticsCustomerRequestPayload.updatedAt) && s.e(this.originId, analyticsCustomerRequestPayload.originId) && s.e(this.originType, analyticsCustomerRequestPayload.originType) && s.e(this.requestGrants, analyticsCustomerRequestPayload.requestGrants) && s.e(this.referenceId, analyticsCustomerRequestPayload.referenceId) && s.e(this.requesterName, analyticsCustomerRequestPayload.requesterName) && s.e(this.customerId, analyticsCustomerRequestPayload.customerId) && s.e(this.customerCashTag, analyticsCustomerRequestPayload.customerCashTag) && s.e(this.metadata, analyticsCustomerRequestPayload.metadata) && s.e(this.updateActions, analyticsCustomerRequestPayload.updateActions) && s.e(this.updateReferenceId, analyticsCustomerRequestPayload.updateReferenceId) && s.e(this.updateMetadata, analyticsCustomerRequestPayload.updateMetadata) && s.e(this.approvedGrants, analyticsCustomerRequestPayload.approvedGrants) && s.e(this.errorCategory, analyticsCustomerRequestPayload.errorCategory) && s.e(this.errorCode, analyticsCustomerRequestPayload.errorCode) && s.e(this.errorDetail, analyticsCustomerRequestPayload.errorDetail) && s.e(this.errorField, analyticsCustomerRequestPayload.errorField);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getActions() {
        return this.actions;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getApprovedGrants() {
        return this.approvedGrants;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.sdkVersion.hashCode() * 31) + this.clientUserAgent.hashCode()) * 31) + this.requestPlatform.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.environment.hashCode()) * 31;
        String str = this.action;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.createActions;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.createChannel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ob.a aVar = this.createRedirectUrl;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        ob.a aVar2 = this.createReferenceId;
        int iHashCode6 = (iHashCode5 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str4 = this.createMetadata;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.requestChannel;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.requestId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.actions;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.authMobileUrl;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ob.a aVar3 = this.redirectUrl;
        int iHashCode13 = (iHashCode12 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        Long l11 = this.createdAt;
        int iHashCode14 = (iHashCode13 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.updatedAt;
        int iHashCode15 = (iHashCode14 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str10 = this.originId;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.originType;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.requestGrants;
        int iHashCode18 = (iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31;
        ob.a aVar4 = this.referenceId;
        int iHashCode19 = (iHashCode18 + (aVar4 == null ? 0 : aVar4.hashCode())) * 31;
        String str13 = this.requesterName;
        int iHashCode20 = (iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.customerId;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        ob.a aVar5 = this.customerCashTag;
        int iHashCode22 = (iHashCode21 + (aVar5 == null ? 0 : aVar5.hashCode())) * 31;
        String str15 = this.metadata;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.updateActions;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        ob.a aVar6 = this.updateReferenceId;
        int iHashCode25 = (iHashCode24 + (aVar6 == null ? 0 : aVar6.hashCode())) * 31;
        String str17 = this.updateMetadata;
        int iHashCode26 = (iHashCode25 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.approvedGrants;
        int iHashCode27 = (iHashCode26 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.errorCategory;
        int iHashCode28 = (iHashCode27 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.errorCode;
        int iHashCode29 = (iHashCode28 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.errorDetail;
        int iHashCode30 = (iHashCode29 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.errorField;
        return iHashCode30 + (str22 != null ? str22.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getAuthMobileUrl() {
        return this.authMobileUrl;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getCreateActions() {
        return this.createActions;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getCreateChannel() {
        return this.createChannel;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getCreateMetadata() {
        return this.createMetadata;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ob.a getCreateRedirectUrl() {
        return this.createRedirectUrl;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ob.a getCreateReferenceId() {
        return this.createReferenceId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ob.a getCustomerCashTag() {
        return this.customerCashTag;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    public String toString() {
        return "AnalyticsCustomerRequestPayload(sdkVersion=" + this.sdkVersion + ", clientUserAgent=" + this.clientUserAgent + ", requestPlatform=" + this.requestPlatform + ", clientId=" + this.clientId + ", environment=" + this.environment + ", action=" + this.action + ", createActions=" + this.createActions + ", createChannel=" + this.createChannel + ", createRedirectUrl=" + this.createRedirectUrl + ", createReferenceId=" + this.createReferenceId + ", createMetadata=" + this.createMetadata + ", status=" + this.status + ", requestChannel=" + this.requestChannel + ", requestId=" + this.requestId + ", actions=" + this.actions + ", authMobileUrl=" + this.authMobileUrl + ", redirectUrl=" + this.redirectUrl + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", originId=" + this.originId + ", originType=" + this.originType + ", requestGrants=" + this.requestGrants + ", referenceId=" + this.referenceId + ", requesterName=" + this.requesterName + ", customerId=" + this.customerId + ", customerCashTag=" + this.customerCashTag + ", metadata=" + this.metadata + ", updateActions=" + this.updateActions + ", updateReferenceId=" + this.updateReferenceId + ", updateMetadata=" + this.updateMetadata + ", approvedGrants=" + this.approvedGrants + ", errorCategory=" + this.errorCategory + ", errorCode=" + this.errorCode + ", errorDetail=" + this.errorDetail + ", errorField=" + this.errorField + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getErrorDetail() {
        return this.errorDetail;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getErrorField() {
        return this.errorField;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getOriginId() {
        return this.originId;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getOriginType() {
        return this.originType;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final ob.a getRedirectUrl() {
        return this.redirectUrl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsCustomerRequestPayload(@e(name = "mobile_cap_pk_customer_request_sdk_version") String sdkVersion, @e(name = "mobile_cap_pk_customer_request_client_ua") String clientUserAgent, @e(name = "mobile_cap_pk_customer_request_platform") String requestPlatform, @e(name = "mobile_cap_pk_customer_request_client_id") String clientId, @e(name = "mobile_cap_pk_customer_request_environment") String environment, @e(name = "mobile_cap_pk_customer_request_action") String str, @e(name = "mobile_cap_pk_customer_request_create_actions") String str2, @e(name = "mobile_cap_pk_customer_request_create_channel") String str3, @e(name = "mobile_cap_pk_customer_request_create_redirect_url") ob.a aVar, @e(name = "mobile_cap_pk_customer_request_create_reference_id") ob.a aVar2, @e(name = "mobile_cap_pk_customer_request_create_metadata") String str4, @e(name = "mobile_cap_pk_customer_request_status") String str5, @e(name = "mobile_cap_pk_customer_request_channel") String str6, @e(name = "mobile_cap_pk_customer_request_customer_request_id") String str7, @e(name = "mobile_cap_pk_customer_request_actions") String str8, @e(name = "mobile_cap_pk_customer_request_auth_mobile_url") String str9, @e(name = "mobile_cap_pk_customer_request_redirect_url") ob.a aVar3, @e(name = "mobile_cap_pk_customer_request_created_at") Long l11, @e(name = "mobile_cap_pk_customer_request_updated_at") Long l12, @e(name = "mobile_cap_pk_customer_request_origin_id") String str10, @e(name = "mobile_cap_pk_customer_request_origin_type") String str11, @e(name = "mobile_cap_pk_customer_request_grants") String str12, @e(name = "mobile_cap_pk_customer_request_reference_id") ob.a aVar4, @e(name = "mobile_cap_pk_customer_request_requester_name") String str13, @e(name = "mobile_cap_pk_customer_request_customer_id") String str14, @e(name = "mobile_cap_pk_customer_request_customer_cashtag") ob.a aVar5, @e(name = "mobile_cap_pk_customer_request_metadata") String str15, @e(name = "mobile_cap_pk_customer_request_update_actions") String str16, @e(name = "mobile_cap_pk_customer_request_update_reference_id") ob.a aVar6, @e(name = "mobile_cap_pk_customer_request_update_metadata") String str17, @e(name = "mobile_cap_pk_customer_request_approved_grants") String str18, @e(name = "mobile_cap_pk_customer_request_error_category") String str19, @e(name = "mobile_cap_pk_customer_request_error_code") String str20, @e(name = "mobile_cap_pk_customer_request_error_detail") String str21, @e(name = "mobile_cap_pk_customer_request_error_field") String str22) {
        super(sdkVersion, clientUserAgent, requestPlatform, clientId, environment);
        s.i(sdkVersion, "sdkVersion");
        s.i(clientUserAgent, "clientUserAgent");
        s.i(requestPlatform, "requestPlatform");
        s.i(clientId, "clientId");
        s.i(environment, "environment");
        this.sdkVersion = sdkVersion;
        this.clientUserAgent = clientUserAgent;
        this.requestPlatform = requestPlatform;
        this.clientId = clientId;
        this.environment = environment;
        this.action = str;
        this.createActions = str2;
        this.createChannel = str3;
        this.createRedirectUrl = aVar;
        this.createReferenceId = aVar2;
        this.createMetadata = str4;
        this.status = str5;
        this.requestChannel = str6;
        this.requestId = str7;
        this.actions = str8;
        this.authMobileUrl = str9;
        this.redirectUrl = aVar3;
        this.createdAt = l11;
        this.updatedAt = l12;
        this.originId = str10;
        this.originType = str11;
        this.requestGrants = str12;
        this.referenceId = aVar4;
        this.requesterName = str13;
        this.customerId = str14;
        this.customerCashTag = aVar5;
        this.metadata = str15;
        this.updateActions = str16;
        this.updateReferenceId = aVar6;
        this.updateMetadata = str17;
        this.approvedGrants = str18;
        this.errorCategory = str19;
        this.errorCode = str20;
        this.errorDetail = str21;
        this.errorField = str22;
    }
}
