package h;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import f.x;
import gk0.y;
import gk0.z;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import ve0.b0;
import ve0.d0;
import ve0.w;
import ve0.z;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i.d f33086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.b f33087d = new c.b();

    public class a implements gk0.f<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ OTCallback f33089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ OTPublishersHeadlessSDK f33090c;

        public a(String str, OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.f33088a = str;
            this.f33089b = oTCallback;
            this.f33090c = oTPublishersHeadlessSDK;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(y yVar, String str, OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            OTLogger.a(4, "NetworkRequestHandler", "parsing appdata in BG thread");
            e.this.d(yVar, str, oTCallback, handler, oTPublishersHeadlessSDK, true);
        }

        @Override // gk0.f
        public void a(@NonNull gk0.d<String> dVar, @NonNull Throwable th2) {
            OTLogger.a(6, "NetworkRequestHandler", " network call response error out = " + th2.getMessage());
            e eVar = e.this;
            OTCallback oTCallback = this.f33089b;
            eVar.getClass();
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, eVar.f33084a.getResources().getString(ry.f.f66681a), ""));
            }
        }

        @Override // gk0.f
        public void b(@NonNull gk0.d<String> dVar, @NonNull final y<String> yVar) {
            OTResponse oTResponse;
            final String strA = yVar.a();
            OTLogger.a(4, "NetworkRequestHandler", " OTT response? = " + strA);
            if (yVar.i() != null) {
                long receivedResponseAtMillis = yVar.i().getReceivedResponseAtMillis() - yVar.i().getSentRequestAtMillis();
                OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for OT SDK setup data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(receivedResponseAtMillis)), Long.valueOf(receivedResponseAtMillis % 1000)));
            }
            String str = this.f33088a;
            String string = e.this.f33084a.getResources().getString(ry.f.f66700t);
            if (c.b.n(strA)) {
                oTResponse = new OTResponse(OTResponseType.OT_ERROR, 2, string.replace("SDK_VERSION", str), "");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(strA);
                    if (jSONObject.has("culture") && jSONObject.has("domain") && jSONObject.has("profile")) {
                        oTResponse = null;
                    } else {
                        OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted");
                        oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                    }
                } catch (JSONException e11) {
                    OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted" + e11.toString());
                    oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                }
            }
            if (oTResponse != null) {
                OTCallback oTCallback = this.f33089b;
                if (oTCallback != null) {
                    oTCallback.onFailure(oTResponse);
                    return;
                }
                return;
            }
            final Handler handler = new Handler(Looper.getMainLooper());
            final OTCallback oTCallback2 = this.f33089b;
            final OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f33090c;
            new Thread(new Runnable() { // from class: h.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33078a.d(yVar, strA, oTCallback2, handler, oTPublishersHeadlessSDK);
                }
            }).start();
        }
    }

    public e(@NonNull Context context) {
        this.f33084a = context;
        this.f33086c = new i.d(context, "OTT_DEFAULT_USER");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 b(String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, w.a aVar) {
        b0.a aVarD;
        String str5;
        b0 b0VarF = aVar.getRequest();
        b0.a aVarD2 = b0VarF.h().d("location", str).d("application", str2).d("lang", str3).d("sdkVersion", str4);
        String string = this.f33086c.a().contains("OT_SDK_API_FETCH_TIMESTAMP") ? this.f33086c.a().getString("OT_SDK_API_FETCH_TIMESTAMP", null) : null;
        OTLogger.a(3, "NetworkRequestHandler", "Last launch timestamp : " + string);
        if (!c.b.n(string)) {
            aVarD2 = aVarD2.d("x-onetrust-lastlaunch", string);
            OTLogger.a(3, "NetworkRequestHandler", "Added Last launch timestamp to header");
        }
        if (!c.b.n(oTSdkParams.getOTRegionCode())) {
            aVarD2 = aVarD2.d("OT-Region-Code", oTSdkParams.getOTRegionCode());
        }
        if (!c.b.n(oTSdkParams.getOTCountryCode())) {
            aVarD2 = aVarD2.d("OT-Country-Code", oTSdkParams.getOTCountryCode());
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
        if (otProfileSyncParams == null || c.b.n(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            OTLogger.a(4, "NetworkRequestHandler", "OT Profile Sync params not set, sending syncProfile false.");
            aVarD = aVarD2.d("fetchType", "APP_DATA_ONLY");
        } else {
            aVarD = aVarD2.d("fetchType", "APP_DATA_AND_SYNC_PROFILE");
            if (!c.b.n(otProfileSyncParams.getIdentifier())) {
                aVarD = aVarD.d("identifier", otProfileSyncParams.getIdentifier());
            }
            if (!c.b.n(otProfileSyncParams.getSyncProfileAuth())) {
                aVarD = aVarD.d("syncProfileAuth", otProfileSyncParams.getSyncProfileAuth());
            }
            if (!c.b.n(otProfileSyncParams.getTenantId())) {
                aVarD = aVarD.d("tenantId", otProfileSyncParams.getTenantId());
            }
            if (!c.b.n(otProfileSyncParams.getSyncGroupId())) {
                aVarD = aVarD.d("syncGroupId", otProfileSyncParams.getSyncGroupId());
            }
            String string2 = this.f33086c.a().getString("OT_ProfileSyncETag", null);
            if (c.b.n(string2)) {
                str5 = "Empty ETag.";
            } else {
                aVarD = aVarD.d("profileSyncETag", string2);
                str5 = "ETag set to Header = " + string2;
            }
            OTLogger.a(3, "NetworkRequestHandler", str5);
        }
        aVarD.f(b0VarF.getMethod(), b0VarF.getBody());
        return aVar.a(aVarD.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x098d A[Catch: JSONException -> 0x09a2, TRY_LEAVE, TryCatch #0 {JSONException -> 0x09a2, blocks: (B:229:0x0983, B:231:0x098d), top: B:260:0x0983 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0a2c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(gk0.y<java.lang.String> r21, java.lang.String r22, final com.onetrust.otpublishers.headless.Public.OTCallback r23, android.os.Handler r24, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 2691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h.e.d(gk0.y, java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, android.os.Handler, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0227 A[Catch: JSONException -> 0x00fd, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00fd, blocks: (B:25:0x00be, B:28:0x00d7, B:31:0x00df, B:34:0x00f3, B:36:0x00f8, B:42:0x0105, B:44:0x0117, B:46:0x0138, B:45:0x0132, B:47:0x015a, B:49:0x0192, B:53:0x01a2, B:55:0x01cf, B:60:0x01e3, B:64:0x01ee, B:72:0x0221, B:74:0x0227, B:77:0x0233, B:83:0x0261, B:90:0x0291, B:89:0x028c, B:88:0x0274, B:91:0x029a, B:95:0x02ad, B:99:0x02bd, B:103:0x02d9, B:96:0x02b1, B:98:0x02b9, B:71:0x021c, B:70:0x0204, B:85:0x026d, B:67:0x01fd), top: B:112:0x00be, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b1 A[Catch: JSONException -> 0x00fd, TryCatch #2 {JSONException -> 0x00fd, blocks: (B:25:0x00be, B:28:0x00d7, B:31:0x00df, B:34:0x00f3, B:36:0x00f8, B:42:0x0105, B:44:0x0117, B:46:0x0138, B:45:0x0132, B:47:0x015a, B:49:0x0192, B:53:0x01a2, B:55:0x01cf, B:60:0x01e3, B:64:0x01ee, B:72:0x0221, B:74:0x0227, B:77:0x0233, B:83:0x0261, B:90:0x0291, B:89:0x028c, B:88:0x0274, B:91:0x029a, B:95:0x02ad, B:99:0x02bd, B:103:0x02d9, B:96:0x02b1, B:98:0x02b9, B:71:0x021c, B:70:0x0204, B:85:0x026d, B:67:0x01fd), top: B:112:0x00be, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(@androidx.annotation.NonNull java.lang.String r23, @androidx.annotation.NonNull java.lang.String r24, @androidx.annotation.NonNull java.lang.String r25, int r26) {
        /*
            Method dump skipped, instruction units count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h.e.e(java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    public final void f(@NonNull final String str, @NonNull final String str2, @NonNull final String str3, final OTSdkParams oTSdkParams, z.a aVar, final String str4) {
        aVar.a(new w() { // from class: h.c
            @Override // ve0.w
            public final d0 intercept(w.a aVar2) {
                return this.f33072a.b(str, str2, str3, str4, oTSdkParams, aVar2);
            }
        });
    }

    public void g(@NonNull String str, @NonNull String str2, @NonNull String str3, OTCallback oTCallback, String str4, String str5, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        i.f fVar;
        String string;
        String str6;
        e eVar;
        String str7;
        String str8;
        OTSdkParams oTSdkParams;
        String str9;
        String str10;
        Context context = this.f33084a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string2 = sharedPreferences.getString("OTT_REGION_CODE", null);
        String string3 = sharedPreferences.getString("OTT_COUNTRY_CODE", null);
        String string4 = sharedPreferences.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String string5 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string6 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string7 = sharedPreferences.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string8 = sharedPreferences.getString("OTT_PROFILE_TENANT_ID", null);
        String string9 = sharedPreferences.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        if (string5 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string5);
        }
        if (string6 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setIdentifier(string6);
        }
        if (string7 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string7);
        }
        if (string8 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setTenantId(string8);
        }
        if (string9 != null) {
            oTProfileSyncParamsBuilderNewInstance = oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string9);
        }
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuilderNewInstance.build());
        if (string4 != null) {
            profileSyncParams = profileSyncParams.shouldCreateProfile(string4);
        }
        String string10 = sharedPreferences.getString("OTT_SDK_API_VERSION", null);
        if (string10 != null) {
            profileSyncParams = profileSyncParams.setAPIVersion(string10);
        }
        if (string2 != null) {
            profileSyncParams = profileSyncParams.setOTRegionCode(string2);
        }
        if (string3 != null) {
            profileSyncParams = profileSyncParams.setOTCountryCode(string3);
        }
        OTSdkParams oTSdkParamsBuild = profileSyncParams.build();
        if (c.b.n(str5)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("https://mobile-data.");
            String str11 = str4 != null ? str4 : "";
            str10 = "onetrust.io";
            if (!c.b.n(str11)) {
                String strTrim = str11.trim();
                if (!c.b.n(strTrim)) {
                    str10 = "qa".equals(strTrim) ? "1trust.app" : "onetrust.io";
                    if ("dev".equals(strTrim)) {
                        str10 = "onetrust.dev";
                    }
                }
            }
            sb2.append(str10);
            sb2.append("/bannersdk/v2/applicationdata");
            string = sb2.toString();
        } else {
            string = str5;
        }
        this.f33085b = string;
        z.a aVar = new z.a();
        String oTSdkAPIVersion = oTSdkParamsBuild.getOTSdkAPIVersion();
        if (c.b.n(oTSdkAPIVersion) || "202306.2.0".equals(oTSdkAPIVersion)) {
            OTLogger.a(4, "NetworkRequestHandler", "SDK api version not overridden, using SDK version = 202306.2.0");
            str6 = "202306.2.0";
            eVar = this;
            str7 = str2;
            str8 = str3;
            oTSdkParams = oTSdkParamsBuild;
            str9 = str;
        } else {
            OTLogger.a(5, "OneTrust", "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            str6 = oTSdkAPIVersion;
            eVar = this;
            str8 = str3;
            oTSdkParams = oTSdkParamsBuild;
            str9 = str;
            str7 = str2;
        }
        eVar.f(str9, str7, str8, oTSdkParams, aVar, str6);
        String str12 = str6;
        h.a aVar2 = (h.a) new z.b().b("https://mobile-data.onetrust.io/").a(ik0.k.f()).f(aVar.c()).d().b(h.a.class);
        OTLogger.a(4, "NetworkRequestHandler", "Requesting OTT data from : " + this.f33085b);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Requesting OTT data parameters : ");
        sb3.append(str);
        sb3.append(", ");
        sb3.append(str2);
        sb3.append(", ");
        sb3.append(str3);
        sb3.append(",");
        sb3.append(oTSdkParams.getOTCountryCode());
        sb3.append(",");
        sb3.append(oTSdkParams.getOTRegionCode());
        sb3.append(", ");
        sb3.append(str12);
        sb3.append(", Profile : ");
        sb3.append(oTSdkParams.getOtProfileSyncParams() != null ? oTSdkParams.getOtProfileSyncParams().toString() : null);
        OTLogger.a(3, "NetworkRequestHandler", sb3.toString());
        gk0.d<String> dVarB = aVar2.b(this.f33085b);
        OTLogger.a(4, "NetworkRequestHandler", " OTT data Download : Download OTT data started");
        dVarB.r0(new a(str12, oTCallback, oTPublishersHeadlessSDK));
    }
}
