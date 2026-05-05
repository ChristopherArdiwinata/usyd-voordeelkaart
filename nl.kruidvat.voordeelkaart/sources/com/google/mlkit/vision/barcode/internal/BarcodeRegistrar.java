package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import br.i1;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import mu.c;
import mu.g;
import mu.q;
import rx.d;
import rx.i;
import wx.f;
import wx.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return i1.i(c.c(h.class).b(q.k(i.class)).f(new g() { // from class: wx.c
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new h((rx.i) dVar.a(rx.i.class));
            }
        }).d(), c.c(f.class).b(q.k(h.class)).b(q.k(d.class)).b(q.k(i.class)).f(new g() { // from class: wx.d
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new f((h) dVar.a(h.class), (rx.d) dVar.a(rx.d.class), (rx.i) dVar.a(rx.i.class));
            }
        }).d());
    }
}
