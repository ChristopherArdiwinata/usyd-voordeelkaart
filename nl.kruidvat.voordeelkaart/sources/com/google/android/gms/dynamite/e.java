package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e implements DynamiteModule.a {
    e() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0247a interfaceC0247a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0247a.a(context, str, true);
        bVar.f15193b = iA;
        if (iA != 0) {
            bVar.f15194c = 1;
            return bVar;
        }
        int iB = interfaceC0247a.b(context, str);
        bVar.f15192a = iB;
        if (iB != 0) {
            bVar.f15194c = -1;
        }
        return bVar;
    }
}
