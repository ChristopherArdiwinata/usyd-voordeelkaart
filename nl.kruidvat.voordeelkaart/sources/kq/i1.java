package kq;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f45380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f45381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f45382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45384e;

    public i1(String str, String str2, int i11, boolean z11) {
        q.f(str);
        this.f45380a = str;
        q.f(str2);
        this.f45381b = str2;
        this.f45382c = null;
        this.f45383d = 4225;
        this.f45384e = z11;
    }

    public final String a() {
        return this.f45380a;
    }

    public final String b() {
        return this.f45381b;
    }

    public final ComponentName c() {
        return this.f45382c;
    }

    public final boolean d() {
        return this.f45384e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return p.a(this.f45380a, i1Var.f45380a) && p.a(this.f45381b, i1Var.f45381b) && p.a(this.f45382c, i1Var.f45382c) && this.f45384e == i1Var.f45384e;
    }

    public final int hashCode() {
        return p.b(this.f45380a, this.f45381b, this.f45382c, 4225, Boolean.valueOf(this.f45384e));
    }

    public final String toString() {
        String str = this.f45380a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f45382c;
        q.l(componentName);
        return componentName.flattenToString();
    }
}
