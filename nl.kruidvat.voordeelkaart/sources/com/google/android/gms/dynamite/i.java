package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i implements DynamiteModule.a {
    i() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0247a interfaceC0247a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0247a.b(context, str);
        bVar.f15192a = iB;
        int i11 = 1;
        int i12 = 0;
        if (iB != 0) {
            iA = interfaceC0247a.a(context, str, false);
            bVar.f15193b = iA;
        } else {
            iA = interfaceC0247a.a(context, str, true);
            bVar.f15193b = iA;
        }
        int i13 = bVar.f15192a;
        if (i13 == 0) {
            if (iA == 0) {
                i11 = 0;
            }
            bVar.f15194c = i11;
            return bVar;
        }
        i12 = i13;
        if (i12 >= iA) {
            i11 = -1;
        }
        bVar.f15194c = i11;
        return bVar;
    }
}
