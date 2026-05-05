package com.modiface.mfemakeupkit.video;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f21123a = a.UNINITIALIZED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaCodec f21124b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Surface f21125c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaCodec.BufferInfo f21126d = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21127e = false;

    private enum a {
        UNINITIALIZED,
        INITIALIZED,
        STARTED
    }

    c() {
    }

    void a(@NonNull String str) throws IOException {
        if (d()) {
            return;
        }
        this.f21124b = MediaCodec.createEncoderByType(str);
        this.f21123a = a.INITIALIZED;
    }

    Surface b() {
        return this.f21125c;
    }

    MediaFormat c() throws IllegalStateException {
        if (d()) {
            return this.f21124b.getOutputFormat();
        }
        return null;
    }

    boolean d() {
        return this.f21123a != a.UNINITIALIZED;
    }

    boolean e() {
        return this.f21123a == a.STARTED;
    }

    void f() {
        if (e()) {
            try {
                this.f21124b.stop();
            } catch (IllegalStateException unused) {
            }
        }
        Surface surface = this.f21125c;
        if (surface != null) {
            surface.release();
            this.f21125c = null;
        }
        if (d()) {
            this.f21124b.release();
            this.f21124b = null;
            this.f21123a = a.UNINITIALIZED;
        }
        this.f21126d = new MediaCodec.BufferInfo();
        this.f21127e = false;
    }

    void g() throws MediaCodec.CodecException {
        if (e()) {
            this.f21124b.signalEndOfInputStream();
        }
    }

    d b(long j11) throws IllegalStateException {
        if (e() && !this.f21127e) {
            ByteBuffer[] inputBuffers = this.f21124b.getInputBuffers();
            int iDequeueInputBuffer = this.f21124b.dequeueInputBuffer(j11);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                byteBuffer.clear();
                return new d(iDequeueInputBuffer, byteBuffer);
            }
        }
        return null;
    }

    void a(MediaFormat[] mediaFormatArr, boolean z11) throws IllegalStateException, MediaCodec.CryptoException {
        if (d()) {
            for (int i11 = 0; i11 < mediaFormatArr.length; i11++) {
                try {
                    this.f21124b.configure(mediaFormatArr[i11], (Surface) null, (MediaCrypto) null, 1);
                    break;
                } catch (MediaCodec.CryptoException | IllegalStateException e11) {
                    if (i11 >= mediaFormatArr.length - 1) {
                        throw e11;
                    }
                }
            }
            if (z11) {
                Surface surface = this.f21125c;
                if (surface != null) {
                    surface.release();
                    this.f21125c = null;
                }
                this.f21125c = this.f21124b.createInputSurface();
            }
            this.f21124b.start();
            this.f21123a = a.STARTED;
        }
    }

    d a(long j11) throws IllegalStateException {
        ByteBuffer byteBuffer = null;
        if (!e() || this.f21127e) {
            return null;
        }
        int iDequeueOutputBuffer = this.f21124b.dequeueOutputBuffer(this.f21126d, j11);
        if (iDequeueOutputBuffer >= 0 && (byteBuffer = this.f21124b.getOutputBuffers()[iDequeueOutputBuffer]) != null) {
            MediaCodec.BufferInfo bufferInfo = this.f21126d;
            if (bufferInfo.size > 0) {
                byteBuffer.position(bufferInfo.offset);
                MediaCodec.BufferInfo bufferInfo2 = this.f21126d;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
        }
        if ((this.f21126d.flags & 4) != 0) {
            this.f21127e = true;
        }
        return new d(iDequeueOutputBuffer, byteBuffer);
    }

    void a(d dVar) throws IllegalStateException {
        if (d() && dVar != null && dVar.a()) {
            this.f21124b.releaseOutputBuffer(dVar.f21132a, false);
        }
    }

    MediaCodec.BufferInfo a() {
        return this.f21126d;
    }

    void a(d dVar, int i11, int i12, long j11) throws IllegalStateException, MediaCodec.CryptoException {
        if (dVar == null || !dVar.a()) {
            return;
        }
        this.f21124b.queueInputBuffer(dVar.f21132a, i11, i12, j11, 0);
    }
}
