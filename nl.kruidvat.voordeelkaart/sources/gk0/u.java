package gk0;

import gk0.c;
import gk0.v;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes6.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f32668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final v f32669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final c f32670c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f32668a = null;
            f32669b = new v();
            f32670c = new c();
        } else if (property.equals("Dalvik")) {
            f32668a = new a();
            f32669b = new v.a();
            f32670c = new c.a();
        } else {
            f32668a = null;
            f32669b = new v.b();
            f32670c = new c.a();
        }
    }
}
