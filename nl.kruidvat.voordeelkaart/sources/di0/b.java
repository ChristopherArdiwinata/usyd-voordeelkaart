package di0;

import hh0.f;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import ti0.j;
import wh0.d;

/* JADX INFO: loaded from: classes6.dex */
public class b implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient f f24333a;

    public b(wf0.f fVar) throws IOException {
        a(fVar);
    }

    private void a(wf0.f fVar) throws IOException {
        this.f24333a = (f) wh0.c.a(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return ti0.a.c(this.f24333a.getEncoded(), ((b) obj).f24333a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return j.g(this.f24333a.b().a());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f24333a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ti0.a.r(this.f24333a.getEncoded());
    }
}
