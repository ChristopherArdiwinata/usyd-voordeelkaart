package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import mu.c;
import mu.d;
import mu.g;
import mu.q;
import rw.h;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ a a(d dVar) {
        return new a((Context) dVar.a(Context.class), dVar.d(cu.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        return Arrays.asList(c.c(a.class).h(LIBRARY_NAME).b(q.k(Context.class)).b(q.i(cu.a.class)).f(new g() { // from class: au.a
            @Override // mu.g
            public final Object a(d dVar) {
                return AbtRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "21.1.1"));
    }
}
