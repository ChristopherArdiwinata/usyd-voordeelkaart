package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.util.l;
import java.io.IOException;
import lw.g;
import pw.k;
import ve0.b0;
import ve0.d0;
import ve0.e;
import ve0.e0;
import ve0.f;
import ve0.v;
import ve0.x;

/* JADX INFO: loaded from: classes4.dex */
public class FirebasePerfOkHttpClient {
    private FirebasePerfOkHttpClient() {
    }

    static void a(d0 d0Var, g gVar, long j11, long j12) throws IOException {
        b0 request = d0Var.getRequest();
        if (request == null) {
            return;
        }
        gVar.L(request.getUrl().v().toString());
        gVar.y(request.getMethod());
        if (request.getBody() != null) {
            long jContentLength = request.getBody().contentLength();
            if (jContentLength != -1) {
                gVar.C(jContentLength);
            }
        }
        e0 body = d0Var.getBody();
        if (body != null) {
            long contentLength = body.getContentLength();
            if (contentLength != -1) {
                gVar.H(contentLength);
            }
            x f80721c = body.getF80721c();
            if (f80721c != null) {
                gVar.E(f80721c.getMediaType());
            }
        }
        gVar.z(d0Var.getCode());
        gVar.D(j11);
        gVar.J(j12);
        gVar.e();
    }

    @Keep
    public static void enqueue(e eVar, f fVar) {
        l lVar = new l();
        eVar.I(new d(fVar, k.k(), lVar, lVar.i()));
    }

    @Keep
    public static d0 execute(e eVar) throws IOException {
        g gVarF = g.f(k.k());
        l lVar = new l();
        long jI = lVar.i();
        try {
            d0 d0VarH = eVar.h();
            a(d0VarH, gVarF, jI, lVar.f());
            return d0VarH;
        } catch (IOException e11) {
            b0 originalRequest = eVar.getOriginalRequest();
            if (originalRequest != null) {
                v url = originalRequest.getUrl();
                if (url != null) {
                    gVarF.L(url.v().toString());
                }
                if (originalRequest.getMethod() != null) {
                    gVarF.y(originalRequest.getMethod());
                }
            }
            gVarF.D(jI);
            gVarF.J(lVar.f());
            nw.d.d(gVarF);
            throw e11;
        }
    }
}
