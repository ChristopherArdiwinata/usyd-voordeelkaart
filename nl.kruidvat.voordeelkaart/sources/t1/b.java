package t1;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: AutoValue_OutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f70323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f70324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f70325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f70326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f70327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f70328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f70329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f70330h;

    b(UUID uuid, int i11, int i12, Rect rect, Size size, int i13, boolean z11, boolean z12) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f70323a = uuid;
        this.f70324b = i11;
        this.f70325c = i12;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f70326d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f70327e = size;
        this.f70328f = i13;
        this.f70329g = z11;
        this.f70330h = z12;
    }

    @Override // t1.f
    public Rect a() {
        return this.f70326d;
    }

    @Override // t1.f
    public int b() {
        return this.f70325c;
    }

    @Override // t1.f
    public int c() {
        return this.f70328f;
    }

    @Override // t1.f
    public Size d() {
        return this.f70327e;
    }

    @Override // t1.f
    public int e() {
        return this.f70324b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f70323a.equals(fVar.f()) && this.f70324b == fVar.e() && this.f70325c == fVar.b() && this.f70326d.equals(fVar.a()) && this.f70327e.equals(fVar.d()) && this.f70328f == fVar.c() && this.f70329g == fVar.g() && this.f70330h == fVar.k()) {
                return true;
            }
        }
        return false;
    }

    @Override // t1.f
    UUID f() {
        return this.f70323a;
    }

    @Override // t1.f
    public boolean g() {
        return this.f70329g;
    }

    public int hashCode() {
        return ((((((((((((((this.f70323a.hashCode() ^ 1000003) * 1000003) ^ this.f70324b) * 1000003) ^ this.f70325c) * 1000003) ^ this.f70326d.hashCode()) * 1000003) ^ this.f70327e.hashCode()) * 1000003) ^ this.f70328f) * 1000003) ^ (this.f70329g ? 1231 : 1237)) * 1000003) ^ (this.f70330h ? 1231 : 1237);
    }

    @Override // t1.f
    public boolean k() {
        return this.f70330h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f70323a + ", getTargets=" + this.f70324b + ", getFormat=" + this.f70325c + ", getCropRect=" + this.f70326d + ", getSize=" + this.f70327e + ", getRotationDegrees=" + this.f70328f + ", isMirroring=" + this.f70329g + ", shouldRespectInputCropRect=" + this.f70330h + "}";
    }
}
