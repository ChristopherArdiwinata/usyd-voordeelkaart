package com.modiface.mfemakeupkit.video;

import android.media.AudioRecord;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioRecord f21121a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final g f21122b;

    b(@NonNull g gVar) {
        this.f21122b = gVar;
    }

    boolean a() {
        if (this.f21121a != null) {
            return false;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.f21122b.f21188h, 16, 2);
        g gVar = this.f21122b;
        int i11 = gVar.f21190j;
        int i12 = gVar.f21191k * i11;
        if (i12 < minBufferSize) {
            i12 = ((minBufferSize / i11) + 1) * i11 * 2;
        }
        int i13 = i12;
        for (int i14 : gVar.f21194n) {
            try {
                AudioRecord audioRecord = new AudioRecord(i14, this.f21122b.f21188h, 16, 2, i13);
                this.f21121a = audioRecord;
                if (audioRecord.getState() != 1) {
                    this.f21121a = null;
                }
            } catch (Exception unused) {
                this.f21121a = null;
            }
            AudioRecord audioRecord2 = this.f21121a;
            if (audioRecord2 != null) {
                try {
                    audioRecord2.startRecording();
                } catch (IllegalStateException unused2) {
                    this.f21121a = null;
                }
            }
            if (this.f21121a != null) {
                break;
            }
        }
        return this.f21121a != null;
    }

    void b() {
        AudioRecord audioRecord = this.f21121a;
        if (audioRecord != null) {
            audioRecord.release();
            this.f21121a = null;
        }
    }

    int a(d dVar) {
        if (dVar == null || !dVar.a()) {
            return -2;
        }
        AudioRecord audioRecord = this.f21121a;
        if (audioRecord != null) {
            int i11 = audioRecord.read(dVar.f21133b, this.f21122b.f21190j);
            if (i11 > 0) {
                dVar.f21133b.position(i11);
                dVar.f21133b.flip();
            }
            return i11;
        }
        dVar.f21133b.put(new byte[this.f21122b.f21190j]);
        dVar.f21133b.flip();
        return this.f21122b.f21190j;
    }
}
