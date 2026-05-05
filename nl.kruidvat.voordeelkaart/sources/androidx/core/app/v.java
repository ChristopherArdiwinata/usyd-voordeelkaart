package androidx.core.app;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f6441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f6442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f6445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f6446g;

    /* JADX INFO: compiled from: RemoteInput.java */
    static class a {
        public static RemoteInput a(v vVar) {
            Set<String> setD;
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(vVar.i()).setLabel(vVar.h()).setChoices(vVar.e()).setAllowFreeFormInput(vVar.c()).addExtras(vVar.g());
            if (Build.VERSION.SDK_INT >= 26 && (setD = vVar.d()) != null) {
                Iterator<String> it = setD.iterator();
                while (it.hasNext()) {
                    b.a(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.a(builderAddExtras, vVar.f());
            }
            return builderAddExtras.build();
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class b {
        static RemoteInput.Builder a(RemoteInput.Builder builder, String str, boolean z11) {
            return builder.setAllowDataType(str, z11);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    static class c {
        static RemoteInput.Builder a(RemoteInput.Builder builder, int i11) {
            return builder.setEditChoicesBeforeSending(i11);
        }
    }

    static RemoteInput a(v vVar) {
        return a.a(vVar);
    }

    static RemoteInput[] b(v[] vVarArr) {
        if (vVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[vVarArr.length];
        for (int i11 = 0; i11 < vVarArr.length; i11++) {
            remoteInputArr[i11] = a(vVarArr[i11]);
        }
        return remoteInputArr;
    }

    public boolean c() {
        return this.f6443d;
    }

    public Set<String> d() {
        return this.f6446g;
    }

    public CharSequence[] e() {
        return this.f6442c;
    }

    public int f() {
        return this.f6444e;
    }

    public Bundle g() {
        return this.f6445f;
    }

    public CharSequence h() {
        return this.f6441b;
    }

    public String i() {
        return this.f6440a;
    }

    public boolean j() {
        if (c()) {
            return false;
        }
        return ((e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
