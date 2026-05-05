package com.modiface.mfemakeupkit.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f21155a = a.UNINITIALIZED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21156b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21157c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21158d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21159e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21160f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f21161g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private h f21162h = new h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaMuxer f21163i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final g f21164j;

    private enum a {
        UNINITIALIZED,
        INITIALIZED,
        STARTED
    }

    f(@NonNull g gVar) {
        this.f21164j = gVar;
    }

    void a(@NonNull String str, boolean z11) throws IOException, IllegalArgumentException {
        b();
        this.f21163i = new MediaMuxer(str, 0);
        this.f21155a = a.INITIALIZED;
        this.f21158d = z11;
        this.f21162h = new h();
    }

    void b() {
        if (this.f21155a == a.STARTED) {
            h hVar = this.f21162h;
            if (hVar.f21195a > 0) {
                try {
                    if (this.f21157c && hVar.f21196b <= 0) {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[this.f21164j.f21190j]);
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        bufferInfo.offset = 0;
                        bufferInfo.presentationTimeUs = this.f21161g;
                        bufferInfo.size = this.f21164j.f21190j;
                        bufferInfo.flags = 1;
                        this.f21163i.writeSampleData(this.f21160f, byteBufferWrap, bufferInfo);
                        this.f21162h.f21196b = 1L;
                    }
                } catch (IllegalArgumentException | IllegalStateException unused) {
                    this.f21162h.f21196b = 0L;
                }
                if (!this.f21157c || this.f21162h.f21196b > 0) {
                    try {
                        this.f21163i.stop();
                    } catch (IllegalStateException unused2) {
                    }
                }
            }
        }
        MediaMuxer mediaMuxer = this.f21163i;
        if (mediaMuxer != null) {
            mediaMuxer.release();
            this.f21163i = null;
        }
        this.f21155a = a.UNINITIALIZED;
        this.f21161g = 0L;
        this.f21156b = false;
        this.f21157c = false;
        this.f21158d = false;
    }

    void a(boolean z11) {
        this.f21158d = z11;
    }

    @NonNull
    h a() {
        return this.f21162h;
    }

    boolean a(MediaFormat mediaFormat) throws IllegalStateException, IllegalArgumentException {
        if (this.f21158d && this.f21155a == a.INITIALIZED && !this.f21157c && mediaFormat != null) {
            this.f21160f = this.f21163i.addTrack(mediaFormat);
            this.f21157c = true;
        }
        return !this.f21158d || this.f21157c;
    }

    void a(d dVar, MediaCodec.BufferInfo bufferInfo) throws IllegalStateException, IllegalArgumentException {
        if (this.f21158d && this.f21155a == a.STARTED && this.f21157c && dVar != null && dVar.a() && bufferInfo != null && bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
            this.f21163i.writeSampleData(this.f21160f, dVar.f21133b, bufferInfo);
            h hVar = this.f21162h;
            hVar.f21196b++;
            hVar.f21197c = true;
        }
    }

    boolean b(MediaFormat mediaFormat) throws IllegalStateException, IllegalArgumentException {
        if (this.f21155a == a.INITIALIZED && !this.f21156b && mediaFormat != null) {
            this.f21159e = this.f21163i.addTrack(mediaFormat);
            this.f21156b = true;
        }
        return this.f21156b;
    }

    void b(d dVar, MediaCodec.BufferInfo bufferInfo) throws IllegalStateException, IllegalArgumentException {
        if (this.f21155a == a.UNINITIALIZED || !this.f21156b || dVar == null || !dVar.a() || bufferInfo == null || bufferInfo.size <= 0 || (bufferInfo.flags & 2) != 0) {
            return;
        }
        if (this.f21155a == a.INITIALIZED && this.f21156b && (!this.f21158d || this.f21157c)) {
            this.f21163i.start();
            this.f21161g = bufferInfo.presentationTimeUs;
            this.f21155a = a.STARTED;
        }
        if (this.f21155a != a.STARTED) {
            return;
        }
        this.f21163i.writeSampleData(this.f21159e, dVar.f21133b, bufferInfo);
        this.f21162h.f21195a++;
    }
}
