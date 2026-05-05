package com.google.android.gms.common;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f extends vq.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f15110c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(aVar);
        this.f15110c = aVar;
        this.f15109b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 != 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 39);
            sb2.append("Don't know how to handle this message: ");
            sb2.append(i11);
            Log.w("GoogleApiAvailability", sb2.toString());
            return;
        }
        a aVar = this.f15110c;
        Context context = this.f15109b;
        int iG = aVar.g(context);
        if (aVar.j(iG)) {
            aVar.p(context, iG);
        }
    }
}
