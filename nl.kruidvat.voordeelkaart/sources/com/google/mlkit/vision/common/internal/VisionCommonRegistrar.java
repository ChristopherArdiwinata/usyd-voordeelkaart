package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.vision.common.internal.a;
import cr.mc;
import java.util.List;
import mu.c;
import mu.d;
import mu.g;
import mu.q;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return mc.i(c.c(a.class).b(q.o(a.C0272a.class)).f(new g() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // mu.g
            public final Object a(d dVar) {
                return new a(dVar.c(a.C0272a.class));
            }
        }).d());
    }
}
