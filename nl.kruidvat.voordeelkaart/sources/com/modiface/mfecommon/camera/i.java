package com.modiface.mfecommon.camera;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.camera.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaPlayer f20682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SurfaceTexture f20683b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20684c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20685d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20686e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20687f = true;

    public i(@NonNull Context context, int i11) {
        this.f20682a = MediaPlayer.create(context, i11);
    }

    @Override // com.modiface.mfecommon.camera.d
    public void a(@NonNull Context context) {
    }

    @Override // com.modiface.mfecommon.camera.d
    public boolean b() {
        return false;
    }

    @Override // com.modiface.mfecommon.camera.d
    public void c() {
        MediaPlayer mediaPlayer = this.f20682a;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.release();
        this.f20682a = null;
    }

    @Override // com.modiface.mfecommon.camera.d
    public d.f d() {
        SurfaceTexture surfaceTexture = this.f20683b;
        if (surfaceTexture == null) {
            return null;
        }
        surfaceTexture.updateTexImage();
        int i11 = this.f20685d;
        int i12 = this.f20686e;
        if (i11 <= 0 || i12 <= 0) {
            return null;
        }
        b bVar = b.ROTATE0_NOFLIP;
        d.f fVar = new d.f();
        fVar.f20648a = this.f20684c;
        fVar.f20649b = bVar.d() ? i12 : i11;
        if (!bVar.d()) {
            i11 = i12;
        }
        fVar.f20650c = i11;
        fVar.f20651d = c.a(bVar);
        return fVar;
    }

    @Override // com.modiface.mfecommon.camera.d
    public d.a e() {
        d.a aVar = new d.a();
        aVar.f20637a = this.f20683b;
        aVar.f20638b = this.f20684c;
        this.f20683b = null;
        this.f20684c = 0;
        return aVar;
    }

    public void g() {
        MediaPlayer mediaPlayer = this.f20682a;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(0);
            this.f20682a.start();
        }
    }

    public void a(boolean z11) {
        this.f20687f = z11;
        MediaPlayer mediaPlayer = this.f20682a;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z11);
        }
    }

    @Override // com.modiface.mfecommon.camera.d
    @NonNull
    public d.c a(@NonNull d.b bVar) {
        d.c cVar = new d.c();
        cVar.f20643a = false;
        if (this.f20682a == null) {
            cVar.f20644b = "media player not initialized";
            return cVar;
        }
        int i11 = this.f20684c;
        if (i11 == 0) {
            int[] iArr = {i11};
            GLES20.glGenTextures(1, iArr, 0);
            this.f20684c = iArr[0];
        }
        if (this.f20683b == null && this.f20684c != 0) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.f20684c);
            this.f20683b = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(bVar.f20640b);
        }
        if (this.f20683b == null) {
            cVar.f20644b = "Failed to start camera preview due to fail to initialize surface";
            return cVar;
        }
        Surface surface = new Surface(this.f20683b);
        this.f20682a.setSurface(surface);
        surface.release();
        try {
            this.f20682a.prepare();
            this.f20685d = this.f20682a.getVideoWidth();
            this.f20686e = this.f20682a.getVideoHeight();
            this.f20682a.setLooping(this.f20687f);
            this.f20682a.start();
            cVar.f20643a = true;
            return cVar;
        } catch (IOException e11) {
            cVar.f20645c = e11;
            cVar.f20644b = "media player prepare failed";
            return cVar;
        }
    }

    @Override // com.modiface.mfecommon.camera.d
    public void f() {
    }

    @Override // com.modiface.mfecommon.camera.d
    public void a() {
        MediaPlayer mediaPlayer = this.f20682a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f20682a.setSurface(null);
        }
        this.f20685d = 0;
        this.f20686e = 0;
    }

    @Override // com.modiface.mfecommon.camera.d
    @NonNull
    public d.e a(boolean z11, @NonNull d.InterfaceC0280d interfaceC0280d) {
        d.e eVar = new d.e();
        eVar.f20646a = false;
        eVar.f20647b = new IllegalStateException("Take picture unsupported for video");
        return eVar;
    }
}
