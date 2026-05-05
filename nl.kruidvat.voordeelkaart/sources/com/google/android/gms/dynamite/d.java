package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d implements DynamiteModule.a.InterfaceC0247a {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0247a
    public final int a(Context context, String str, boolean z11) throws DynamiteModule.LoadingException {
        return DynamiteModule.f(context, str, z11);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0247a
    public final int b(Context context, String str) {
        return DynamiteModule.a(context, str);
    }
}
