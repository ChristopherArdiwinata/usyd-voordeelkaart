package com.google.firebase.sessions;

import com.google.firebase.sessions.b;
import ww.y0;

/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_UuidGeneratorFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements yw.b<y0> {

    /* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_UuidGeneratorFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f20244a = new g();
    }

    public static g a() {
        return a.f20244a;
    }

    public static y0 c() {
        return (y0) yw.d.d(b.InterfaceC0271b.INSTANCE.q());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y0 get() {
        return c();
    }
}
