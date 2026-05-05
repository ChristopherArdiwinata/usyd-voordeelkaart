package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import qp.h;
import qp.m;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class CctBackendFactory implements qp.d {
    @Override // qp.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
