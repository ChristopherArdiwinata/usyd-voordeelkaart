package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.h0;
import com.google.firebase.messaging.n;
import gq.a;
import gq.b;
import java.util.concurrent.ExecutionException;
import sr.m;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseInstanceIdReceiver extends b {
    private static Intent f(@NonNull Context context, @NonNull String str, @NonNull Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // gq.b
    protected int b(@NonNull Context context, @NonNull a aVar) {
        try {
            return ((Integer) m.a(new n(context).g(aVar.f()))).intValue();
        } catch (InterruptedException | ExecutionException e11) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e11);
            return 500;
        }
    }

    @Override // gq.b
    protected void c(@NonNull Context context, @NonNull Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (h0.D(intentF)) {
            h0.v(intentF);
        }
    }
}
