package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes3.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AudioAttributes f7809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7810b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f7809a.equals(((AudioAttributesImplApi21) obj).f7809a);
        }
        return false;
    }

    public int hashCode() {
        return this.f7809a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f7809a;
    }
}
