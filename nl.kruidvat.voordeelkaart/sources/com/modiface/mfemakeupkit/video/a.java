package com.modiface.mfemakeupkit.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final g f21120f;

    a(@NonNull g gVar) {
        this.f21120f = gVar;
    }

    d h() throws IllegalStateException {
        return super.a(this.f21120f.f21193m);
    }

    d i() throws IllegalStateException {
        return super.b(this.f21120f.f21192l);
    }

    void j() throws IOException {
        super.a(this.f21120f.f21187g);
    }

    void k() throws IllegalStateException, MediaCodec.CryptoException {
        super.a(new MediaFormat[]{this.f21120f.a()}, false);
    }
}
