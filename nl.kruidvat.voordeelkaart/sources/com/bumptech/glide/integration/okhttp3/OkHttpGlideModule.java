package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import com.bumptech.glide.c;
import com.bumptech.glide.integration.okhttp3.b;
import java.io.InputStream;
import pn.h;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class OkHttpGlideModule implements yn.b {
    @Override // yn.b
    public void b(Context context, com.bumptech.glide.b bVar, Registry registry) {
        registry.r(h.class, InputStream.class, new b.a());
    }

    @Override // yn.b
    public void a(@NonNull Context context, @NonNull c cVar) {
    }
}
