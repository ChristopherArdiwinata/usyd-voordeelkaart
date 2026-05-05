package com.google.firebase.sessions;

import com.google.firebase.sessions.b;
import ww.w0;

/* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_TimeProviderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements yw.b<w0> {

    /* JADX INFO: compiled from: FirebaseSessionsComponent_MainModule_Companion_TimeProviderFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f20243a = new f();
    }

    public static f a() {
        return a.f20243a;
    }

    public static w0 c() {
        return (w0) yw.d.d(b.InterfaceC0271b.INSTANCE.p());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w0 get() {
        return c();
    }
}
