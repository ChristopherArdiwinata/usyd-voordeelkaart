package pp;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final np.c f61851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f61852b;

    public h(@NonNull np.c cVar, @NonNull byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f61851a = cVar;
        this.f61852b = bArr;
    }

    public byte[] a() {
        return this.f61852b;
    }

    public np.c b() {
        return this.f61851a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f61851a.equals(hVar.f61851a)) {
            return Arrays.equals(this.f61852b, hVar.f61852b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f61851a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f61852b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f61851a + ", bytes=[...]}";
    }
}
