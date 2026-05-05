package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f7811a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7812b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7813c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7814d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f7812b;
    }

    public int b() {
        int i11 = this.f7813c;
        int iC = c();
        if (iC == 6) {
            i11 |= 4;
        } else if (iC == 7) {
            i11 |= 1;
        }
        return i11 & 273;
    }

    public int c() {
        int i11 = this.f7814d;
        return i11 != -1 ? i11 : AudioAttributesCompat.a(false, this.f7813c, this.f7811a);
    }

    public int d() {
        return this.f7811a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f7812b == audioAttributesImplBase.a() && this.f7813c == audioAttributesImplBase.b() && this.f7811a == audioAttributesImplBase.d() && this.f7814d == audioAttributesImplBase.f7814d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7812b), Integer.valueOf(this.f7813c), Integer.valueOf(this.f7811a), Integer.valueOf(this.f7814d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f7814d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f7814d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f7811a));
        sb2.append(" content=");
        sb2.append(this.f7812b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f7813c).toUpperCase());
        return sb2.toString();
    }
}
