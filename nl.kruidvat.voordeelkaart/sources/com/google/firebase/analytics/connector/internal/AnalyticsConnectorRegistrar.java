package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import mu.q;
import rw.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cu.a lambda$getComponents$0(mu.d dVar) {
        return cu.b.h((com.google.firebase.f) dVar.a(com.google.firebase.f.class), (Context) dVar.a(Context.class), (kv.d) dVar.a(kv.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    public List<mu.c<?>> getComponents() {
        return Arrays.asList(mu.c.c(cu.a.class).b(q.k(com.google.firebase.f.class)).b(q.k(Context.class)).b(q.k(kv.d.class)).f(a.f18956a).e().d(), h.b("fire-analytics", "23.0.0"));
    }
}
