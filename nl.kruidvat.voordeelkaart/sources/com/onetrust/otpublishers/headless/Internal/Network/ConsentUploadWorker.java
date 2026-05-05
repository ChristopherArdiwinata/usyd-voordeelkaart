package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import c.b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import gk0.y;
import gk0.z;
import h.a;
import i.d;
import ik0.k;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import ve0.z;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentUploadWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f21217e;

    public ConsentUploadWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f21217e = context;
        OTLogger.g("CPWorker", "Consent logging");
    }

    public static void v(@NonNull String str, @NonNull d dVar) {
        dVar.a().edit().remove(str).apply();
        OTLogger.a(3, "CPWorker", "payloadKeyId: " + str + ",data present in pref:" + dVar.a().contains(str));
    }

    @Override // androidx.work.Worker
    @NonNull
    public c.a r() {
        y<String> yVarH;
        OTLogger.a(4, "CPWorker", "do work");
        String strD = f().d("ott_consent_log_base_url");
        String strD2 = f().d("ott_consent_log_end_point");
        String strD3 = f().d("ott_payload_id");
        d dVar = new d(this.f21217e, "OTT_DEFAULT_USER");
        String string = dVar.a().getString(strD3, "");
        OTLogger.a(3, "CPWorker", ",data present in pref with payloadKeyId :" + strD3 + " data: " + string);
        if (b.n(strD) || b.n(strD2)) {
            return c.a.a();
        }
        new d(this.f21217e, "OTT_DEFAULT_USER");
        gk0.d<String> dVarA = ((a) new z.b().b(strD).a(k.f()).f(new z.a().c()).d().b(a.class)).a(strD2, string);
        String str = null;
        try {
            yVarH = dVarA.h();
        } catch (IOException e11) {
            e = e11;
            yVarH = null;
        }
        try {
            OTLogger.a(4, "NetworkRequestHandler", "response = " + yVarH.a());
            OTLogger.a(4, "NetworkRequestHandler", "response code = " + yVarH.b());
        } catch (IOException e12) {
            e = e12;
            OTLogger.a(4, "NetworkRequestHandler", " network call response error out = " + e.getMessage());
        }
        OTLogger.a(4, "CPWorker", "consentLoggingStatus = " + yVarH);
        if (yVarH == null) {
            OTLogger.a(4, "CPWorker", " empty response");
            return c.a.b();
        }
        int iB = yVarH.b();
        if (iB >= 200 && iB < 300) {
            v(strD3, dVar);
            String strA = yVarH.a();
            if (!b.n(strA)) {
                try {
                    str = (String) new JSONObject(strA).get("receipt");
                } catch (JSONException e13) {
                    OTLogger.a(6, "CPWorker", "consent receipt json error. error msg = " + e13.getMessage());
                }
            }
            OTLogger.a(4, "CPWorker", "consentReceiptValue = " + str);
            if (!b.n(str)) {
                dVar.a().edit().putString("OTT_PROFILE_CONSENT_RECEIPT", str).apply();
            }
            return c.a.c();
        }
        if (iB >= 500 && iB < 600) {
            OTLogger.a(4, "CPWorker", " consent log? = " + yVarH.a());
            return c.a.b();
        }
        if (iB < 400 || iB >= 500) {
            OTLogger.a(4, "CPWorker", " consent log call returned unknown error " + yVarH.a());
            return c.a.b();
        }
        OTLogger.a(4, "CPWorker", " consent log? = " + yVarH.a());
        v(strD3, dVar);
        return c.a.a();
    }
}
