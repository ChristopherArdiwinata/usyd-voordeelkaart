package eo;

import androidx.annotation.NonNull;
import fo.k;
import java.security.MessageDigest;
import jn.e;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f26646b;

    public b(@NonNull Object obj) {
        this.f26646b = k.e(obj);
    }

    @Override // jn.e
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f26646b.toString().getBytes(e.f42413a));
    }

    @Override // jn.e
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f26646b.equals(((b) obj).f26646b);
        }
        return false;
    }

    @Override // jn.e
    public int hashCode() {
        return this.f26646b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f26646b + '}';
    }
}
