package vb;

import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80424b;

    public e(String code, String action) {
        s.i(code, "code");
        s.i(action, "action");
        this.f80423a = code;
        this.f80424b = action;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return s.e(this.f80423a, eVar.f80423a) && s.e(this.f80424b, eVar.f80424b);
    }

    public final int hashCode() {
        return this.f80424b.hashCode() + (this.f80423a.hashCode() * 31);
    }

    public final String toString() {
        return "Input(code=" + this.f80423a + ", action=" + this.f80424b + ")";
    }
}
