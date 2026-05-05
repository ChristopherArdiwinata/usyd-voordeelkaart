package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f7811a = versionedParcel.p(audioAttributesImplBase.f7811a, 1);
        audioAttributesImplBase.f7812b = versionedParcel.p(audioAttributesImplBase.f7812b, 2);
        audioAttributesImplBase.f7813c = versionedParcel.p(audioAttributesImplBase.f7813c, 3);
        audioAttributesImplBase.f7814d = versionedParcel.p(audioAttributesImplBase.f7814d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(audioAttributesImplBase.f7811a, 1);
        versionedParcel.F(audioAttributesImplBase.f7812b, 2);
        versionedParcel.F(audioAttributesImplBase.f7813c, 3);
        versionedParcel.F(audioAttributesImplBase.f7814d, 4);
    }
}
