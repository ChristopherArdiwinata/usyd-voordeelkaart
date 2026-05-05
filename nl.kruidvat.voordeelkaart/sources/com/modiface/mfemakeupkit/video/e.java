package com.modiface.mfemakeupkit.video;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.os.Handler;
import android.os.Message;
import android.util.Range;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.p;
import com.modiface.mfemakeupkit.video.MFEVideoRecordingError;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class e implements p.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f21134n = 51;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f21135o = 52;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final g f21136p = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f21137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.b f21138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f21139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.video.a f21140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.video.b f21141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f21142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f21143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f21144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f21145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final File f21146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f21147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f21148l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<MFEVideoRecordingError> f21149m;

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.a();
            try {
                e.this.f21142f.a(e.this.f21146j.getAbsolutePath(), e.this.f21148l);
            } catch (IOException | IllegalArgumentException e11) {
                e.this.f21149m.add(new MFEVideoRecordingError(e11, MFEVideoRecordingError.Consequence.RecordingFailed));
            }
            if (e.this.f21140d.e()) {
                return;
            }
            e.this.f21142f.a(false);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f21137a.b().removeMessages(52);
            e.this.f21137a.b().removeMessages(51);
            e.this.j();
            e.this.b();
            e.this.f21145i = Long.valueOf(System.nanoTime());
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f21143g.getAndSet(false)) {
                if (e.this.f21145i != null) {
                    e.a(e.this, Math.max(0L, System.nanoTime() - e.this.f21145i.longValue()));
                    e.this.f21145i = null;
                }
                e.this.a();
                if (!e.this.f21140d.e()) {
                    e.this.f21142f.a(false);
                }
                if (e.this.f21137a.b().hasMessages(51)) {
                    return;
                }
                e.this.f21137a.b().sendEmptyMessage(51);
            }
        }
    }

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.video.e$e, reason: collision with other inner class name */
    class RunnableC0292e implements Runnable {
        RunnableC0292e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f21137a.b().removeMessages(52);
            e.this.f21137a.b().removeMessages(51);
            try {
                e.this.f21139c.g();
            } catch (IllegalStateException e11) {
                e.this.f21149m.add(new MFEVideoRecordingError(e11, new MFEVideoRecordingError.Consequence[0]));
            }
            e.this.j();
            e.this.b();
            e.this.f21142f.b();
            e eVar = e.this;
            eVar.f21147k = eVar.f21142f.a();
        }
    }

    public e(File file, boolean z11) {
        p pVar = new p("MFEMakeupRecord");
        this.f21137a = pVar;
        this.f21138b = new a(true);
        this.f21143g = new AtomicBoolean(false);
        this.f21144h = System.nanoTime();
        this.f21145i = null;
        this.f21147k = new h();
        this.f21149m = Collections.synchronizedList(new ArrayList());
        if (file == null || !file.exists() || com.modiface.mfecommon.utils.h.a(file.getAbsolutePath()).equalsIgnoreCase(".mp4")) {
            throw new IllegalArgumentException("invalid video file path");
        }
        this.f21146j = file;
        g gVar = f21136p;
        this.f21139c = new i(gVar);
        this.f21140d = new com.modiface.mfemakeupkit.video.a(gVar);
        this.f21142f = new f(gVar);
        this.f21141e = new com.modiface.mfemakeupkit.video.b(gVar);
        this.f21148l = z11;
        pVar.a(this);
        pVar.a(new b());
        pVar.b().sendEmptyMessage(51);
    }

    @Override // com.modiface.mfecommon.utils.p.c
    public boolean handleMessage(Message message) {
        int i11;
        int i12;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Range<Integer> supportedWidths;
        Range<Integer> supportedHeights;
        int iIntValue;
        int iIntValue2;
        if (message != null) {
            int i13 = message.what;
            if (i13 == 51) {
                if (!this.f21143g.get()) {
                    g();
                    j();
                    g gVar = f21136p;
                    long j11 = (((long) ((gVar.f21190j * 8) / 16)) * 1000) / ((long) gVar.f21188h);
                    long jMin = 1000 / ((long) gVar.f21182b);
                    if (this.f21148l) {
                        jMin = Math.min(jMin, j11);
                    }
                    this.f21137a.b().sendEmptyMessageDelayed(51, jMin);
                }
                return true;
            }
            if (i13 == 52) {
                if (!this.f21143g.get() && this.f21139c.d() && !this.f21139c.e() && (i11 = message.arg1) > 0 && (i12 = message.arg2) > 0) {
                    MediaCodecInfo.CodecCapabilities codecCapabilities = this.f21139c.f21199g;
                    if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null && (supportedWidths = videoCapabilities.getSupportedWidths()) != null && (supportedHeights = videoCapabilities.getSupportedHeights()) != null && (iIntValue = ((Integer) supportedWidths.clamp(Integer.valueOf(i11))).intValue()) > 0 && (iIntValue2 = ((Integer) supportedHeights.clamp(Integer.valueOf(i12))).intValue()) > 0) {
                        i12 = iIntValue2;
                        i11 = iIntValue;
                    }
                    try {
                        try {
                            this.f21139c.a(i11, i12);
                        } catch (MediaCodec.CryptoException e11) {
                            e = e11;
                            this.f21149m.add(new MFEVideoRecordingError(e, MFEVideoRecordingError.Consequence.RecordingFailed));
                            return true;
                        }
                    } catch (IllegalStateException e12) {
                        try {
                            this.f21149m.add(new MFEVideoRecordingError(new Throwable("failed to configure width, height: " + i11 + "x" + i12, e12), new MFEVideoRecordingError.Consequence[0]));
                            this.f21139c.f();
                            this.f21139c.a(480, 360);
                        } catch (IllegalStateException e13) {
                            e = e13;
                            this.f21149m.add(new MFEVideoRecordingError(e, MFEVideoRecordingError.Consequence.RecordingFailed));
                        }
                    }
                    this.f21138b.a(this.f21139c.b(), i11, i12);
                }
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ long a(e eVar, long j11) {
        long j12 = eVar.f21144h + j11;
        eVar.f21144h = j12;
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f21141e.b();
        this.f21139c.f();
        this.f21140d.f();
    }

    private void g() {
        int iA;
        if (this.f21148l) {
            try {
                com.modiface.mfemakeupkit.video.d dVarI = this.f21140d.i();
                if (dVarI == null || !dVarI.a() || (iA = this.f21141e.a(dVarI)) < 0) {
                    return;
                }
                this.f21140d.a(dVarI, 0, iA, d() / 1000);
            } catch (MediaCodec.CryptoException | IllegalStateException e11) {
                this.f21149m.add(new MFEVideoRecordingError(e11, MFEVideoRecordingError.Consequence.NoAudio));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.modiface.mfemakeupkit.video.d dVarH;
        while (true) {
            com.modiface.mfemakeupkit.video.d dVarH2 = null;
            try {
                dVarH = this.f21139c.h();
            } catch (IllegalStateException e11) {
                this.f21149m.add(new MFEVideoRecordingError(e11, MFEVideoRecordingError.Consequence.RecordingFailed));
                dVarH = null;
            }
            try {
                dVarH2 = this.f21140d.h();
            } catch (IllegalStateException e12) {
                this.f21149m.add(new MFEVideoRecordingError(e12, MFEVideoRecordingError.Consequence.NoAudio));
            }
            if (dVarH != null && dVarH.f21132a == -2) {
                try {
                    if (this.f21142f.b(this.f21139c.c())) {
                        dVarH = this.f21139c.h();
                    }
                } catch (IllegalArgumentException | IllegalStateException e13) {
                    this.f21149m.add(new MFEVideoRecordingError(e13, MFEVideoRecordingError.Consequence.RecordingFailed));
                }
            }
            if (dVarH2 != null && dVarH2.f21132a == -2) {
                try {
                    if (this.f21142f.a(this.f21140d.c())) {
                        dVarH2 = this.f21140d.h();
                    }
                } catch (IllegalArgumentException | IllegalStateException e14) {
                    this.f21149m.add(new MFEVideoRecordingError(e14, MFEVideoRecordingError.Consequence.NoAudio));
                }
            }
            if (dVarH != null && dVarH.a()) {
                try {
                    this.f21142f.b(dVarH, this.f21139c.a());
                } catch (IllegalArgumentException | IllegalStateException e15) {
                    this.f21149m.add(new MFEVideoRecordingError(e15, MFEVideoRecordingError.Consequence.SkippedVideoFrame));
                }
                try {
                    this.f21139c.a(dVarH);
                } catch (IllegalStateException e16) {
                    this.f21149m.add(new MFEVideoRecordingError(e16, new MFEVideoRecordingError.Consequence[0]));
                }
            }
            if (dVarH2 != null && dVarH2.a()) {
                try {
                    this.f21142f.a(dVarH2, this.f21140d.a());
                } catch (IllegalArgumentException | IllegalStateException e17) {
                    this.f21149m.add(new MFEVideoRecordingError(e17, MFEVideoRecordingError.Consequence.SkippedAudioFrame));
                }
                try {
                    this.f21140d.a(dVarH2);
                } catch (IllegalStateException e18) {
                    this.f21149m.add(new MFEVideoRecordingError(e18, new MFEVideoRecordingError.Consequence[0]));
                }
            }
            if (dVarH == null || !dVarH.a()) {
                if (dVarH2 == null || !dVarH2.a()) {
                    return;
                }
            }
        }
    }

    @NonNull
    public List<MFEVideoRecordingError> c() {
        ArrayList arrayList;
        synchronized (this.f21149m) {
            arrayList = new ArrayList(this.f21149m);
            this.f21149m.clear();
        }
        return arrayList;
    }

    public long d() {
        return System.nanoTime() - this.f21144h;
    }

    public com.modiface.mfemakeupkit.b e() {
        return this.f21138b;
    }

    public void f() {
        this.f21143g.set(true);
        this.f21137a.b(new c());
    }

    public void h() {
        this.f21137a.a(new d());
    }

    public void i() {
        this.f21137a.b(new RunnableC0292e());
        this.f21137a.a();
    }

    class a extends com.modiface.mfemakeupkit.b {
        a(boolean z11) {
            super(z11);
        }

        @Override // com.modiface.mfemakeupkit.b
        protected float[] a(int i11, int i12, int i13, int i14) {
            Rect rectA = com.modiface.mfecommon.utils.h.a(i11, i12, i13, i14);
            return rectA.isEmpty() ? super.a(i11, i12, i13, i14) : com.modiface.mfecommon.utils.h.a(rectA, i13, i14);
        }

        @Override // com.modiface.mfemakeupkit.b
        protected void a(boolean z11, ArrayList<Throwable> arrayList) {
            if (arrayList == null) {
                return;
            }
            for (Throwable th2 : arrayList) {
                if (th2 != null) {
                    if (z11) {
                        e.this.f21149m.add(new MFEVideoRecordingError(th2, new MFEVideoRecordingError.Consequence[0]));
                    } else {
                        e.this.f21149m.add(new MFEVideoRecordingError(th2, MFEVideoRecordingError.Consequence.RecordingFailed));
                    }
                }
            }
        }

        @Override // com.modiface.mfemakeupkit.b
        protected void a(Throwable th2) {
            if (th2 != null) {
                e.this.f21149m.add(new MFEVideoRecordingError(th2, MFEVideoRecordingError.Consequence.SkippedVideoFrame));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        b();
        try {
            this.f21139c.i();
        } catch (IOException e11) {
            this.f21149m.add(new MFEVideoRecordingError(e11, MFEVideoRecordingError.Consequence.RecordingFailed));
        }
        if (this.f21148l) {
            if (this.f21141e.a()) {
                try {
                    this.f21140d.j();
                    this.f21140d.k();
                    return;
                } catch (MediaCodec.CryptoException | IOException | IllegalStateException e12) {
                    this.f21149m.add(new MFEVideoRecordingError(e12, MFEVideoRecordingError.Consequence.NoAudio));
                    return;
                }
            }
            this.f21149m.add(new MFEVideoRecordingError(new Throwable("audio recording failed to start"), MFEVideoRecordingError.Consequence.NoAudio));
        }
    }

    public void a(MFEGLFramebuffer mFEGLFramebuffer) {
        int width;
        int height;
        if (mFEGLFramebuffer == null || !mFEGLFramebuffer.isValid()) {
            width = 0;
            height = 0;
        } else {
            width = mFEGLFramebuffer.getWidth();
            height = mFEGLFramebuffer.getHeight();
        }
        Handler handlerB = this.f21137a.b();
        if (handlerB != null) {
            handlerB.sendMessage(Message.obtain(handlerB, 52, width, height));
        }
    }
}
