package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f16392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f16394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f16395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f16396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ p5 f16397f;

    m5(p5 p5Var, int i11, String str, Object obj, Object obj2, Object obj3) {
        this.f16392a = i11;
        this.f16393b = str;
        this.f16394c = obj;
        this.f16395d = obj2;
        this.f16396e = obj3;
        Objects.requireNonNull(p5Var);
        this.f16397f = p5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p5 p5Var = this.f16397f;
        d6 d6VarX = p5Var.f16952a.x();
        if (!d6VarX.k()) {
            Log.println(6, p5Var.z(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (p5Var.D() == 0) {
            w6 w6Var = p5Var.f16952a;
            if (w6Var.w().B()) {
                w6Var.c();
                p5Var.E('C');
            } else {
                w6Var.c();
                p5Var.E('c');
            }
        }
        if (p5Var.F() < 0) {
            p5Var.f16952a.w().A();
            p5Var.G(133005L);
        }
        int i11 = this.f16392a;
        char cD = p5Var.D();
        long jF = p5Var.F();
        String str = this.f16393b;
        Object obj = this.f16394c;
        Object obj2 = this.f16395d;
        Object obj3 = this.f16396e;
        char cCharAt = "01VDIWEA?".charAt(i11);
        String strA = p5.A(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(cD).length() + String.valueOf(jF).length() + 1 + strA.length());
        sb2.append("2");
        sb2.append(cCharAt);
        sb2.append(cD);
        sb2.append(jF);
        sb2.append(":");
        sb2.append(strA);
        String string = sb2.toString();
        if (string.length() > 1024) {
            string = str.substring(0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        b6 b6Var = d6VarX.f16063e;
        if (b6Var != null) {
            b6Var.a(string, 1L);
        }
    }
}
