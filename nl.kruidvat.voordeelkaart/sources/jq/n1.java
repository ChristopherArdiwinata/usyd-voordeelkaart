package jq;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f42613a = Collections.synchronizedMap(new f2.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42614b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f42615c;

    n1() {
    }

    final h a(String str, Class cls) {
        return (h) cls.cast(this.f42613a.get(str));
    }

    final void b(String str, h hVar) {
        Map map = this.f42613a;
        if (map.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("LifecycleCallback with tag ");
            sb2.append(str);
            sb2.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put(str, hVar);
        if (this.f42614b > 0) {
            new xq.p(Looper.getMainLooper()).post(new m1(this, hVar, str));
        }
    }

    final void c(Bundle bundle) {
        this.f42614b = 1;
        this.f42615c = bundle;
        for (Map.Entry entry : this.f42613a.entrySet()) {
            ((h) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    final void d() {
        this.f42614b = 2;
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).j();
        }
    }

    final void e() {
        this.f42614b = 3;
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).h();
        }
    }

    final void f(int i11, int i12, Intent intent) {
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).e(i11, i12, intent);
        }
    }

    final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f42613a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((h) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    final void h() {
        this.f42614b = 4;
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).k();
        }
    }

    final void i() {
        this.f42614b = 5;
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).g();
        }
    }

    final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f42613a.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final /* synthetic */ int k() {
        return this.f42614b;
    }

    final /* synthetic */ Bundle l() {
        return this.f42615c;
    }
}
