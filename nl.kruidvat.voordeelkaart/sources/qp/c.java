package qp;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp.a f63572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zp.a f63573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f63574d;

    c(Context context, zp.a aVar, zp.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f63571a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f63572b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f63573c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f63574d = str;
    }

    @Override // qp.h
    public Context b() {
        return this.f63571a;
    }

    @Override // qp.h
    @NonNull
    public String c() {
        return this.f63574d;
    }

    @Override // qp.h
    public zp.a d() {
        return this.f63573c;
    }

    @Override // qp.h
    public zp.a e() {
        return this.f63572b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f63571a.equals(hVar.b()) && this.f63572b.equals(hVar.e()) && this.f63573c.equals(hVar.d()) && this.f63574d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f63571a.hashCode() ^ 1000003) * 1000003) ^ this.f63572b.hashCode()) * 1000003) ^ this.f63573c.hashCode()) * 1000003) ^ this.f63574d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f63571a + ", wallClock=" + this.f63572b + ", monotonicClock=" + this.f63573c + ", backendName=" + this.f63574d + "}";
    }
}
